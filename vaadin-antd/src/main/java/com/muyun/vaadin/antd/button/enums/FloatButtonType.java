package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FloatButtonType implements IEnum<String> {

    /**
     *
     */
    DEFAULT("default"),

    /**
     *
     */
    PRIMARY("primary");


    private String value;

    private FloatButtonType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FloatButtonType fromValue(String value) {
        return IEnum.fromValue(value, FloatButtonType.class);
    }

}