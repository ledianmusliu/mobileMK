package examples.mobilemk.controller;

import examples.mobilemk.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CarService carService;
    private static final String[] BRANDS = {
            "Toyota", "Honda", "BMW", "Mercedes", "Audi", "Ford", "Chevrolet", "Volkswagen",
            "Nissan", "Hyundai", "Kia", "Mazda", "Subaru", "Tesla", "Lexus", "Porsche"
    };

    @GetMapping({"/", "/home", "/index"})
    public String home(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.DESC, "createdAt"));
        var cars = carService.getAllCars(pageable);
        model.addAttribute("cars", cars);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", cars.getTotalPages());
        model.addAttribute("brands", BRANDS);
        return "index";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer minYear,
            @RequestParam(required = false) Integer maxYear,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Pageable pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.DESC, "createdAt"));
        var cars = carService.getAllCars(pageable);

        if (keyword != null && !keyword.isEmpty()) {
            cars = carService.searchByKeyword(keyword, pageable);
        } else if (brand != null && !brand.isEmpty()) {
            cars = carService.searchByBrand(brand, pageable);
        } else if (minPrice != null && maxPrice != null) {
            cars = carService.searchByPriceRange(minPrice, maxPrice, pageable);
        } else if (minYear != null || maxYear != null) {
            int effectiveMinYear = minYear != null ? minYear : 1990;
            int effectiveMaxYear = maxYear != null ? maxYear : 2025;
            cars = carService.searchByYearRange(effectiveMinYear, effectiveMaxYear, pageable);
        }

        model.addAttribute("cars", cars);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", cars.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("brand", brand);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("minYear", minYear);
        model.addAttribute("maxYear", maxYear);
        model.addAttribute("brands", BRANDS);

        return "search-results";
    }
}
