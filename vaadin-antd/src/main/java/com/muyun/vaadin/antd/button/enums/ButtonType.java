package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum ButtonType implements IEnum<String> {

    /**
     *
     */
    PRIMARY("primary"),

    /**
     *
     */
    DASHED("dashed"),

    /**
     *
     */
    LINK("link"),

    /**
     *
     */
    TEXT("text"),

    /**
     * 默认值。
     */
    DEFAULT("default");

    private String value;

    private ButtonType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ButtonType fromValue(String value) {
        return IEnum.fromValue(value, ButtonType.class);
    }

}