package com.muyun.vaadin.antd.menu;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.ThemeType;
import com.muyun.vaadin.antd.menu.enums.MenuMode;
import com.muyun.vaadin.antd.menu.enums.TriggerSubMenuAction;
import com.muyun.vaadin.antd.menu.event.MenuClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Arrays;
import java.util.List;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Menu
 *
 * @author muyun
 **/
@JsModule("./antd/menu/menu.tsx")
@Tag("antd-menu")
public class Menu extends BaseAntdComponent<Menu> {

    public Menu() {
        // nop
    }


    /**
     * 初始展开的 SubMenu 菜单项 key 数组
     **/
    public String getDefaultOpenKeys() {
        return getState("defaultOpenKeys", String.class);
    }

    /**
     * 初始展开的 SubMenu 菜单项 key 数组
     *
     * @param defaultOpenKeys 默认值：-
     **/
    public Menu setDefaultOpenKeys(List<String> defaultOpenKeys) {
        setState("defaultOpenKeys", defaultOpenKeys);
        return this;
    }

    /**
     * 初始展开的 SubMenu 菜单项 key 数组
     *
     * @param defaultOpenKeys 默认值：-
     **/
    public Menu setDefaultOpenKeys(String... defaultOpenKeys) {
        return setDefaultOpenKeys(Arrays.asList(defaultOpenKeys));
    }


    /**
     * 初始选中的菜单项 key 数组
     **/
    public String getDefaultSelectedKeys() {
        return getState("defaultSelectedKeys", String.class);
    }

    /**
     * 初始选中的菜单项 key 数组
     *
     * @param defaultSelectedKeys 默认值：-
     **/
    public Menu setDefaultSelectedKeys(List<String> defaultSelectedKeys) {
        setState("defaultSelectedKeys", defaultSelectedKeys);
        return this;
    }

    public Menu setDefaultSelectedKeys(String... defaultSelectedKeys) {
        return setDefaultSelectedKeys(Arrays.asList(defaultSelectedKeys));
    }


    /**
     * 在子菜单展示之前就渲染进 DOM
     **/
    public Boolean getForceSubMenuRender() {
        return getState("forceSubMenuRender", Boolean.class);
    }

    /**
     * 在子菜单展示之前就渲染进 DOM
     *
     * @param forceSubMenuRender 默认值：false
     **/
    public Menu setForceSubMenuRender(Boolean forceSubMenuRender) {
        setState("forceSubMenuRender", forceSubMenuRender);
        return this;
    }


    /**
     * inline 时菜单是否收起状态
     **/
    public Boolean getInlineCollapsed() {
        return getState("inlineCollapsed", Boolean.class);
    }

    /**
     * inline 时菜单是否收起状态
     *
     * @param inlineCollapsed 默认值：-
     **/
    public Menu setInlineCollapsed(Boolean inlineCollapsed) {
        setState("inlineCollapsed", inlineCollapsed);
        return this;
    }


    /**
     * inline 模式的菜单缩进宽度
     **/
    public Double getInlineIndent() {
        return getState("inlineIndent", Double.class);
    }

    /**
     * inline 模式的菜单缩进宽度
     *
     * @param inlineIndent 默认值：24
     **/
    public Menu setInlineIndent(Number inlineIndent) {
        setState("inlineIndent", inlineIndent);
        return this;
    }


    /**
     * 菜单内容
     **/
    public String getItems() {
        return getState(STATE_ITEMS, String.class);
    }

    /**
     * 菜单内容
     *
     * @param items 默认值：-
     **/
    public Menu setItems(Object items) {
        setState(STATE_ITEMS, items);
        return this;
    }


    /**
     * 菜单类型，现在支持垂直、水平、和内嵌模式三种
     **/
    public MenuMode getMode() {
        return getState(STATE_MODE, MenuMode.class);
    }

    /**
     * 菜单类型，现在支持垂直、水平、和内嵌模式三种
     *
     * @param mode 默认值：vertical
     **/
    public Menu setMode(MenuMode mode) {
        setState(STATE_MODE, mode);
        return this;
    }


    /**
     * 是否允许多选
     **/
    public Boolean getMultiple() {
        return getState(STATE_MULTIPLE, Boolean.class);
    }

    /**
     * 是否允许多选
     *
     * @param multiple 默认值：false
     **/
    public Menu setMultiple(Boolean multiple) {
        setState(STATE_MULTIPLE, multiple);
        return this;
    }


    /**
     * 当前展开的 SubMenu 菜单项 key 数组
     **/
    public String getOpenKeys() {
        return getState("openKeys", String.class);
    }

