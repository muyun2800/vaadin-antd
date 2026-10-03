package com.muyun.vaadin.antd.qrcode.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 二维码纠错等级
 *
 * @author muyun
 **/
public enum QRCodeErrorLevel implements IEnum<String> {

    /**
     * 低纠错等级
     */
    L("L"),

    /**
     * 中纠错等级
     */
    M("M"),

    /**
     * 容错等级
     */
    Q("Q"),

    /**
     * 高纠错等级
     */
    H("H");


    private final String value;

    QRCodeErrorLevel(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static QRCodeErrorLevel fromValue(String value) {
        return IEnum.fromValue(value, QRCodeErrorLevel.class);
    }

}