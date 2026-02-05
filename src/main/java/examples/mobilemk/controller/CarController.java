package examples.mobilemk.controller;

import examples.mobilemk.dto.CarDto;
import examples.mobilemk.entity.User;
import examples.mobilemk.service.CarBrandService;
import examples.mobilemk.service.CarService;
import examples.mobilemk.service.FileStorageService;
import examples.mobilemk.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequiredArgsConstructor
@RequestMapping("/car")
@Slf4j
public class CarController {

    private final CarService carService;
    private final UserService userService;
    private final FileStorageService fileStorageService;
    private final CarBrandService carBrandService;

    @GetMapping("")
    public String listCars(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<CarDto> cars = carService.getAllCars(pageable);
        model.addAttribute("cars", cars);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", cars.getTotalPages());
        return "car-list";
    }

    @GetMapping("/{id}")
    public String carDetails(@PathVariable Long id, Model model) {
        CarDto car = carService.getCarDtoById(id);
        if (car == null) {
            return "redirect:/car";
        }
        model.addAttribute("car", car);
        return "car-details";
    }

    @GetMapping("/add")
    public String addCarPage(@RequestParam(value = "uploadError", required = false) String uploadError, Model model) {
        model.addAttribute("carDto", new CarDto());
        model.addAttribute("brands", carBrandService.getAllBrands());
        if (uploadError != null && !uploadError.isBlank()) {
            model.addAttribute("error", uploadError);
        }
        return "add-car";
    }

    @GetMapping("/api/models")
    @ResponseBody
    public List<String> getModelsByBrand(@RequestParam String brand) {
        return carBrandService.getModelsByBrand(brand);
    }

    @PostMapping("/add")
    public String addCar(@Valid @ModelAttribute CarDto carDto, BindingResult bindingResult,
                         @RequestParam(value = "thumbnail", required = false) MultipartFile thumbnail,
                         @RequestParam(value = "images", required = false) MultipartFile[] images,
                         Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        boolean hasErrors = bindingResult.hasErrors();
        if (thumbnail == null || thumbnail.isEmpty()) {
            model.addAttribute("error", "Thumbnail image is required.");
            hasErrors = true;
        }
        if (images != null && images.length > 10) {
            model.addAttribute("error", "You can upload up to 10 images.");
            hasErrors = true;
        }

        if (hasErrors) {
            model.addAttribute("brands", carBrandService.getAllBrands());
            return "add-car";
        }

        try {
            User owner = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            String thumbnailPath = fileStorageService.saveFile(thumbnail);
            carDto.setThumbnailUrl(thumbnailPath);

            var savedImagePaths = fileStorageService.saveFiles(images);
            if (savedImagePaths != null && !savedImagePaths.isEmpty()) {
                carService.createCarWithImages(carDto, owner, savedImagePaths);
            } else {
                carService.createCar(carDto, owner);
            }
            
            return "redirect:/?created=true";
        } catch (Exception e) {
            log.error("Error creating car", e);
            String details = e.getMessage();
            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            if (details == null || details.isBlank()) {
                details = root.getMessage();
            }
            if (details == null || details.isBlank()) {
                details = root.getClass().getSimpleName();
            }
            model.addAttribute("error", "Error creating car: " + details);
            model.addAttribute("brands", carBrandService.getAllBrands());
            return "add-car";
        }
    }

    @GetMapping("/edit/{id}")
    public String editCarPage(@PathVariable Long id, Authentication authentication, Model model) {
        CarDto car = carService.getCarDtoById(id);
        if (car == null) {
            return "redirect:/car";
        }

        User user = userService.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!car.getOwnerId().equals(user.getId())) {
            return "redirect:/access-denied";
        }

        model.addAttribute("carDto", car);
        model.addAttribute("carId", id);
        return "edit-car";
    }

    @PostMapping("/edit/{id}")
    public String editCar(@PathVariable Long id, @Valid @ModelAttribute CarDto carDto,
                          BindingResult bindingResult, Authentication authentication, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("carId", id);
            model.addAttribute("brands", carBrandService.getAllBrands());
            model.addAttribute("models", carBrandService.getModelsByBrand(carDto.getBrand()));
            return "edit-car";
        }

        try {
            User user = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (!carService.isCarOwner(id, user)) {
                return "redirect:/access-denied";
            }

            carService.updateCar(id, carDto);
            return "redirect:/car/" + id + "?updated=true";
        } catch (Exception e) {
            model.addAttribute("error", "Error updating car: " + e.getMessage());
            model.addAttribute("carId", id);
            model.addAttribute("brands", carBrandService.getAllBrands());
            model.addAttribute("models", carBrandService.getModelsByBrand(carDto.getBrand()));
            return "edit-car";
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteCar(@PathVariable Long id, Authentication authentication) {
        try {
            User user = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (!carService.isCarOwner(id, user)) {
                return "redirect:/access-denied";
            }

            carService.deleteCar(id);
            return "redirect:/my-cars?deleted=true";
        } catch (Exception e) {
            return "redirect:/access-denied";
        }
    }

}
