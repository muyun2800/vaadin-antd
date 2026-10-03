package com.muyun.vaadin.antd.badge.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum BadgeSize implements IEnum<String> {

    /**
     * 默认尺寸
     */
    DEFAULT("default"),

    /**
     * 小尺寸
     */
    SMALL("small");


    private final String value;

    BadgeSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static BadgeSize fromValue(String value) {
        return IEnum.fromValue(value, BadgeSize.class);
    }

}