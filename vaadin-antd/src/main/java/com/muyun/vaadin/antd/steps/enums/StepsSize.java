package com.muyun.vaadin.antd.steps.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

public enum StepsSize implements IEnum<String> {

    DEFAULT("default"),

    SMALL("small");

    private final String value;

    StepsSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static StepsSize fromValue(String value) {
        return IEnum.fromValue(value, StepsSize.class);
    }
}
