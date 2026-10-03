package com.muyun.vaadin.antd.carousel.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 面板指示点位置
 *
 * @author muyun
 **/
public enum DotPosition implements IEnum<String> {

    /**
     * 顶部
     */
    TOP("top"),

    /**
     * 底部
     */
    BOTTOM("bottom"),

    /**
     * 左侧
     */
    LEFT("left"),

    /**
     * 右侧
     */
    RIGHT("right");


    private final String value;

    DotPosition(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DotPosition fromValue(String value) {
        return IEnum.fromValue(value, DotPosition.class);
    }

}