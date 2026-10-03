package com.muyun.vaadin.antd.steps.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 指定标签放置位置
 */
public enum StepsLabelPlacement implements IEnum<String> {

    HORIZONTAL("horizontal"),

    VERTICAL("vertical");

    private final String value;

    StepsLabelPlacement(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static StepsLabelPlacement fromValue(String value) {
        return IEnum.fromValue(value, StepsLabelPlacement.class);
    }
}
