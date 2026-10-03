package com.muyun.vaadin.antd.progress.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum ProgressStatus implements IEnum<String> {

    /**
     *
     */
    SUCCESS("success"),

    /**
     *
     */
    NORMAL("normal"),

    /**
     * (仅限 line)
     */
    ACTIVE("active"),

    /**
     *
     */
    EXCEPTION("exception");


    private final String value;

    ProgressStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ProgressStatus fromValue(String value) {
        return IEnum.fromValue(value, ProgressStatus.class);
    }

}