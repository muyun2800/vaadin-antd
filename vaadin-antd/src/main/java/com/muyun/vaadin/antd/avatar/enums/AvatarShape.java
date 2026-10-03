package com.muyun.vaadin.antd.avatar.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum AvatarShape implements IEnum<String> {

    /**
     * 圆形
     */
    CIRCLE("circle"),

    /**
     * 方形
     */
    SQUARE("square");


    private String value;

    private AvatarShape(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static AvatarShape fromValue(String value) {
        return IEnum.fromValue(value, AvatarShape.class);
    }

}