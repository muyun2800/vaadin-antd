package com.muyun.vaadin.antd.progress.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum ProgressType implements IEnum<String> {

    /**
     *
     */
    LINE("line"),

    /**
     *
     */
    CIRCLE("circle"),

    /**
     *
     */
    DASHBOARD("dashboard");


    private final String value;

    ProgressType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ProgressType fromValue(String value) {
        return IEnum.fromValue(value, ProgressType.class);
    }

}