package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 预设状态颜色类型
 *
 * @author muyun
 **/
public enum PresetStatusColorType implements IEnum<String> {

    /**
     * 成功状态
     */
    SUCCESS("success"),

    /**
     * 处理中状态
     */
    PROCESSING("processing"),

    /**
     * 错误状态
     */
    ERROR("error"),

    /**
     * 默认状态
     */
    DEFAULT("default"),

    /**
     * 警告状态
     */
    WARNING("warning");


    private final String value;

    PresetStatusColorType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PresetStatusColorType fromValue(String value) {
        return IEnum.fromValue(value, PresetStatusColorType.class);
    }

}