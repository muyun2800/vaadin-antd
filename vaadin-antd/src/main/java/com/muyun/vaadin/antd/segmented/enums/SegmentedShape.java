package com.muyun.vaadin.antd.segmented.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 形状
 *
 * @author muyun
 **/
public enum SegmentedShape implements IEnum<String> {

    /**
     * 默认形状
     */
    DEFAULT("default"),

    /**
     * 圆角形状
     */
    ROUND("round");


    private final String value;

    SegmentedShape(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SegmentedShape fromValue(String value) {
        return IEnum.fromValue(value, SegmentedShape.class);
    }

}