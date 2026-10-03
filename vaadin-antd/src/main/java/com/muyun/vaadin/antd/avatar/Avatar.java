package com.muyun.vaadin.antd.avatar;

import com.muyun.vaadin.antd.avatar.enums.AvatarShape;
import com.muyun.vaadin.antd.avatar.enums.CrossOrigin;
import com.muyun.vaadin.antd.avatar.event.AvatarErrorEvent;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.icon.Icon;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Avatar
 *
 * @author muyun
 **/
@JsModule("./antd/avatar/avatar.tsx")
@Tag("antd-avatar")
public class Avatar extends BaseAntdComponent<Avatar> {

    public Avatar() {
    }

    public Avatar(Icon icon) {
        this.setIcon(icon);
    }

    public Avatar(Icon icon, Number size) {
        this.setIcon(icon);
        this.setSize(size);
    }

    public Avatar(Icon icon, SizeType size) {
        this.setIcon(icon);
        this.setSize(size);
    }


    public String getText() {
        return getState(STATE_TEXT, String.class);
    }

    public Avatar setText(String text) {
        setState(STATE_TEXT, text);
        return this;
    }


    /**
     * 图像无法显示时的替代文本
     **/
    public String getAlt() {
        return getState("alt", String.class);
    }

    /**
     * 图像无法显示时的替代文本
     *
     * @param alt 默认值：-
     **/
    public Avatar setAlt(String alt) {
        setState("alt", alt);
        return this;
    }


    /**
     * 字符类型距离左右两侧边界单位像素
     **/
    public Double getGap() {
        return getState(STATE_GAP, Double.class);
    }

    /**
     * 字符类型距离左右两侧边界单位像素
     *
     * @param gap 默认值：4
     **/
    public Avatar setGap(Number gap) {
        setState(STATE_GAP, gap);
        return this;
    }


    /**
     * 指定头像的形状
     **/
    public AvatarShape getShape() {
        return getState(STATE_SHAPE, AvatarShape.class);
    }

    /**
     * 指定头像的形状
     *
     * @param shape 默认值：circle
     **/
    public Avatar setShape(AvatarShape shape) {
        setState(STATE_SHAPE, shape);
        return this;
    }


    /**
     * 设置头像的大小
     **/
    public Double getSize() {
        return getState(STATE_SIZE, Double.class);
    }

    /**
     * 设置头像的大小
     *
     * @param size 默认值：default
     **/
    public Avatar setSize(Number size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 设置头像的大小
     *
     * @param size 默认值：default
     **/
    public Avatar setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 设置头像的大小
     *
     * @param size 默认值：default
     **/
    public Avatar setSize(String size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 图片类头像的资源地址或者图片元素
     **/
    public String getSrc() {
        return getState(STATE_SRC, String.class);
    }

    /**
     * 图片类头像的资源地址或者图片元素
     *
     * @param src 默认值：-
     **/
    public Avatar setSrc(String src) {
        setState(STATE_SRC, src);
        return this;
    }


    /**
     * 设置图片类头像响应式资源地址
     **/
    public String getSrcSet() {
        return getState("srcSet", String.class);
    }

    /**
     * 设置图片类头像响应式资源地址
     *
     * @param srcSet 默认值：-
     **/
    public Avatar setSrcSet(String srcSet) {
        setState("srcSet", srcSet);
        return this;
    }


    /**
     * 图片是否允许拖动
     **/
    public Boolean getDraggable() {
        return getState(STATE_DRAGGABLE, Boolean.class);
    }

    /**
     * 图片是否允许拖动
     *
     * @param draggable 默认值：true
     **/
    public Avatar setDraggable(Boolean draggable) {
        setState(STATE_DRAGGABLE, draggable);
        return this;
    }


    /**
     * CORS 属性设置
     **/
    public CrossOrigin getCrossOrigin() {
        return getState("crossOrigin", CrossOrigin.class);
    }

    /**
     * CORS 属性设置
     *
     * @param crossOrigin 默认值：-
     **/
    public Avatar setCrossOrigin(CrossOrigin crossOrigin) {
        setState("crossOrigin", crossOrigin);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Avatar setHasIcon(boolean hasIcon) {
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
    public Avatar setIcon(Component icon) {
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
    public Avatar addErrorListener(ComponentEventListener<AvatarErrorEvent> listener) {
        super.addListener(AvatarErrorEvent.class, listener);
        return this;
    }


}