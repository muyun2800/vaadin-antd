package com.muyun.vaadin.antd.image;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.Clickable;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.image.event.ImageErrorEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Image
 *
 * @author muyun
 **/

@JsModule("./antd/image/image.tsx")
@Tag("antd-image")
public class Image extends BaseAntdComponent<Image> implements HasChildren<Image>, Clickable<Image> {

    public Image() {
        setPreview(false);
    }


    public Image(String src, String alt) {
        setSrc(src);
        setAlt(alt);
        setPreview(false);
    }


    /**
     * 图像描述
     **/
    public String getAlt() {
        return getState("alt", String.class);
    }

    /**
     * 图像描述
     *
     * @param alt 默认值：-
     **/
    public Image setAlt(String alt) {
        setState("alt", alt);
        return this;
    }


    /**
     * 加载失败容错地址
     **/
    public String getFallback() {
        return getState("fallback", String.class);
    }

    /**
     * 加载失败容错地址
     *
     * @param fallback 默认值：-
     **/
    public Image setFallback(String fallback) {
        setState("fallback", fallback);
        return this;
    }


    /**
     * 图像高度
     **/
    public Double getHeight() {
        return getState(STATE_HEIGHT, Double.class);
    }

    /**
     * 图像高度
     *
     * @param height 默认值：-
     **/
    public Image setHeight(Number height) {
        setState(STATE_HEIGHT, height);
        return this;
    }


    /**
     * 预览参数，为 false 时禁用
     **/
    public Boolean getPreview() {
        return getState("preview", Boolean.class);
    }

    /**
     * 预览参数，为 false 时禁用
     *
     * @param preview 默认值：true
     **/
    public Image setPreview(Boolean preview) {
        setState("preview", preview);
        return this;
    }


    /**
     * 图片地址
     **/
    public String getSrc() {
        return getState(STATE_SRC, String.class);
    }

    /**
     * 图片地址
     *
     * @param src 默认值：-
     **/
    public Image setSrc(String src) {
        setState(STATE_SRC, src);
        return this;
    }


    /**
     * 图像宽度
     **/
    public Double getWidth() {
        return getState(STATE_WIDTH, Double.class);
    }

    /**
     * 图像宽度
     *
     * @param width 默认值：-
     **/
    public Image setWidth(String width) {
        setState(STATE_WIDTH, width);
        return this;
    }

    /**
     * 图像宽度
     *
     * @param width 默认值：-
     **/
    public Image setWidth(Number width) {
        setState(STATE_WIDTH, width);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Image setHasPlaceholder(boolean hasPlaceholder) {
        setState("hasPlaceholder", hasPlaceholder);
        return this;
    }

    /**
     *
     **/
    public String getPlaceholder() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Image setPlaceholder(String placeholderText) {
        setHasPlaceholder(true);
        Element placeholderWrapper = getContentElement("placeholderWrapper");
        placeholderWrapper.setText(placeholderText);
        return this;
    }

    /**
     *
     **/
    public Image setPlaceholder(Component placeholder) {
        Element placeholderWrapper = getContentElement("placeholderWrapper");
        if (placeholder == null) {
            setHasPlaceholder(false);
            placeholderWrapper.removeAllChildren();
        } else {
            setHasPlaceholder(true);
            placeholderWrapper.removeAllChildren();
            placeholderWrapper.appendChild(placeholder.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Image addErrorListener(ComponentEventListener<ImageErrorEvent> listener) {
        super.addListener(ImageErrorEvent.class, listener);
        return this;
    }


}