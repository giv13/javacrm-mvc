package ru.giv13.infocrm.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Ajax {
    private final AjaxType type;
    private final String parent;
    private final String entry;

    public String getType() {
        return type.getName();
    }

    @Getter
    public enum AjaxType {
        CREATE("create"),
        UPDATE("update"),
        DELETE("delete");

        private final String name;

        AjaxType(String name) {
            this.name = name;
        }
    }
}
