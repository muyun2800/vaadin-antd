package com.muyun.vaadin.antd.list.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * list 的尺寸
 *
 * @author muyun
 **/
public enum ListSize implements IEnum<String> {

    /**
     * 默认尺寸
     */
    DEFAULT("default"),

    /**
     * 大尺寸
     */
    LARGE("large"),

    /**
     * 小尺寸
     */
    SMALL("small");


    private final String value;

    ListSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ListSize fromValue(String value) {
        return IEnum.fromValue(value, ListSize.class);
    }

}