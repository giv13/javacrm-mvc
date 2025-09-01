package ru.giv13.infocrm.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Noty {
    private final NotyType type;
    private final String text;

    public String getType() {
        return type.getName();
    }

    @Getter
    public enum NotyType {
        SUCCESS("success"),
        INFO("info"),
        ERROR("error");

        private final String name;

        NotyType(String name) {
            this.name = name;
        }
    }
}
