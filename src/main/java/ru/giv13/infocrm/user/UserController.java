package ru.giv13.infocrm.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.giv13.infocrm.response.Ajax;
import ru.giv13.infocrm.response.Noty;
import ru.giv13.infocrm.response.Response;
import ru.giv13.infocrm.system.ViewRenderer;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@RequestMapping("users")
public class UserController {
    private final ViewRenderer viewRenderer;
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

    @ResponseBody
    @PostMapping("create")
    public ResponseEntity<Response> create(@Valid @ModelAttribute UserRequestDto userRequestDto) {
        User user = userService.create(userRequestDto);

        Response response = new Response(
                new Noty(Noty.NotyType.SUCCESS, "Пользователь " + user.getName() + " добавлен"),
                new Ajax(Ajax.AjaxType.CREATE, "#users tbody", viewRenderer.renderMacro("user/user", user))
        );

        return ResponseEntity.ok(response);
    }
}
