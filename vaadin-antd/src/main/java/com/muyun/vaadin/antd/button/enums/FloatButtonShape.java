package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FloatButtonShape implements IEnum<String> {

    /**
     *
     */
    CIRCLE("circle"),

    /**
     *
     */
    SQUARE("square");

    private String value;

    private FloatButtonShape(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static FloatButtonShape fromValue(String value) {
        return IEnum.fromValue(value, FloatButtonShape.class);
    }
}