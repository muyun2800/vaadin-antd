package com.muyun.vaadin.antd.mentions.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 弹出层展示位置
 *
 * @author muyun
 **/
public enum MentionsPlacement implements IEnum<String> {

    /**
     * 顶部
     */
    TOP("top"),

    /**
     * 底部
     */
    BOTTOM("bottom");


    private final String value;

    MentionsPlacement(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static MentionsPlacement fromValue(String value) {
        return IEnum.fromValue(value, MentionsPlacement.class);
    }

}