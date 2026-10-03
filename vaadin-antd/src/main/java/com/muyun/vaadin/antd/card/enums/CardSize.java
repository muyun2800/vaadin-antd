package com.muyun.vaadin.antd.card.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 卡片尺寸类型
 *
 * @author muyun
 **/
public enum CardSize implements IEnum<String> {

    /**
     * 默认尺寸
     */
    DEFAULT("default"),

    /**
     * 小尺寸
     */
    SMALL("small");


    private final String value;

    CardSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CardSize fromValue(String value) {
        return IEnum.fromValue(value, CardSize.class);
    }

}