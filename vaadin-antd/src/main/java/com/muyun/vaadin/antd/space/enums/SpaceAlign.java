package com.muyun.vaadin.antd.space.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 空间对齐方式枚举
 *
 * @author muyun
 **/
public enum SpaceAlign implements IEnum<String> {

    /**
     * 开始对齐
     */
    START("start"),

    /**
     * 结束对齐
     */
    END("end"),

    /**
     * 居中对齐
     */
    CENTER("center"),

    /**
     * 基线对齐
     */
    BASELINE("baseline");


    private final String value;

    SpaceAlign(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SpaceAlign fromValue(String value) {
        return IEnum.fromValue(value, SpaceAlign.class);
    }

}