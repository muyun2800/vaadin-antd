package com.muyun.vaadin.antd.upload.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum UploadListType implements IEnum<String> {

    /**
     *
     */
    TYPE("text"),

    /**
     *
     */
    PICTURE("picture"),

    /**
     *
     */
    PICTURE_CARD("picture-card"),

    /**
     *
     */
    PICTURE_CIRCLE("picture-circle");


    private final String value;

    UploadListType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static UploadListType fromValue(String value) {
        return IEnum.fromValue(value, UploadListType.class);
    }

}