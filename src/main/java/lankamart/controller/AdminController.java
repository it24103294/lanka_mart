package lankamart.controller;

import lankamart.dto.ProductDto;
import lankamart.dto.UserDto;
import lankamart.dto.AdminDto;
import lankamart.service.ProductService;
import lankamart.service.AdminService;
import lankamart.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final UserService userService;
    private final AdminService adminService;
    private final ProductService productService;

    @Autowired
    public AdminController(UserService userService, ProductService productService, AdminService adminService) {
        this.userService = userService;
        this.productService = productService;
        this.adminService = adminService;
    }

    @GetMapping
    public String adminHome() { return "redirect:/admin/users"; }

    @GetMapping("/users")
    public String listUsers(Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        model.addAttribute("users", userService.getAllUsers());
        return "admin/user-list";
    }

    @GetMapping("/users/add")
    public String showAddUserForm(Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        model.addAttribute("user", new UserDto());
        return "admin/user-form";
    }

    @PostMapping("/users/add")
    public String addUser(@ModelAttribute("user") UserDto userDto, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        userService.saveUser(userDto);
        return "redirect:/admin/users";
    }

    @GetMapping("/users/edit/{id}")
    public String showEditUserForm(@PathVariable Long id, Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        model.addAttribute("user", userService.getUserById(id));
        return "admin/user-form";
    }

    @PostMapping("/users/edit")
    public String editUser(@ModelAttribute("user") UserDto userDto, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        userService.saveUser(userDto);
        return "redirect:/admin/users";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        userService.deleteUser(id);
        return "redirect:/admin/users";
    }

    @GetMapping("/products")
    public String listProducts(Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        model.addAttribute("products", productService.getAllProducts());
        return "admin/product-list";
    }

    @GetMapping("/products/add")
    public String showAddProductForm(Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        model.addAttribute("product", new ProductDto());
        return "admin/product-form";
    }

    @PostMapping("/products/add")
    public String addProduct(@ModelAttribute("product") ProductDto productDto, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        productService.saveProduct(productDto);
        return "redirect:/admin/products";
    }

    @GetMapping("/products/edit/{id}")
    public String showEditProductForm(@PathVariable Long id, Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        model.addAttribute("product", productService.getProductById(id));
        return "admin/product-form";
    }

    @PostMapping("/products/edit")
    public String editProduct(@ModelAttribute("product") ProductDto productDto, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        productService.saveProduct(productDto);
        return "redirect:/admin/products";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        productService.deleteProduct(id);
        return "redirect:/admin/products";
    }

    // Admin management
    @GetMapping("/admins")
    public String listAdmins(Model model, HttpSession session) {
        if (!isAdmin(session) && adminService.hasAnyAdmin()) return "redirect:/auth/admin-login";
        model.addAttribute("admins", adminService.getAllAdmins());
        return "admin/admin-list";
    }

    @GetMapping("/admins/add")
    public String showAddAdminForm(Model model, HttpSession session) {
        if (!isAdmin(session) && adminService.hasAnyAdmin()) return "redirect:/auth/admin-login";
        model.addAttribute("admin", new AdminDto());
        return "admin/admin-form";
    }

    @PostMapping("/admins/add")
    public String addAdmin(@ModelAttribute("admin") AdminDto adminDto, HttpSession session) {
        if (!isAdmin(session) && adminService.hasAnyAdmin()) return "redirect:/auth/admin-login";
        adminService.saveAdmin(adminDto);
        return "redirect:/admin/admins";
    }

    @GetMapping("/admins/edit/{id}")
    public String showEditAdminForm(@PathVariable Long id, Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        model.addAttribute("admin", adminService.getAdminById(id));
        return "admin/admin-form";
    }

    @PostMapping("/admins/edit")
    public String editAdmin(@ModelAttribute("admin") AdminDto adminDto, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        adminService.saveAdmin(adminDto);
        return "redirect:/admin/admins";
    }

    @GetMapping("/admins/delete/{id}")
    public String deleteAdmin(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/auth/admin-login";
        adminService.deleteAdmin(id);
        return "redirect:/admin/admins";
    }

    private boolean isAdmin(HttpSession session) {
        Object role = session.getAttribute("role");
        return role != null && "ADMIN".equals(role);
    }
}
