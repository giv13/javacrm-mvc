package ru.giv13.infocrm.response;

import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class Response {
    private final Noty noty;
    private final Ajax ajax;
    private final Map<String, List<String>> errors;

    public Response(Noty noty) {
        this.noty = noty;
        this.ajax = null;
        this.errors = null;
    }

    public Response(Noty noty, Ajax ajax) {
        this.noty = noty;
        this.ajax = ajax;
        this.errors = null;
    }

    public Response(Noty noty, Map<String, List<String>> errors) {
        this.noty = noty;
        this.ajax = null;
        this.errors = errors;
    }
}
