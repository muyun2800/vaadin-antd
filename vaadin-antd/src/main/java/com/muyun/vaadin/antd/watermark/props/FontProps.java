package com.muyun.vaadin.antd.watermark.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.common.enums.css.FontWeight;
import com.muyun.vaadin.antd.watermark.enums.FontStyle;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FontProps {

    public FontProps() {
        // nop
    }

    /**
     * 字体颜色
     * 默认值：rgba(0,0,0,.15)
     **/
    private String color;


    /**
     * 字体大小
     * 默认值：16
     **/
    private Double fontSize;


    /**
     * 字体粗细
     * 默认值：normal
     **/
    private Object fontWeight;

    public FontProps setFontWeight(Number fontWeight) {
        this.fontWeight = fontWeight;
        return this;
    }

    public FontProps setFontWeight(FontWeight fontWeight) {
        this.fontWeight = fontWeight;
        return this;
    }

    /**
     * 字体类型
     * 默认值：sans-serif
     **/
    private String fontFamily;


    /**
     * 字体样式
     * 默认值：normal
     **/
    private FontStyle fontStyle;


    /**
     * 指定文本对齐方向
     * 默认值：center
     *
     * @since 5.10.0
     **/
    private String textAlign;


}