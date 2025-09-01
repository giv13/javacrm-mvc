package ru.giv13.infocrm.system;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.util.HtmlUtils;

public interface JsonConvertible {
    default String toJson() {
        try {
            return HtmlUtils.htmlEscape(new ObjectMapper().writeValueAsString(this));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("JSON conversion failed", e);
        }
    }
}
