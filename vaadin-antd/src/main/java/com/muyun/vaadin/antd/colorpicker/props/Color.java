package com.muyun.vaadin.antd.colorpicker.props;

import cn.hutool.core.annotation.Alias;
import cn.hutool.core.img.ColorUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * Color
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Color {

    /**
     * red
     */
    @Alias("r")
    @JsonProperty("r")
    private int red;


    /**
     *
     */
    @Alias("g")
    @JsonProperty("g")
    private int green;


    /**
     *
     */
    @Alias("b")
    @JsonProperty("b")
    private int blue;


    /**
     *
     */
    @Alias("a")
    @JsonProperty("a")
    private int alpha;


    public Color(int red, int green, int blue, int alpha) {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
    }

    public Color(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = 255;
    }

    public Color() {
    }


    /**
     * 16进制颜色值转换为Color对象, 例如 #fcf6d6
     *
     * @param hex
     */
    public Color(String hex) {
        java.awt.Color awtColor = ColorUtil.hexToColor(hex);
        this.red = awtColor.getRed();
        this.green = awtColor.getGreen();
        this.blue = awtColor.getBlue();
    }


    /**
     * @return 例如 #fcf6d6
     */
    public String toHex() {
        return ColorUtil.toHex(this.red, this.green, this.blue);
    }


}