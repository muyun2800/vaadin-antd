package com.muyun.vaadin.antd.steps.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

public enum StepsStatus implements IEnum<String> {

    WAIT("wait"),

    PROCESS("process"),

    FINISH("finish"),

    ERROR("error");

    private final String value;

    StepsStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static StepsStatus fromValue(String value) {
        return IEnum.fromValue(value, StepsStatus.class);
    }
}
