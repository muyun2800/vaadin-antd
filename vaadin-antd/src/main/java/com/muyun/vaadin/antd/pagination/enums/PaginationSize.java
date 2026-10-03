package com.muyun.vaadin.antd.pagination.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 当为 small 时，是小尺寸分页
 *
 * @author muyun
 **/
public enum PaginationSize implements IEnum<String> {

    /**
     * 默认尺寸
     */
    DEFAULT("default"),

    /**
     * 小尺寸
     */
    SMALL("small");


    private final String value;

    PaginationSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PaginationSize fromValue(String value) {
        return IEnum.fromValue(value, PaginationSize.class);
    }

}