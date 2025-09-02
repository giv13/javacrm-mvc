package ru.giv13.infocrm.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@RequestMapping("users")
public class UserController {
    private final UserService userService;
    private final RoleService roleService;

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("title", "Сотрудники");
        model.addAttribute("users", userService.getAll());
        model.addAttribute("roles", roleService.getAll()
                .stream()
                .sorted(Comparator.comparing(Role::getDisplayName))
                .collect(Collectors.toMap(Role::getId, Role::getDisplayName, (e1, e2) -> e1, LinkedHashMap::new))
        );
        return "user/list";
    }
}
