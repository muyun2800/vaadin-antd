package com.muyun.vaadin.antd.button;

import com.muyun.vaadin.antd.button.enums.*;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.Clickable;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.dom.Style;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * 组件文档：<a href="https://ant.design/components/button-cn#presetcolors">...</a>
 */

// todo 待完善 ，是否需要引入？
@JsModule("./antd/button/button.tsx")
@Tag("antd-button")
public class Button extends BaseAntdComponent<Button> implements Clickable<Button> {


    /**
     * 设置为loading前的图标
     */
    Icon oldIcon;

    Icon icon;

    /**
     *
     */
    public Button() {
        this.setIcon(null);
        // antd-button标签上的样式
        getElement().getStyle().setDisplay(Style.Display.INLINE_BLOCK);

    }

    /**
     * @param text
     */
    public Button(String text) {
        this();
        this.setText(text);
    }

    /**
     * @param text
     * @param buttonType
     */
    public Button(String text, ButtonType buttonType) {
        this();
        this.setText(text);
        this.setType(buttonType);
    }


    /**
     * @param text
     * @param icon
     */
    public Button(String text, Icon icon) {
        this.setIcon(icon);
        this.setText(text);
        // antd-button标签上的样式
        getElement().getStyle().setDisplay(Style.Display.INLINE_BLOCK);
    }


    /**
     * @param icon
     */
    public Button(Icon icon) {
        this.setIcon(icon);
        // antd-button标签上的样式
        getElement().getStyle().setDisplay(Style.Display.INLINE_BLOCK);
    }


    public ButtonType getType() {
        return getState(STATE_TYPE, ButtonType.class);
    }


    public Button setType(ButtonType type) {
        setState(STATE_TYPE, type.getValue());
        return this;
    }

    public ButtonColor getColor() {
        return getState("color", ButtonColor.class);
    }


    /**
     * @param color
     */
    public Button setColor(ButtonColor color) {
        setState("color", color);
        return this;
    }

    public String getVariant() {
        return getState(STATE_VARIANT, String.class);
    }


    /**
     * @param variant
     */
    public Button setVariant(ButtonVariant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }

    public String getText() {
        return getState(STATE_TEXT, String.class);
    }

    public Button setText(String text) {
        setState(STATE_TEXT, text);
        return this;
    }

    public boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    public Button setDisabled(boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }

    public boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }


    /**
     * 在服务端实现loading功能。
     * 在更antd源码的情况下, 客户端loading状态在切换为loading时，会重置 iconWrapper，导致iconWrapper无法再进行操作。
     *
     * @param loading
     */
    public Button setLoading(boolean loading) {
        if (loading) {
            oldIcon = this.icon;
            Icon loadingIcon = Icon.of(IconName.LOADING_OUTLINED);
            this.setIcon(loadingIcon);
        }
        // 还原icon
        else {
            if (oldIcon != null) {
                this.setIcon(oldIcon);
            } else {
                this.setIcon(null);
            }
        }
        return this;
    }

    public boolean getDanger() {
        return getState("danger", Boolean.class);
    }

    public Button setDanger(boolean danger) {
        setState("danger", danger);
        return this;
    }

    public boolean getGhost() {
        return getState("ghost", Boolean.class);
    }

    public Button setGhost(boolean ghost) {
        setState("ghost", ghost);
        return this;
    }

    public boolean getAutoInsertSpace() {
        return getState("autoInsertSpace", Boolean.class);
    }

    public Button setAutoInsertSpace(boolean autoInsertSpace) {
        setState("autoInsertSpace", autoInsertSpace);
        return this;
    }

    public boolean getBlock() {
        return getState(STATE_BLOCK, Boolean.class);
    }

    public Button setBlock(boolean block) {
        setState(STATE_BLOCK, block);
        if (block) {
            // display要配置为inline,否则 block无效
            getElement().getStyle().setDisplay(Style.Display.INLINE);
        } else {
            getElement().getStyle().setDisplay(Style.Display.INLINE_BLOCK);
        }
        return this;
    }

    public String getHref() {
        return getState("href", String.class);
    }

    public Button setHref(String href) {
        setState("href", href);
        return this;
    }

    public String getTarget() {
        return getState(STATE_TARGET, String.class);
    }

    public Button setTarget(String target) {
        setState(STATE_TARGET, target);
        return this;
    }

    public ButtonHtmlType getHtmlType() {
        return getState("htmlType", ButtonHtmlType.class);
    }

    public Button setHtmlType(ButtonHtmlType htmlType) {
        setState("htmlType", htmlType);
        return this;
    }


    public Button setIcon(Icon icon) {
        Element iconWrapper = getContentElement("iconWrapper");
        if (icon == null) {
            setHasIcon(false);
            iconWrapper.removeAllChildren();
            this.icon = null;
        } else {
            setHasIcon(true);
            iconWrapper.removeAllChildren();
            iconWrapper.appendChild(icon.getElement());
            this.icon = icon;
        }
        return this;
    }

    public ButtonIconPosition getIconPosition() {
        return getState("iconPosition", ButtonIconPosition.class);
    }

    /**
     * 设置图标位置。是在头部还是尾部
     *
     * @param iconPosition
     */
    public Button setIconPosition(ButtonIconPosition iconPosition) {
        setState("iconPosition", iconPosition);
        return this;
    }

    public ButtonShape getShape() {
        return getState(STATE_SHAPE, ButtonShape.class);
    }

    /**
     * 设置按钮形状
     *
     * @param shape
     */
    public Button setShape(ButtonShape shape) {
        setState(STATE_SHAPE, shape);
        return this;
    }


    public Button setHasIcon(boolean hasIcon) {
        setState("hasIcon", hasIcon);
        return this;
    }


    /**
     * 设置按钮大小
     *
     * @param size
     */
    public Button setSize(ButtonSize size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     *
     */
    public ButtonSize getSize() {
        return getState(STATE_SIZE, ButtonSize.class);
    }


    public Boolean getHidden() {
        return getState(STATE_HIDDEN, Boolean.class);
    }


    /**
     * @param hidden
     */
    public Button setHidden(Boolean hidden) {
        setState(STATE_HIDDEN, hidden);
        return this;
    }


}