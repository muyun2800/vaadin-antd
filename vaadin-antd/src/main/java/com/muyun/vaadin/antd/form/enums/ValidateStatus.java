package com.muyun.vaadin.antd.form.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 校验状态
 *
 * @author muyun
 **/
public enum ValidateStatus implements IEnum<String> {

    /**
     * 成功状态
     */
    SUCCESS("success"),

    /**
     * 警告状态
     */
    WARNING("warning"),

    /**
     * 错误状态
     */
    ERROR("error"),

    /**
     * 校验中状态
     */
    VALIDATING("validating"),

    /**
     *
     */
    EMPTY("");


    private final String value;

    ValidateStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ValidateStatus fromValue(String value) {
        return IEnum.fromValue(value, ValidateStatus.class);
    }

}