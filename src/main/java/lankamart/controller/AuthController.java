package lankamart.controller;

import jakarta.servlet.http.HttpSession;
import lankamart.entity.Admin;
import lankamart.entity.User;
import lankamart.repository.AdminRepository;
import lankamart.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final AdminRepository adminRepository;

    @Autowired
    public AuthController(UserRepository userRepository, AdminRepository adminRepository) {
        this.userRepository = userRepository;
        this.adminRepository = adminRepository;
    }

    @GetMapping("/login")
    public String userLoginPage() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String userLogin(@RequestParam String username,
                            @RequestParam String password,
                            HttpSession session,
                            Model model) {
        User user = userRepository.findByUsernameAndPassword(username, password);
        if (user == null) {
            model.addAttribute("error", "Invalid username or password");
            return "auth/login";
        }
        session.setAttribute("user", user);
        session.setAttribute("role", "USER");
        return "redirect:/";
    }

    @GetMapping("/admin-login")
    public String adminLoginPage() {
        return "auth/admin-login";
    }

    @PostMapping("/admin-login")
    public String adminLogin(@RequestParam String username,
                             @RequestParam String password,
                             HttpSession session,
                             Model model) {
        Admin admin = adminRepository.findByUsernameAndPassword(username, password);
        if (admin == null) {
            model.addAttribute("error", "Invalid admin credentials");
            return "auth/admin-login";
        }
        session.setAttribute("admin", admin);
        session.setAttribute("role", "ADMIN");
        return "redirect:/admin";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}


