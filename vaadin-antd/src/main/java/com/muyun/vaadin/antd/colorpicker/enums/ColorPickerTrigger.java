package com.muyun.vaadin.antd.colorpicker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 颜色选择器的触发模式
 *
 * @author muyun
 **/
public enum ColorPickerTrigger implements IEnum<String> {

    /**
     * 点击触发
     */
    CLICK("click"),

    /**
     * 悬停触发
     */
    HOVER("hover");


    private final String value;

    ColorPickerTrigger(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ColorPickerTrigger fromValue(String value) {
        return IEnum.fromValue(value, ColorPickerTrigger.class);
    }

}