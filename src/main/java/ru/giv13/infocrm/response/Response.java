package ru.giv13.infocrm.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Response {
    private final Noty noty;
    private final Ajax ajax;
}
