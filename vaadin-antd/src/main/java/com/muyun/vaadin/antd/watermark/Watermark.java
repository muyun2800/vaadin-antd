package com.muyun.vaadin.antd.watermark;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.watermark.props.FontProps;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Watermark
 *
 * @author muyun
 **/
@JsModule("./antd/watermark/watermark.tsx")
@Tag("antd-watermark")
public class Watermark extends BaseAntdComponent<Watermark> implements HasChildren<Watermark> {

    public Watermark() {
        // nop
    }


    /**
     * 水印的宽度，content 的默认值为自身的宽度
     **/
    public Double getWidth() {
        return getState(STATE_WIDTH, Double.class);
    }

    /**
     * 水印的宽度，content 的默认值为自身的宽度
     *
     * @param width 默认值：120
     **/
    public Watermark setWidth(Number width) {
        setState(STATE_WIDTH, width);
        return this;
    }


    /**
     * 水印的高度，content 的默认值为自身的高度
     **/
    public Double getHeight() {
        return getState(STATE_HEIGHT, Double.class);
    }

    /**
     * 水印的高度，content 的默认值为自身的高度
     *
     * @param height 默认值：64
     **/
    public Watermark setHeight(Number height) {
        setState(STATE_HEIGHT, height);
        return this;
    }


    /**
     * 是否将水印传导给弹出组件如 Modal、Drawer
     **/
    public Boolean getInherit() {
        return getState("inherit", Boolean.class);
    }

    /**
     * 是否将水印传导给弹出组件如 Modal、Drawer
     *
     * @param inherit 默认值：true
     **/
    public Watermark setInherit(Boolean inherit) {
        setState("inherit", inherit);
        return this;
    }


    /**
     * 水印绘制时，旋转的角度，单位 °
     **/
    public Double getRotate() {
        return getState("rotate", Double.class);
    }

    /**
     * 水印绘制时，旋转的角度，单位 °
     *
     * @param rotate 默认值：-22
     **/
    public Watermark setRotate(Number rotate) {
        setState("rotate", rotate);
        return this;
    }


    /**
     * 追加的水印元素的 z-index
     **/
    public Double getZIndex() {
        return getState("zIndex", Double.class);
    }

    /**
     * 追加的水印元素的 z-index
     *
     * @param zIndex 默认值：9
     **/
    public Watermark setZIndex(Number zIndex) {
        setState("zIndex", zIndex);
        return this;
    }


    /**
     * 图片源，建议导出 2 倍或 3 倍图，优先级高 (支持 base64 格式)
     **/
    public String getImage() {
        return getState("image", String.class);
    }

    /**
     * 图片源，建议导出 2 倍或 3 倍图，优先级高 (支持 base64 格式)
     *
     * @param image 默认值：-
     **/
    public Watermark setImage(String image) {
        setState("image", image);
        return this;
    }


    /**
     * 水印文字内容
     **/
    public String getContent() {
        return getState("content", String.class);
    }

    /**
     * 水印文字内容
     *
     * @param content 默认值：-
     **/
    public Watermark setContent(String... content) {
        setState("content", content);
        return this;
    }


    /**
     * 文字样式
     **/
    public String getFont() {
        return getState("font", String.class);
    }

    /**
     * 文字样式
     *
     * @param font 默认值：Font
     **/
    public Watermark setFont(FontProps font) {
        setState("font", font);
        return this;
    }


    /**
     * 水印之间的间距
     **/
    public Double getGap() {
        return getState(STATE_GAP, Double.class);
    }

    /**
     * 水印之间的间距
     *
     * @param gap 默认值：[100, 100]
     **/
    public Watermark setGap(Number gap) {
        setState(STATE_GAP, gap);
        return this;
    }


    /**
     * 水印距离容器左上角的偏移量，默认为 gap/2
     **/
    public Double getOffset() {
        return getState(STATE_OFFSET, Double.class);
    }

    /**
     * 水印距离容器左上角的偏移量，默认为 gap/2
     *
     * @param offset 默认值：[gap[0]/2, gap[1]/2]
     **/
    public Watermark setOffset(Number offset) {
        setState(STATE_OFFSET, offset);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}