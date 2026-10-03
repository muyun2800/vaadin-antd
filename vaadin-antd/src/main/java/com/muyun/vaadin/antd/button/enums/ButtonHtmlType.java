package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 按钮形状
 *
 * @author muyun
 **/
public enum ButtonHtmlType implements IEnum<String> {

    /**
     *
     */
    SUBMIT("submit"),

    /**
     *
     */
    RESET("reset"),

    /**
     * 默认值
     */
    BUTTON("button");

    private String value;

    private ButtonHtmlType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ButtonHtmlType fromValue(String value) {
        return IEnum.fromValue(value, ButtonHtmlType.class);
    }

}