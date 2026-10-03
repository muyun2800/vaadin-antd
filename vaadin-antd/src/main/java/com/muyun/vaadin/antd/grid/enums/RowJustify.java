package com.muyun.vaadin.antd.grid.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum RowJustify implements IEnum<String> {

    /**
     *
     */
    START("start"),

    /**
     *
     */
    END("end"),

    /**
     *
     */
    CENTER("center"),

    /**
     *
     */
    SPACE_AROUND("space-around"),

    /**
     *
     */
    SPACE_BETWEEN("space-between"),

    /**
     *
     */
    SPACE_EVENLY("space-evenly");


    private final String value;

    RowJustify(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static RowJustify fromValue(String value) {
        return IEnum.fromValue(value, RowJustify.class);
    }

}