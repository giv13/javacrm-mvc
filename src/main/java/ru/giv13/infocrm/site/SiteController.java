package ru.giv13.infocrm.site;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("sites")
public class SiteController {
    private final SiteService siteService;

    @GetMapping({"", "domains"})
    public String getAll(Model model) {
        model.addAttribute("title", "Сайты");
        model.addAttribute("sites", siteService.getAll());
        return "site/list";
    }
}
