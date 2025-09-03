package ru.giv13.infocrm.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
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
    @PreAuthorize("hasAuthority(T(ru.giv13.infocrm.user.EPermisson).USER_READ)")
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
    @PreAuthorize("hasAuthority(T(ru.giv13.infocrm.user.EPermisson).USER_CREATE)")
    public ResponseEntity<Response> create(@Validated(UserRequestDto.create.class) @ModelAttribute UserRequestDto userRequestDto) {
        User user = userService.create(userRequestDto);

        Response response = new Response(
                new Noty(Noty.NotyType.SUCCESS, "Пользователь " + user.getName() + " добавлен"),
                new Ajax(Ajax.AjaxType.CREATE, "#users tbody", viewRenderer.renderMacro("user/user", user))
        );

        return ResponseEntity.ok(response);
    }

    @ResponseBody
    @PutMapping("{id}")
    @PreAuthorize("hasAuthority(T(ru.giv13.infocrm.user.EPermisson).USER_UPDATE)")
    public ResponseEntity<Response> update(@PathVariable("id") Integer id, @Validated(UserRequestDto.update.class) @ModelAttribute UserRequestDto userRequestDto) {
        User user = userService.update(id, userRequestDto);

        Response response = new Response(
                new Noty(Noty.NotyType.INFO, "Пользователь " + user.getName() + " обновлен"),
                new Ajax(Ajax.AjaxType.UPDATE, "#users tbody [data-id=" + user.getId() + "]", viewRenderer.renderMacro("user/user", user))
        );

        return ResponseEntity.ok(response);
    }

    @ResponseBody
    @DeleteMapping("{id}")
    @PreAuthorize("hasAuthority(T(ru.giv13.infocrm.user.EPermisson).USER_DELETE)")
    public ResponseEntity<Response> delete(@PathVariable("id") Integer id) {
        User user = userService.delete(id);

        Response response = new Response(
                new Noty(Noty.NotyType.ERROR, "Пользователь " + user.getName() + " удален"),
                new Ajax(Ajax.AjaxType.DELETE, "#users tbody [data-id=" + user.getId() + "]")
        );

        return ResponseEntity.ok(response);
    }
}
