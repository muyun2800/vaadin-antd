package com.muyun.vaadin.antd.datepicker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 选择器模式
 *
 * @author muyun
 **/
public enum PickerMode implements IEnum<String> {

    /**
     * 日期模式
     */
    DATE("date"),

    /**
     * 周模式
     */
    WEEK("week"),

    /**
     * 月份模式
     */
    MONTH("month"),

    /**
     * 季度模式
     */
    QUARTER("quarter"),

    /**
     * 年份模式
     */
    YEAR("year");


    private final String value;

    PickerMode(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PickerMode fromValue(String value) {
        return IEnum.fromValue(value, PickerMode.class);
    }

}