package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * @author muyun
 **/
public enum Direction implements IEnum<String> {

    HORIZONTAL("horizontal"),
    VERTICAL("vertical");

    private final String value;

    Direction(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Direction fromValue(String value) {
        return IEnum.fromValue(value, Direction.class);
    }
}
