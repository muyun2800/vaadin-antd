package com.muyun.vaadin.antd.tabs.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 页签位置
 *
 * @author muyun
 **/
public enum TabPosition implements IEnum<String> {

    /**
     * 顶部
     */
    TOP("top"),

    /**
     * 右侧
     */
    RIGHT("right"),

    /**
     * 底部
     */
    BOTTOM("bottom"),

    /**
     * 左侧
     */
    LEFT("left");


    private final String value;

    TabPosition(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TabPosition fromValue(String value) {
        return IEnum.fromValue(value, TabPosition.class);
    }

}