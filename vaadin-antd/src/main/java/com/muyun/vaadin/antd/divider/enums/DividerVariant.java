package com.muyun.vaadin.antd.divider.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 分割线是虚线、点线还是实线
 *
 * @author muyun
 **/
public enum DividerVariant implements IEnum<String> {

    /**
     *
     */
    DASHED("dashed"),

    /**
     *
     */
    DOTTED("dotted"),

    /**
     *
     */
    SOLID("solid");


    private final String value;

    DividerVariant(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DividerVariant fromValue(String value) {
        return IEnum.fromValue(value, DividerVariant.class);
    }

}