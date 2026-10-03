package com.muyun.vaadin.antd.steps.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 步骤条类型
 */
public enum StepsType implements IEnum<String> {

    DEFAULT("default"),
    NAVIGATION("navigation"),
    INLINE("inline");

    private final String value;

    StepsType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static StepsType fromValue(String value) {
        return IEnum.fromValue(value, StepsType.class);
    }
}
