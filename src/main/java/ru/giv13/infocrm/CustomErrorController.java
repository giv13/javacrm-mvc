package ru.giv13.infocrm;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomErrorController implements ErrorController {
    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());
            if (statusCode == HttpStatus.NOT_FOUND.value() || statusCode == HttpStatus.FORBIDDEN.value()) {
                model.addAttribute("color", "yellow");
                model.addAttribute("code", statusCode);
            }
            if (statusCode == HttpStatus.NOT_FOUND.value()) {
                model.addAttribute("title", "Страница не найдена");
                model.addAttribute("message", "Не смогли найти страницу.");
            } else if (statusCode == HttpStatus.FORBIDDEN.value()) {
                model.addAttribute("title", "Доступ закрыт");
                model.addAttribute("message", "У вас не хватает прав.");
            }
        }
        return "error";
    }
}
