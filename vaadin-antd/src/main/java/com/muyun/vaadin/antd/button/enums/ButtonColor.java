package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 按钮颜色 参见：<a href="https://ant-design.antgroup.com/docs/spec/colors-cn">色彩</a>
 *
 * @author muyun
 **/
public enum ButtonColor implements IEnum<String> {

    /**
     * 默认值
     */
    DEFAULT("default"),

    /**
     * Primary
     */
    PRIMARY("primary"),

    /**
     *
     */
    DANGER("danger"),

    /**
     * Daybreak Blue / 拂晓蓝
     */
    BLUE("blue"),

    /*
     *  Golden Purple / 酱紫
     */
    PURPLE("purple"),

    /**
     * Cyan / 明青
     */
    CYAN("cyan"),

    /**
     * Polar Green / 极光绿
     */
    GREEN("green"),

    /**
     * Magenta / 法式洋红
     */
    MAGENTA("magenta"),

    /**
     *
     */
    PINK("pink"),

    /**
     * Dust Red / 薄暮
     */
    RED("red"),

    /**
     * Sunset Orange / 日暮
     */
    ORANGE("orange"),

    /**
     *
     */
    YELLOW("yellow"),

    /**
     * Volcano / 火山
     */
    VOLOVANO("volcano"),

    /**
     * Geek Blue / 极客蓝
     */
    GEEKBLUE("geekblue"),

    /**
     * Lime / 青柠
     */
    LIME("lime"),

    /**
     * Calendula Gold / 金盏花
     */
    GOLD("gold");

    private String value;

    private ButtonColor(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static ButtonColor fromValue(String value) {
        return IEnum.fromValue(value, ButtonColor.class);
    }

}