package com.muyun.vaadin.antd.pagination.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 对齐方式
 *
 * @author muyun
 **/
public enum PaginationPosition implements IEnum<String> {

    /**
     *
     */
    TOP("top"),

    /**
     *
     */
    BOTTOM("bottom"),

    /**
     *
     */
    BOTH("both");


    private final String value;

    PaginationPosition(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PaginationPosition fromValue(String value) {
        return IEnum.fromValue(value, PaginationPosition.class);
    }

}