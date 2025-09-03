package ru.giv13.infocrm.site;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.giv13.infocrm.response.Ajax;
import ru.giv13.infocrm.response.Noty;
import ru.giv13.infocrm.response.Response;
import ru.giv13.infocrm.system.ViewRenderer;

@Controller
@RequiredArgsConstructor
@RequestMapping("sites")
public class SiteController {
    private final ViewRenderer viewRenderer;
    private final SiteService siteService;

    @GetMapping
    @PreAuthorize("hasAuthority(T(ru.giv13.infocrm.user.EPermisson).SITE_READ)")
    public String getAll(Model model) {
        model.addAttribute("title", "Сайты");
        model.addAttribute("sites", siteService.getAll());
        return "site/list";
    }

    @ResponseBody
    @PostMapping("create")
    @PreAuthorize("hasAuthority(T(ru.giv13.infocrm.user.EPermisson).SITE_CREATE)")
    public ResponseEntity<Response> create(@Valid @ModelAttribute SiteRequestDto siteRequestDto) {
        Site site = siteService.create(siteRequestDto);

        Response response = new Response(
                new Noty(Noty.NotyType.SUCCESS, "Сайт " + site.getName() + " добавлен"),
                new Ajax(Ajax.AjaxType.CREATE, "#sites tbody", viewRenderer.renderMacro("site/site", site))
        );

        return ResponseEntity.ok(response);
    }

    @ResponseBody
    @PutMapping("{id}")
    @PreAuthorize("hasAuthority(T(ru.giv13.infocrm.user.EPermisson).SITE_UPDATE)")
    public ResponseEntity<Response> update(@PathVariable("id") Integer id, @Valid @ModelAttribute SiteRequestDto siteRequestDto) {
        Site site = siteService.update(id, siteRequestDto);

        Response response = new Response(
                new Noty(Noty.NotyType.INFO, "Сайт " + site.getName() + " обновлен"),
                new Ajax(Ajax.AjaxType.UPDATE, "#sites tbody [data-id=" + site.getId() + "]", viewRenderer.renderMacro("site/site", site))
        );

        return ResponseEntity.ok(response);
    }

    @ResponseBody
    @DeleteMapping("{id}")
    @PreAuthorize("hasAuthority(T(ru.giv13.infocrm.user.EPermisson).SITE_DELETE)")
    public ResponseEntity<Response> delete(@PathVariable("id") Integer id) {
        Site site = siteService.delete(id);

        Response response = new Response(
                new Noty(Noty.NotyType.ERROR, "Сайт " + site.getName() + " удален"),
                new Ajax(Ajax.AjaxType.DELETE, "#sites tbody [data-id=" + site.getId() + "]")
        );

        return ResponseEntity.ok(response);
    }
}
