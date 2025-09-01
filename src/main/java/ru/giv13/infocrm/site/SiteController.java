package ru.giv13.infocrm.site;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.giv13.infocrm.response.Ajax;
import ru.giv13.infocrm.response.Noty;
import ru.giv13.infocrm.response.Response;
import ru.giv13.infocrm.site.dto.SiteCreateDto;
import ru.giv13.infocrm.system.ViewRenderer;

@Controller
@RequiredArgsConstructor
@RequestMapping("sites")
public class SiteController {
    private final ViewRenderer viewRenderer;
    private final SiteService siteService;

    @GetMapping({"", "domains"})
    public String getAll(Model model) {
        model.addAttribute("title", "Сайты");
        model.addAttribute("sites", siteService.getAll());
        model.addAttribute("siteCreate", new SiteCreateDto());
        return "site/list";
    }

    @PostMapping("create")
    @ResponseBody
    public ResponseEntity<Response> create(@Valid @ModelAttribute SiteCreateDto siteCreate) {
        Site site = siteService.create(siteCreate);

        Response response = new Response(
                new Noty(Noty.NotyType.SUCCESS, "Сайт " + site.getName() + " добавлен"),
                new Ajax(Ajax.AjaxType.CREATE, "#sites tbody", viewRenderer.renderMacro("site/site", site))
        );

        return ResponseEntity.ok(response);
    }
}
