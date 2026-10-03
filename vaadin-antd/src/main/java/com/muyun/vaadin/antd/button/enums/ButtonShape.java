package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 按钮形状
 *
 * @author muyun
 **/
public enum ButtonShape implements IEnum<String> {

    /**
     * 默认值。
     */
    DEFAULT("default"),

    /**
     *
     */
    CIRCLE("circle"),

    /**
     *
     */
    ROUND("round");

    private String value;

    private ButtonShape(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static ButtonShape fromValue(String value) {
        return IEnum.fromValue(value, ButtonShape.class);
    }
}