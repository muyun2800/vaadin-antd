package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 断点类型
 *
 * @author muyun
 **/
public enum Breakpoint implements IEnum<String> {

    /**
     * 超大屏幕断点
     */
    XXL("xxl"),

    /**
     * 特大屏幕断点
     */
    XL("xl"),

    /**
     * 大屏幕断点
     */
    LG("lg"),

    /**
     * 中等屏幕断点
     */
    MD("md"),

    /**
     * 小屏幕断点
     */
    SM("sm"),

    /**
     * 超小屏幕断点
     */
    XS("xs");


    private final String value;

    Breakpoint(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Breakpoint fromValue(String value) {
        return IEnum.fromValue(value, Breakpoint.class);
    }

}