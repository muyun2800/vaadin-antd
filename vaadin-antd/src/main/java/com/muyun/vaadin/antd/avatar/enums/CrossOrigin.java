package com.muyun.vaadin.antd.avatar.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * CORS 属性设置
 *
 * @author muyun
 **/
public enum CrossOrigin implements IEnum<String> {

    /**
     * 空值（默认）
     */
    EMPTY(""),

    /**
     * 匿名跨域
     */
    ANONYMOUS("anonymous"),

    /**
     * 使用凭据跨域
     */
    USE_CREDENTIALS("use-credentials");


    private final String value;

    CrossOrigin(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CrossOrigin fromValue(String value) {
        return IEnum.fromValue(value, CrossOrigin.class);
    }

}