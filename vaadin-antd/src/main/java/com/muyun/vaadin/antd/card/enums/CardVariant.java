package com.muyun.vaadin.antd.card.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 卡片变体类型
 *
 * @author muyun
 **/
public enum CardVariant implements IEnum<String> {

    /**
     * 无边框
     */
    BORDERLESS("borderless"),

    /**
     * 带边框
     */
    OUTLINED("outlined");


    private final String value;

    CardVariant(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CardVariant fromValue(String value) {
        return IEnum.fromValue(value, CardVariant.class);
    }

}