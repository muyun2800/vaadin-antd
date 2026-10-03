package com.muyun.vaadin.antd.layout;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Breakpoint;
import com.muyun.vaadin.antd.common.enums.ThemeType;
import com.muyun.vaadin.antd.layout.event.SiderBreakpointEvent;
import com.muyun.vaadin.antd.layout.event.SiderCollapseEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.STATE_TRIGGER;
import static com.muyun.vaadin.antd.common.Constants.STATE_WIDTH;

/**
 * Sider
 *
 * @author muyun
 **/
@JsModule("./antd/layout/layout-sider.tsx")
@Tag("antd-layout-sider")
public class LayoutSider extends BaseAntdComponent<LayoutSider> implements HasChildren<LayoutSider> {


    public LayoutSider() {
        setReactStyle(ReactStyle.of("background-color", "transparent"));
    }


    public Breakpoint getBreakpoint() {
        return getState("breakpoint", Breakpoint.class);
    }

    /**
     * 触发响应式布局的断点
     *
     * @param breakpoint 默认值：-
     **/
    public LayoutSider setBreakpoint(Breakpoint breakpoint) {
        setState("breakpoint", breakpoint);
        return this;
    }

    public Boolean getCollapsed() {
        return getState("collapsed", Boolean.class);
    }

    /**
     * 当前收起状态
     *
     * @param collapsed 默认值：-
     **/
    public LayoutSider setCollapsed(Boolean collapsed) {
        setState("collapsed", collapsed);
        return this;
    }

    public Double getCollapsedWidth() {
        return getState("collapsedWidth", Double.class);
    }

    /**
     * 收缩宽度，设置为 0 会出现特殊 trigger
     *
     * @param collapsedWidth 默认值：80
     **/
    public LayoutSider setCollapsedWidth(Number collapsedWidth) {
        setState("collapsedWidth", collapsedWidth);
        return this;
    }

    public Boolean getCollapsible() {
        return getState("collapsible", Boolean.class);
    }

    /**
     * 是否可收起
     *
     * @param collapsible 默认值：false
     **/
    public LayoutSider setCollapsible(Boolean collapsible) {
        setState("collapsible", collapsible);
        return this;
    }

    public Boolean getDefaultCollapsed() {
        return getState("defaultCollapsed", Boolean.class);
    }

    /**
     * 是否默认收起
     *
     * @param defaultCollapsed 默认值：false
     **/
    public LayoutSider setDefaultCollapsed(Boolean defaultCollapsed) {
        setState("defaultCollapsed", defaultCollapsed);
        return this;
    }

    public Boolean getReverseArrow() {
        return getState("reverseArrow", Boolean.class);
    }

    /**
     * 翻转折叠提示箭头的方向，当 Sider 在右边时可以使用
     *
     * @param reverseArrow 默认值：false
     **/
    public LayoutSider setReverseArrow(Boolean reverseArrow) {
        setState("reverseArrow", reverseArrow);
        return this;
    }

    public ThemeType getTheme() {
        return getState("theme", ThemeType.class);
    }

    /**
     * 主题颜色
     *
     * @param theme 默认值：dark
     **/
    public LayoutSider setTheme(ThemeType theme) {
        setState("theme", theme);
        return this;
    }

    public String getTrigger() {
        return getState(STATE_TRIGGER, String.class);
    }

    /**
     * 自定义 trigger，设置为 null 时隐藏 trigger
     *
     * @param trigger 默认值：-
     **/
    public LayoutSider setTrigger(String trigger) {
        setState(STATE_TRIGGER, trigger);
        return this;
    }

    public String getWidth() {
        return getState(STATE_WIDTH, String.class);
    }

    /**
     * 宽度
     *
     * @param width 默认值：200
     **/
    public LayoutSider setWidth(String width) {
        setState(STATE_WIDTH, width);
        return this;
    }

    public String getZeroWidthTriggerStyle() {
        return getState("zeroWidthTriggerStyle", String.class);
    }

    /**
     * 指定当 collapsedWidth 为 0 时出现的特殊 trigger 的样式
     *
     * @param zeroWidthTriggerStyle 默认值：-
     **/
    public LayoutSider setZeroWidthTriggerStyle(String zeroWidthTriggerStyle) {
        setState("zeroWidthTriggerStyle", zeroWidthTriggerStyle);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public LayoutSider addBreakpointListener(ComponentEventListener<SiderBreakpointEvent> listener) {
        super.addListener(SiderBreakpointEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public LayoutSider addCollapseListener(ComponentEventListener<SiderCollapseEvent> listener) {
        super.addListener(SiderCollapseEvent.class, listener);
        return this;
    }


}