    /**
     * 当前展开的 SubMenu 菜单项 key 数组
     *
     * @param openKeys 默认值：-
     **/
    public Menu setOpenKeys(String openKeys) {
        setState("openKeys", openKeys);
        return this;
    }


    /**
     * 是否允许选中
     **/
    public Boolean getSelectable() {
        return getState("selectable", Boolean.class);
    }

    /**
     * 是否允许选中
     *
     * @param selectable 默认值：true
     **/
    public Menu setSelectable(Boolean selectable) {
        setState("selectable", selectable);
        return this;
    }


    /**
     * 当前选中的菜单项 key 数组
     **/
    public String getSelectedKeys() {
        return getState("selectedKeys", String.class);
    }

    /**
     * 当前选中的菜单项 key 数组
     *
     * @param selectedKeys 默认值：-
     **/
    public Menu setSelectedKeys(String selectedKeys) {
        setState("selectedKeys", selectedKeys);
        return this;
    }


    /**
     * 用户鼠标离开子菜单后关闭延时，单位：秒
     **/
    public Double getSubMenuCloseDelay() {
        return getState("subMenuCloseDelay", Double.class);
    }

    /**
     * 用户鼠标离开子菜单后关闭延时，单位：秒
     *
     * @param subMenuCloseDelay 默认值：0.1
     **/
    public Menu setSubMenuCloseDelay(Number subMenuCloseDelay) {
        setState("subMenuCloseDelay", subMenuCloseDelay);
        return this;
    }


    /**
     * 用户鼠标进入子菜单后开启延时，单位：秒
     **/
    public Double getSubMenuOpenDelay() {
        return getState("subMenuOpenDelay", Double.class);
    }

    /**
     * 用户鼠标进入子菜单后开启延时，单位：秒
     *
     * @param subMenuOpenDelay 默认值：0
     **/
    public Menu setSubMenuOpenDelay(Number subMenuOpenDelay) {
        setState("subMenuOpenDelay", subMenuOpenDelay);
        return this;
    }


    /**
     * 主题颜色
     **/
    public ThemeType getTheme() {
        return getState("theme", ThemeType.class);
    }

    /**
     * 主题颜色
     *
     * @param theme 默认值：light
     **/
    public Menu setTheme(ThemeType theme) {
        setState("theme", theme);
        return this;
    }


    /**
     * SubMenu 展开/关闭的触发行为
     **/
    public TriggerSubMenuAction getTriggerSubMenuAction() {
        return getState("triggerSubMenuAction", TriggerSubMenuAction.class);
    }

    /**
     * SubMenu 展开/关闭的触发行为
     *
     * @param triggerSubMenuAction 默认值：hover
     **/
    public Menu setTriggerSubMenuAction(TriggerSubMenuAction triggerSubMenuAction) {
        setState("triggerSubMenuAction", triggerSubMenuAction);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Menu setHasExpandIcon(boolean hasExpandIcon) {
        setState("hasExpandIcon", hasExpandIcon);
        return this;
    }

    /**
     *
     **/
    public String getExpandIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Menu setExpandIcon(Component expandIcon) {
        Element expandIconWrapper = getContentElement("expandIconWrapper");
        if (expandIcon == null) {
            setHasExpandIcon(false);
            expandIconWrapper.removeAllChildren();
        } else {
            setHasExpandIcon(true);
            expandIconWrapper.removeAllChildren();
            expandIconWrapper.appendChild(expandIcon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Menu setHasOverflowedIndicator(boolean hasOverflowedIndicator) {
        setState("hasOverflowedIndicator", hasOverflowedIndicator);
        return this;
    }

    /**
     *
     **/
    public String getOverflowedIndicator() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Menu setOverflowedIndicator(String overflowedIndicatorText) {
        setHasOverflowedIndicator(true);
        Element overflowedIndicatorWrapper = getContentElement("overflowedIndicatorWrapper");
        overflowedIndicatorWrapper.setText(overflowedIndicatorText);
        return this;
    }

    /**
     *
     **/
    public Menu setOverflowedIndicator(Component overflowedIndicator) {
        Element overflowedIndicatorWrapper = getContentElement("overflowedIndicatorWrapper");
        if (overflowedIndicator == null) {
            setHasOverflowedIndicator(false);
            overflowedIndicatorWrapper.removeAllChildren();
        } else {
            setHasOverflowedIndicator(true);
            overflowedIndicatorWrapper.removeAllChildren();
            overflowedIndicatorWrapper.appendChild(overflowedIndicator.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Menu addClickListener(ComponentEventListener<MenuClickEvent> listener) {
        super.addListener(MenuClickEvent.class, listener);
        return this;
    }


}