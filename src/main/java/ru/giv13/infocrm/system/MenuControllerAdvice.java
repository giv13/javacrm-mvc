package ru.giv13.infocrm.system;

import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class MenuControllerAdvice {
    private static final List<MenuItem> menu = new ArrayList<>();

    static {
        menu.add(new MenuItem("Сайты", "/sites", "globe", new ArrayList<>(List.of(
                new MenuItem("Домены", "/sites/domains")
        ))));
        menu.add(new MenuItem("Пункт меню", "/test"));
    }

    @ModelAttribute
    public void getMenu(Model model, HttpServletRequest request) {
        setActive(request.getRequestURI().split("/"));
        model.addAttribute("menu", menu);
    }

    private void setActive(String[] uri) {
        setActive(menu, uri, 1, true);
    }

    private void setActive(List<MenuItem> menu, String[] uri, int level, boolean defaultValue) {
        for (MenuItem item : menu) {
            if (defaultValue) {
                String uriLevel = level < uri.length ? uri[level] : null;
                boolean isActive = item.getUrl().split("/")[level].equals(uriLevel);
                item.setActive(isActive);
                if (!item.getSubmenu().isEmpty()) {
                    setActive(item.getSubmenu(), uri, level + 1, isActive);
                }
            } else {
                item.setActive(false);
                if (!item.getSubmenu().isEmpty()) {
                    setActive(item.getSubmenu(), uri, level + 1, false);
                }
            }
        }
    }

    @Getter
    public static class MenuItem {
        private final String title;
        private final String url;
        private final String icon;
        private final List<MenuItem> submenu;
        private boolean isActive;

        public MenuItem(String title, String url) {
            this(title, url, "link", new ArrayList<>());
        }

        public MenuItem(String title, String url, String icon) {
            this(title, url, icon, new ArrayList<>());
        }

        public MenuItem(String title, String url, List<MenuItem> submenu) {
            this(title, url, "link", submenu);
        }

        public MenuItem(String title, String url, String icon, List<MenuItem> submenu) {
            this.title = title;
            this.url = url;
            this.icon = icon;
            this.submenu = submenu;
            this.isActive = false;
        }

        public void setActive(boolean active) {
            isActive = active;
        }
    }
}
