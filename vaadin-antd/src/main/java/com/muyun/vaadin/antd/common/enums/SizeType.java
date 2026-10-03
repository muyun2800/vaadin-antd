package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 对应 antd的SizeType
 *
 * @author muyun
 **/
public enum SizeType implements IEnum<String> {

    /**
     * 大尺寸
     */
    LARGE("large"),

    /**
     * 中等尺寸
     */
    MIDDLE("middle"),

    /**
     * 小尺寸
     */
    SMALL("small");


    private final String value;

    SizeType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SizeType fromValue(String value) {
        return IEnum.fromValue(value, SizeType.class);
    }

}