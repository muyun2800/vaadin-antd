package com.muyun.vaadin.antd.tag;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.tag.event.TagCloseEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.STATE_TEXT;

/**
 * Tag
 *
 * @author muyun
 **/

@JsModule("./antd/tag/tag.tsx")
@CssImport(value = "./antd/tag/tag.css")
@com.vaadin.flow.component.Tag("antd-tag")
public class Tag extends BaseAntdComponent<Tag> {

    public Tag() {
    }

    public Tag(String text) {
        setText(text);
    }

    /**
     * @param text
     * @param color
     */
    public Tag(String text, String color) {
        setText(text);
        setColor(color);
    }


    public String getText() {
        return getState(STATE_TEXT, String.class);
    }

    public Tag setText(String text) {
        setState(STATE_TEXT, text);
        return this;
    }

    /**
     * 标签色
     **/
    public String getColor() {
        return getState("color", String.class);
    }

    /**
     * 标签色
     *
     * @param color 默认值：-
     **/
    public Tag setColor(String color) {
        setState("color", color);
        return this;
    }

    /**
     * 是否有边框
     **/
    public Boolean getBordered() {
        return getState("bordered", Boolean.class);
    }

    /**
     * 是否有边框
     *
     * @param bordered 默认值：true
     **/
    public Tag setBordered(Boolean bordered) {
        setState("bordered", bordered);
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Tag setHasCloseIcon(boolean hasCloseIcon) {
        setState("hasCloseIcon", hasCloseIcon);
        return this;
    }

    /**
     *
     **/
    public String getCloseIcon() {
        throw new UnsupportedOperationException();
    }


    public Tag setDefaultCloseIconEnabled(Boolean defaultCloseIconEnabled) {
        setState("defaultCloseIconEnabled", defaultCloseIconEnabled);
        return this;
    }


    /**
     *
     **/
    public Tag setCloseIcon(Component closeIcon) {
        closeIcon.getStyle().setMarginInlineStart("3px");
        Element closeIconWrapper = getContentElement("closeIconWrapper");
        setHasCloseIcon(true);
        closeIconWrapper.removeAllChildren();
        closeIconWrapper.appendChild(closeIcon.getElement());
        return this;
    }

    /**
     *
     **/
    private Tag setHasIcon(boolean hasIcon) {
        setState("hasIcon", hasIcon);
        return this;
    }

    /**
     *
     **/
    public String getIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Tag setIcon(Component icon) {
        Element iconWrapper = getContentElement("iconWrapper");
        if (icon == null) {
            setHasIcon(false);
            iconWrapper.removeAllChildren();
        } else {
            setHasIcon(true);
            iconWrapper.removeAllChildren();
            iconWrapper.appendChild(icon.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Tag addCloseListener(ComponentEventListener<TagCloseEvent> listener) {
        super.addListener(TagCloseEvent.class, listener);
        return this;
    }

}