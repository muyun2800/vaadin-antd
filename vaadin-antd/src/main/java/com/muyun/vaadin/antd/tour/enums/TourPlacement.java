package com.muyun.vaadin.antd.tour.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 引导卡片相对于目标元素的位置
 *
 * @author muyun
 **/
public enum TourPlacement implements IEnum<String> {

    /**
     * 居中
     */
    CENTER("center"),

    /**
     * 左侧
     */
    LEFT("left"),

    /**
     * 左上
     */
    LEFT_TOP("leftTop"),

    /**
     * 左下
     */
    LEFT_BOTTOM("leftBottom"),

    /**
     * 右侧
     */
    RIGHT("right"),

    /**
     * 右上
     */
    RIGHT_TOP("rightTop"),

    /**
     * 右下
     */
    RIGHT_BOTTOM("rightBottom"),

    /**
     * 顶部
     */
    TOP("top"),

    /**
     * 上左
     */
    TOP_LEFT("topLeft"),

    /**
     * 上右
     */
    TOP_RIGHT("topRight"),

    /**
     * 底部
     */
    BOTTOM("bottom"),

    /**
     * 下左
     */
    BOTTOM_LEFT("bottomLeft"),

    /**
     * 下右
     */
    BOTTOM_RIGHT("bottomRight");


    private final String value;

    TourPlacement(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TourPlacement fromValue(String value) {
        return IEnum.fromValue(value, TourPlacement.class);
    }

}