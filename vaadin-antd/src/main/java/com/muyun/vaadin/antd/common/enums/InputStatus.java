package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 校验状态
 *
 * @author muyun
 **/
public enum InputStatus implements IEnum<String> {

    /**
     * 警告状态
     */
    WARNING("warning"),

    /**
     * 错误状态
     */
    ERROR("error"),

    /**
     * 默认状态
     */
    EMPTY("");


    private final String value;

    InputStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static InputStatus fromValue(String value) {
        return IEnum.fromValue(value, InputStatus.class);
    }

}