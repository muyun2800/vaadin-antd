package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * ButtonVariant
 *
 * @author muyun
 **/
public enum ButtonVariant implements IEnum<String> {

    /**
     *
     */
    OUTLINED("outlined"),

    /**
     *
     */
    DASHED("dashed"),

    /**
     *
     */
    SOLID("solid"),

    /**
     *
     */
    FILLED("filled"),

    /**
     *
     */
    TEXT("text"),

    /**
     *
     */
    LINK("link");

    private final String value;

    ButtonVariant(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ButtonVariant fromValue(String value) {
        return IEnum.fromValue(value, ButtonVariant.class);
    }

}