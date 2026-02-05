package examples.mobilemk.controller;

import examples.mobilemk.dto.UserDto;
import examples.mobilemk.entity.UserRole;
import examples.mobilemk.service.CarService;
import examples.mobilemk.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final CarService carService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        long userCount = userService.getUserCount();
        long adminCount = userService.getAdminCount();
        long carCount = carService.getCarCount();

        model.addAttribute("userCount", userCount);
        model.addAttribute("adminCount", adminCount);
        model.addAttribute("carCount", carCount);

        return "admin-dashboard";
    }

    @GetMapping("/users")
    public String listUsers(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 10);
        Page<UserDto> users = userService.getAllUsers(pageable);
        model.addAttribute("users", users);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", users.getTotalPages());
        return "admin-users";
    }

    @GetMapping("/users/admins")
    public String listAdmins(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 10);
        Page<UserDto> users = userService.getUsersByRole(UserRole.ADMIN, pageable);
        model.addAttribute("users", users);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", users.getTotalPages());
        model.addAttribute("roleFilter", "ADMIN");
        return "admin-users";
    }

    @PostMapping("/users/{id}/toggle-status")
    public String toggleUserStatus(@PathVariable Long id) {
        userService.toggleUserStatus(id);
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/make-admin")
    public String makeAdmin(@PathVariable Long id) {
        userService.updateUserRole(id, UserRole.ADMIN);
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/make-user")
    public String makeUser(@PathVariable Long id) {
        userService.updateUserRole(id, UserRole.USER);
        return "redirect:/admin/users";
    }

    @GetMapping("/cars")
    public String listAllCars(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 10);
        var cars = carService.getAllCars(pageable);
        model.addAttribute("cars", cars);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", cars.getTotalPages());
        return "admin-cars";
    }

    @PostMapping("/cars/{id}/delete")
    public String deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
        return "redirect:/admin/cars";
    }
}
