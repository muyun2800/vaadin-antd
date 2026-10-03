package com.muyun.vaadin.antd.timeline.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 自定义节点位置
 *
 * @author muyun
 **/
public enum TimelineItemPosition implements IEnum<String> {

    /**
     * 节点在左侧
     */
    LEFT("left"),

    /**
     * 节点在右侧
     */
    RIGHT("right");


    private final String value;

    TimelineItemPosition(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TimelineItemPosition fromValue(String value) {
        return IEnum.fromValue(value, TimelineItemPosition.class);
    }

}