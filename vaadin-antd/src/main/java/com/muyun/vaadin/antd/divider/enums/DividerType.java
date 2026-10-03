package com.muyun.vaadin.antd.divider.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 水平还是垂直类型
 *
 * @author muyun
 **/
public enum DividerType implements IEnum<String> {

    /**
     *
     */
    HORIZONTAL("horizontal"),

    /**
     *
     */
    VERTICAL("vertical");


    private final String value;

    DividerType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DividerType fromValue(String value) {
        return IEnum.fromValue(value, DividerType.class);
    }

}