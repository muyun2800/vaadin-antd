package com.muyun.vaadin.antd.qrcode.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum QRCodeStatus implements IEnum<String> {


    /**
     *
     */
    ACTIVE("active"),

    /**
     *
     */
    EXPIRED("expired"),

    /**
     *
     */
    LOADING("loading"),

    /**
     *
     */
    SCANNED("scanned");


    private String value;

    private QRCodeStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static QRCodeStatus fromValue(String value) {
        return IEnum.fromValue(value, QRCodeStatus.class);
    }

}