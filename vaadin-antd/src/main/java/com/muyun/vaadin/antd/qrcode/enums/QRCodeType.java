package com.muyun.vaadin.antd.qrcode.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 渲染类型
 *
 * @author muyun
 **/
public enum QRCodeType implements IEnum<String> {

    /**
     * Canvas渲染
     */
    CANVAS("canvas"),

    /**
     * SVG渲染
     */
    SVG("svg");


    private final String value;

    QRCodeType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static QRCodeType fromValue(String value) {
        return IEnum.fromValue(value, QRCodeType.class);
    }

}