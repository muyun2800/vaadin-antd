package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum AlignSelf implements IEnum<String> {

    /*
     *
     */
    AUTO("auto"),

    /*
     *
     */
    NORMAL("normal"),

    /*
     *
     */
    STRETCH("stretch"),

    /*
     *
     */
    UNSAFE("unsafe"),

    /*
     *
     */
    SAFE("safe"),

    /*
     *
     */
    CENTER("center"),

    /*
     *
     */
    START("start"),

    /*
     *
     */
    END("end"),

    /*
     *
     */
    FLEX_START("flex-start"),

    /*
     *
     */
    FLEX_END("flex-end"),

    /*
     *
     */
    SELF_START("self-start"),

    /*
     *
     */
    SELF_END("self-end"),

    /*
     *
     */
    BASELINE("baseline"),

    /*
     *
     */
    INITIAL("initial");

    private String value;

    private AlignSelf(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static AlignSelf fromValue(String value) {
        return IEnum.fromValue(value, AlignSelf.class);
    }

}