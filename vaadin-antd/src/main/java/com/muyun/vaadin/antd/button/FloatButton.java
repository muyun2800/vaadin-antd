package com.muyun.vaadin.antd.button;

import com.muyun.vaadin.antd.button.enums.ButtonHtmlType;
import com.muyun.vaadin.antd.button.enums.FloatButtonShape;
import com.muyun.vaadin.antd.button.enums.FloatButtonType;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.Clickable;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * FloatButton
 *
 * @author muyun
 **/
@JsModule("./antd/button/float-button.tsx")
@Tag("antd-float-button")
public class FloatButton extends BaseAntdComponent<FloatButton> implements Clickable<FloatButton> {

    /**
     *
     */
    public FloatButton() {
        this.setIcon(false);
    }

    public FloatButton(Icon icon) {
        this.setIcon(icon);
    }

    public FloatButton setHasIcon(boolean hasIcon) {
        setState("hasIcon", hasIcon);
        return this;
    }

    public FloatButton setIcon(Icon icon) {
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


    public FloatButton setIcon(IconName iconName) {
        Icon icon = Icon.of(iconName);
        setIcon(icon);
        return this;
    }

    public FloatButton setIcon(boolean iconFlag) {
        if (!iconFlag) {
            setHasIcon(false);
            Element iconWrapper = getContentElement("iconWrapper");
            iconWrapper.removeAllChildren();
        }
        return this;
    }


    public String getDescription() {
        return getState("description", String.class);
    }

    /**
     * 文字及其它内容
     *
     * @param description 默认值：-
     **/
    public FloatButton setDescription(String description) {
        setState("description", description);
        return this;
    }

    public String getTooltip() {
        return getState("tooltip", String.class);
    }

    /**
     * 气泡卡片的内容
     *
     * @param tooltip 默认值：-
     **/
    public FloatButton setTooltip(String tooltip) {
        setState("tooltip", tooltip);
        return this;
    }

    public FloatButtonType getType() {
        return getState(STATE_TYPE, FloatButtonType.class);
    }

    /**
     * 设置按钮类型
     *
     * @param type 默认值：default
     **/
    public FloatButton setType(FloatButtonType type) {
        setState(STATE_TYPE, type);
        return this;
    }

    public FloatButtonShape getShape() {
        return getState(STATE_SHAPE, FloatButtonShape.class);
    }

    /**
     * 设置按钮形状
     *
     * @param shape 默认值：circle
     **/
    public FloatButton setShape(FloatButtonShape shape) {
        setState(STATE_SHAPE, shape);
        return this;
    }


    public String getHref() {
        return getState("href", String.class);
    }

    /**
     * 点击跳转的地址，指定此属性 button 的行为和 a 链接一致
     *
     * @param href 默认值：-
     **/
    public FloatButton setHref(String href) {
        setState("href", href);
        return this;
    }

    public String getTarget() {
        return getState(STATE_TARGET, String.class);
    }

    /**
     * 相当于 a 标签的 target 属性，href 存在时生效
     *
     * @param target 默认值：-
     **/
    public FloatButton setTarget(String target) {
        setState(STATE_TARGET, target);
        return this;
    }

    public ButtonHtmlType getHtmlType() {
        return getState("htmlType", ButtonHtmlType.class);
    }

    /**
     * 设置 button 原生的 type 值，可选值请参考 HTML 标准
     *
     * @param htmlType 默认值：button
     **/
    public FloatButton setHtmlType(ButtonHtmlType htmlType) {
        setState("htmlType", htmlType);
        return this;
    }

    public String getBadge() {
        return getState("badge", String.class);
    }

    /**
     * 带徽标数字的悬浮按钮（不支持 status 以及相关属性）
     *
     * @param badge 默认值：-
     **/
    public FloatButton setBadge(String badge) {
        setState("badge", badge);
        return this;
    }

}