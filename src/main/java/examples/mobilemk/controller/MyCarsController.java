package examples.mobilemk.controller;

import examples.mobilemk.dto.CarDto;
import examples.mobilemk.entity.User;
import examples.mobilemk.service.CarService;
import examples.mobilemk.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MyCarsController {

    private final CarService carService;
    private final UserService userService;

    @GetMapping("/my-cars")
    public String myCars(@RequestParam(defaultValue = "0") int page, Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Pageable pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<CarDto> cars = carService.getCarsByOwner(user, pageable);
        model.addAttribute("cars", cars);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", cars.getTotalPages());
        return "my-cars";
    }
}
