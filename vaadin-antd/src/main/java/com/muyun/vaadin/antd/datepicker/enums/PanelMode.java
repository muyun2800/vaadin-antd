package com.muyun.vaadin.antd.datepicker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 面板模式
 *
 * @author muyun
 **/
public enum PanelMode implements IEnum<String> {

    /**
     * 时间模式
     */
    TIME("time"),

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
    YEAR("year"),

    /**
     * 十年模式
     */
    DECADE("decade");


    private final String value;

    PanelMode(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PanelMode fromValue(String value) {
        return IEnum.fromValue(value, PanelMode.class);
    }

}