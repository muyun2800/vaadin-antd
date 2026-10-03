package com.muyun.vaadin.antd.drawer;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.drawer.enums.DrawerPlacement;
import com.muyun.vaadin.antd.drawer.enums.DrawerSize;
import com.muyun.vaadin.antd.drawer.event.DrawerCloseEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Drawer
 *
 * @author muyun
 **/

@JsModule("./antd/drawer/drawer.tsx")
@Tag("antd-drawer")
public class Drawer extends BaseAntdComponent<Drawer> implements HasChildren<Drawer> {

    public Drawer() {
        // 注册状态监听器
        addStateChangeListener(STATE_OPEN, Object.class, p -> {
        });
    }

    /**
     * 抽屉展开后是否将焦点切换至其 DOM 节点
     **/
    public Boolean getAutoFocus() {
        return getState(STATE_AUTO_FOCUS, Boolean.class);
    }

    /**
     * 抽屉展开后是否将焦点切换至其 DOM 节点
     *
     * @param autoFocus 默认值：true
     **/
    public Drawer setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }

    /**
     * 切换抽屉时动画结束后的回调
     **/
    public String getAfterOpenChange() {
        return getState("afterOpenChange", String.class);
    }

    /**
     * 切换抽屉时动画结束后的回调
     *
     * @param afterOpenChange 默认值：-
     **/
    public Drawer setAfterOpenChange(String afterOpenChange) {
        setState("afterOpenChange", afterOpenChange);
        return this;
    }


    /**
     * 高度，在 placement 为 top 或 bottom 时使用
     **/
    public Double getHeight() {
        return getState(STATE_HEIGHT, Double.class);
    }

    /**
     * 高度，在 placement 为 top 或 bottom 时使用
     *
     * @param height 默认值：378
     **/
    public Drawer setHeight(Number height) {
        setState(STATE_HEIGHT, height);
        return this;
    }

    /**
     * 是否支持键盘 esc 关闭
     **/
    public Boolean getKeyboard() {
        return getState("keyboard", Boolean.class);
    }

    /**
     * 是否支持键盘 esc 关闭
     *
     * @param keyboard 默认值：true
     **/
    public Drawer setKeyboard(Boolean keyboard) {
        setState("keyboard", keyboard);
        return this;
    }

    /**
     * 是否展示遮罩
     **/
    public Boolean getMask() {
        return getState("mask", Boolean.class);
    }

    /**
     * 是否展示遮罩
     *
     * @param mask 默认值：true
     **/
    public Drawer setMask(Boolean mask) {
        setState("mask", mask);
        return this;
    }

    /**
     * 点击蒙层是否允许关闭
     **/
    public Boolean getMaskClosable() {
        return getState("maskClosable", Boolean.class);
    }

    /**
     * 点击蒙层是否允许关闭
     *
     * @param maskClosable 默认值：true
     **/
    public Drawer setMaskClosable(Boolean maskClosable) {
        setState("maskClosable", maskClosable);
        return this;
    }

    /**
     * 抽屉的方向
     **/
    public DrawerPlacement getPlacement() {
        return getState(STATE_PLACEMENT, DrawerPlacement.class);
    }

    /**
     * 抽屉的方向
     *
     * @param placement 默认值：right
     **/
    public Drawer setPlacement(DrawerPlacement placement) {
        setState(STATE_PLACEMENT, placement);
        return this;
    }

    /**
     * 用于设置多层 Drawer 的推动行为
     **/
    public Boolean getPush() {
        return getState("push", Boolean.class);
    }

    /**
     * 用于设置多层 Drawer 的推动行为
     *
     * @param push 默认值：{ distance: 180 }
     **/
    public Drawer setPush(Boolean push) {
        setState("push", push);
        return this;
    }

    /**
     * 可用于设置 Drawer 最外层容器的样式，和 style 的区别是作用节点包括 mask
     **/
    public ReactStyle getRootStyle() {
        return getState("rootStyle", ReactStyle.class);
    }

    /**
     * 可用于设置 Drawer 最外层容器的样式，和 style 的区别是作用节点包括 mask
     *
     * @param rootStyle 默认值：-
     **/
    public Drawer setRootStyle(ReactStyle rootStyle) {
        setState("rootStyle", rootStyle);
        return this;
    }

    /**
     * 预设抽屉宽度（或高度），default 378px 和 large 736px
     **/
    public DrawerSize getSize() {
        return getState(STATE_SIZE, DrawerSize.class);
    }

    /**
     * 预设抽屉宽度（或高度），default 378px 和 large 736px
     *
     * @param size 默认值：'default'
     **/
    public Drawer setSize(DrawerSize size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 显示骨架屏
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 显示骨架屏
     *
     * @param loading 默认值：false
     **/
    public Drawer setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }

    /**
     * Drawer 是否可见
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * Drawer 是否可见
     *
     * @param open 默认值：-
     **/
    public Drawer setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return this;
    }

    /**
     * 宽度
     **/
    public Double getWidth() {
        return getState(STATE_WIDTH, Double.class);
    }

    /**
     * 宽度
     *
     * @param width 默认值：378
     **/
    public Drawer setWidth(Number width) {
        setState(STATE_WIDTH, width);
        return this;
    }

    /**
     * 设置 Drawer 的 z-index
     **/
    public Double getZIndex() {
        return getState("zIndex", Double.class);
    }

    /**
     * 设置 Drawer 的 z-index
     *
     * @param zIndex 默认值：1000
     **/
    public Drawer setZIndex(Number zIndex) {
        setState("zIndex", zIndex);
        return this;
    }

    /**
     * 自定义渲染抽屉
     **/
    public String getDrawerRender() {
        return getState("drawerRender", String.class);
    }

    /**
     * 自定义渲染抽屉
     *
     * @param drawerRender 默认值：-
     **/
    public Drawer setDrawerRender(String drawerRender) {
        setState("drawerRender", drawerRender);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Drawer setHasCloseIcon(boolean hasCloseIcon) {
        setState("hasCloseIcon", hasCloseIcon);
        return this;
    }

    /**
     *
     **/
    public String getCloseIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Drawer setCloseIcon(Component closeIcon) {
        Element closeIconWrapper = getContentElement("closeIconWrapper");
        if (closeIcon == null) {
            setHasCloseIcon(false);
            closeIconWrapper.removeAllChildren();
        } else {
            setHasCloseIcon(true);
            closeIconWrapper.removeAllChildren();
            closeIconWrapper.appendChild(closeIcon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Drawer setHasExtra(boolean hasExtra) {
        setState("hasExtra", hasExtra);
        return this;
    }

    /**
     *
     **/
    public String getExtra() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Drawer setExtra(String extraText) {
        setHasExtra(true);
        Element extraWrapper = getContentElement("extraWrapper");
        extraWrapper.setText(extraText);
        return this;
    }

    /**
     *
     **/
    public Drawer setExtra(Component extra) {
        Element extraWrapper = getContentElement("extraWrapper");
        if (extra == null) {
            setHasExtra(false);
            extraWrapper.removeAllChildren();
        } else {
            setHasExtra(true);
            extraWrapper.removeAllChildren();
            extraWrapper.appendChild(extra.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Drawer setHasFooter(boolean hasFooter) {
        setState("hasFooter", hasFooter);
        return this;
    }

    /**
     *
     **/
    public String getFooter() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Drawer setFooter(String footerText) {
        setHasFooter(true);
        Element footerWrapper = getContentElement("footerWrapper");
        footerWrapper.setText(footerText);
        return this;
    }

    /**
     *
     **/
    public Drawer setFooter(Component footer) {
        Element footerWrapper = getContentElement("footerWrapper");
        if (footer == null) {
            setHasFooter(false);
            footerWrapper.removeAllChildren();
        } else {
            setHasFooter(true);
            footerWrapper.removeAllChildren();
            footerWrapper.appendChild(footer.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Drawer setHasTitle(boolean hasTitle) {
        setState("hasTitle", hasTitle);
        return this;
    }

    /**
     *
     **/
    public String getTitle() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Drawer setTitle(String titleText) {
        setHasTitle(true);
        Element titleWrapper = getContentElement("titleWrapper");
        titleWrapper.setText(titleText);
        return this;
    }

    /**
     *
     **/
    public Drawer setTitle(Component title) {
        Element titleWrapper = getContentElement("titleWrapper");
        if (title == null) {
            setHasTitle(false);
            titleWrapper.removeAllChildren();
        } else {
            setHasTitle(true);
            titleWrapper.removeAllChildren();
            titleWrapper.appendChild(title.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Drawer addCloseListener(ComponentEventListener<DrawerCloseEvent> listener) {
        super.addListener(DrawerCloseEvent.class, listener);
        return this;
    }

}