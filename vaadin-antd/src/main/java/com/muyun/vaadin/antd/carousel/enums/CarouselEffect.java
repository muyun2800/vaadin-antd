package com.muyun.vaadin.antd.carousel.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 动画效果函数
 *
 * @author muyun
 **/
public enum CarouselEffect implements IEnum<String> {

    /**
     * 滚动效果
     */
    SCROLLX("scrollx"),

    /**
     * 淡入淡出效果
     */
    FADE("fade");


    private final String value;

    CarouselEffect(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CarouselEffect fromValue(String value) {
        return IEnum.fromValue(value, CarouselEffect.class);
    }

}