package ru.giv13.infocrm.system;

import freemarker.template.Template;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.freemarker.FreeMarkerConfigurer;
import ru.giv13.infocrm.user.User;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class ViewRenderer {
    private final FreeMarkerConfigurer freeMarkerConfigurer;

    public String renderMacro(String templateName, Object... args) {
        return renderMacro(templateName, "row", args);
    }

    public String renderMacro(String templateName, String macroName, Object... args) {
        try {
            StringBuilder callBuilder = new StringBuilder();
            callBuilder.append("<#import \"").append(templateName).append(".ftlh\" as lib>");
            callBuilder.append("<@lib.").append(macroName);

            Map<String, Object> params = new HashMap<>();
            User principal = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            params.put("principal", principal);
            for (int i = 0; i < args.length; i++) {
                params.put("arg" + i, args[i]);
                callBuilder.append(" arg").append(i);
            }
            callBuilder.append("/>");

            Template callTemplate = new Template("macroCall", new StringReader(callBuilder.toString()), freeMarkerConfigurer.getConfiguration());
            StringWriter writer = new StringWriter();
            callTemplate.process(params, writer);
            return writer.toString();
        } catch (Exception e) {
            throw new RuntimeException("Failed to call macro: " + macroName, e);
        }
    }
}
