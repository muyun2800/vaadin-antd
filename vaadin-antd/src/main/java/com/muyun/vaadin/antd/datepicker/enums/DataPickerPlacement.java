package com.muyun.vaadin.antd.datepicker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 选择框弹出的位置
 *
 * @author muyun
 **/
public enum DataPickerPlacement implements IEnum<String> {

    /**
     * 底部左侧
     */
    BOTTOM_LEFT("bottomLeft"),

    /**
     * 底部右侧
     */
    BOTTOM_RIGHT("bottomRight"),

    /**
     * 顶部左侧
     */
    TOP_LEFT("topLeft"),

    /**
     * 顶部右侧
     */
    TOP_RIGHT("topRight");


    private final String value;

    DataPickerPlacement(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DataPickerPlacement fromValue(String value) {
        return IEnum.fromValue(value, DataPickerPlacement.class);
    }

}