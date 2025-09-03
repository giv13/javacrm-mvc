package ru.giv13.infocrm.system;

import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import ru.giv13.infocrm.user.EPermisson;
import ru.giv13.infocrm.user.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@ControllerAdvice
public class MenuControllerAdvice {
    private static final List<MenuItem> menu = new ArrayList<>();

    static {
        menu.add(new MenuItem("Сайты", "sites", List.of(EPermisson.SITE_READ), "globe"));
        menu.add(new MenuItem("Сотрудники", "users", List.of(EPermisson.USER_READ), "sitemap"));
    }

    @ModelAttribute("menu")
    public List<MenuItem> getMenu(HttpServletRequest request, @AuthenticationPrincipal User principal) {
        setActive(request.getRequestURI().split("/"));
        setVisible(getAuthorities(principal));
        return menu;
    }

    private Set<String> getAuthorities(User principal) {
        if (principal != null) {
            return principal.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toSet());
        }
        return null;
    }

    private void setVisible(Set<String> authorities) {
        setVisible(menu, authorities, true);
    }

    private void setVisible(List<MenuItem> menu, Set<String> authorities, boolean defaultValue) {
        for (MenuItem item : menu) {
            if (defaultValue) {
                boolean isVisible = authorities != null && item.getPermissions().stream().anyMatch(perm -> authorities.contains(perm.name()));
                item.setVisible(isVisible);
                if (!item.getSubmenu().isEmpty()) {
                    setVisible(item.getSubmenu(), authorities, isVisible);
                }
            } else {
                item.setVisible(false);
                if (!item.getSubmenu().isEmpty()) {
                    setVisible(item.getSubmenu(), authorities, false);
                }
            }
        }
    }

    private void setActive(String[] uri) {
        setActive(menu, uri, 0, true);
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
        private final List<EPermisson> permissions;
        private final String icon;
        private final List<MenuItem> submenu;
        private boolean isActive;
        private boolean isVisible;

        public MenuItem(String title, String url, List<EPermisson> permissions) {
            this(title, url, permissions, new ArrayList<>());
        }

        public MenuItem(String title, String url, List<EPermisson> permissions, String icon) {
            this(title, url, permissions, icon, new ArrayList<>());
        }

        public MenuItem(String title, String url, List<EPermisson> permissions, List<MenuItem> submenu) {
            this(title, url, permissions, "link", submenu);
        }

        public MenuItem(String title, String url, List<EPermisson> permissions, String icon, List<MenuItem> submenu) {
            this.title = title;
            this.url = url;
            this.permissions = permissions;
            this.icon = icon;
            this.submenu = submenu;
            this.isActive = false;
            this.isVisible = false;
        }

        public void setActive(boolean active) {
            isActive = active;
        }

        public void setVisible(boolean visible) {
            isVisible = visible;
        }
    }
}
