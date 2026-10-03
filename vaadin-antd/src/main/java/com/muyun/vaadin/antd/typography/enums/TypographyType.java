package com.muyun.vaadin.antd.typography.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum TypographyType implements IEnum<String> {

    /*
     */
    SECONDARY("secondary"),

    /**
     *
     */
    SUCCESS("success"),
    /**
     *
     */
    WARNING("warning"),

    /**
     *
     */
    DANGER("danger");


    private final String value;

    TypographyType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TypographyType fromValue(String value) {
        return IEnum.fromValue(value, TypographyType.class);
    }

}