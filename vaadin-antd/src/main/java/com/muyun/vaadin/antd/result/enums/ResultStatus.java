package com.muyun.vaadin.antd.result.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum ResultStatus implements IEnum<String> {

    /**
     * 默认值
     */
    ERROR_403("403"),

    /**
     * Primary
     */
    ERROR_404("404"),

    /**
     *
     */
    ERROR_500("500"),

    /**
     *
     */
    SUCCESS("success"),

    /*
     *
     */
    ERRROR("error"),

    /**
     *
     */
    INFO("info"),

    /**
     *
     */
    WARNING("warning");


    private String value;

    private ResultStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static ResultStatus fromValue(String value) {
        return IEnum.fromValue(value, ResultStatus.class);
    }

}