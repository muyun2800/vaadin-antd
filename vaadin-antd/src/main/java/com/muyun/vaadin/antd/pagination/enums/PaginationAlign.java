package com.muyun.vaadin.antd.pagination.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 对齐方式
 *
 * @author muyun
 **/
public enum PaginationAlign implements IEnum<String> {

    /**
     * 开始对齐
     */
    START("start"),

    /**
     * 居中对齐
     */
    CENTER("center"),

    /**
     * 结束对齐
     */
    END("end");


    private final String value;

    PaginationAlign(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PaginationAlign fromValue(String value) {
        return IEnum.fromValue(value, PaginationAlign.class);
    }

}