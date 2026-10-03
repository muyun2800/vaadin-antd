package com.muyun.vaadin.antd.watermark.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FontStyle implements IEnum<String> {

    /**
     * 无样式（通常用于重置或覆盖继承的样式）
     */
    NONE("none"),

    /**
     * 正常（标准）字体
     */
    NORMAL("normal"),

    /**
     * 斜体（使用专门的斜体字形）
     */
    ITALIC("italic"),


    /**
     * 倾斜体（将正常字形通过几何变换倾斜得到）
     */
    OBLIQUE("oblique");


    private final String value;

    FontStyle(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FontStyle fromValue(String value) {
        return IEnum.fromValue(value, FontStyle.class);
    }

}