package ru.giv13.infocrm.site;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.giv13.infocrm.site.dto.SiteCreateDto;

@Controller
@RequiredArgsConstructor
@RequestMapping("sites")
public class SiteController {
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
    public SiteCreateDto create(@Valid @ModelAttribute SiteCreateDto siteCreate) {
        return siteCreate;
    }
}
