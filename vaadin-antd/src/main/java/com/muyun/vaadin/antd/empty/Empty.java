package com.muyun.vaadin.antd.empty;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactNodeStatus;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

/**
 * Empty
 *
 * @author muyun
 **/
@JsModule("./antd/empty/empty.tsx")
@Tag("antd-empty")
public class Empty extends BaseAntdComponent<Empty> {

    public Empty() {
        // nop
    }


    /**
     * 图片样式
     **/
    public ReactStyle getImageStyle() {
        return getState("imageStyle", ReactStyle.class);
    }

    /**
     * 图片样式
     *
     * @param imageStyle 默认值：-
     **/
    public Empty setImageStyle(ReactStyle imageStyle) {
        setState("imageStyle", imageStyle);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Empty setHasDescription(ReactNodeStatus descriptionStatus) {
        setState("descriptionStatus", descriptionStatus);
        return this;
    }


    /**
     *
     **/
    public String getDescription() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Empty setDescription(String descriptionText) {
        setHasDescription(ReactNodeStatus.HAS_VALUE);
        Element descriptionWrapper = getContentElement("descriptionWrapper");
        descriptionWrapper.setText(descriptionText);
        return this;
    }

    /**
     *
     **/
    public Empty setDescription(Component description) {
        // null是有意义的，当为null时，不显示描述
        Element descriptionWrapper = getContentElement("descriptionWrapper");
        if (description == null) {
            setHasDescription(ReactNodeStatus.NULL);
            descriptionWrapper.removeAllChildren();
        } else {
            setHasDescription(ReactNodeStatus.HAS_VALUE);
            descriptionWrapper.removeAllChildren();
            descriptionWrapper.appendChild(description.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Empty setHasImage(boolean hasImage) {
        setState("hasImage", hasImage);
        return this;
    }

    /**
     *
     **/
    public String getImage() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Empty setImage(Component image) {
        Element imageWrapper = getContentElement("imageWrapper");
        if (image == null) {
            setHasImage(false);
            imageWrapper.removeAllChildren();
        } else {
            setHasImage(true);
            imageWrapper.removeAllChildren();
            imageWrapper.appendChild(image.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}