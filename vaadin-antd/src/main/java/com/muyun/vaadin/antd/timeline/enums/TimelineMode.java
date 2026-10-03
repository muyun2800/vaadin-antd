package com.muyun.vaadin.antd.timeline.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 通过设置 mode 可以改变时间轴和内容的相对位置
 *
 * @author muyun
 **/
public enum TimelineMode implements IEnum<String> {

    /**
     * 时间轴在左侧
     */
    LEFT("left"),

    /**
     * 时间轴交替显示
     */
    ALTERNATE("alternate"),

    /**
     * 时间轴在右侧
     */
    RIGHT("right");


    private final String value;

    TimelineMode(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TimelineMode fromValue(String value) {
        return IEnum.fromValue(value, TimelineMode.class);
    }

}