package com.muyun.vaadin.antd.collapse;

import com.muyun.vaadin.antd.collapse.enums.CollapsibleType;
import com.muyun.vaadin.antd.collapse.enums.ExpandIconPosition;
import com.muyun.vaadin.antd.collapse.event.CollapseChangeEvent;
import com.muyun.vaadin.antd.collapse.props.CollapseItem;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.STATE_ITEMS;
import static com.muyun.vaadin.antd.common.Constants.STATE_SIZE;

/**
 * Collapse
 *
 * @author muyun
 **/
@JsModule("./antd/collapse/collapse.tsx")
@Tag("antd-collapse")
public class Collapse extends BaseAntdComponent<Collapse> {

    private static final String STATE_DEFAULT_ACTIVE_KEY = "defaultActiveKey";

    public Collapse() {
        // nop
    }


    /**
     * 手风琴模式
     **/
    public Boolean getAccordion() {
        return getState("accordion", Boolean.class);
    }

    /**
     * 手风琴模式
     *
     * @param accordion 默认值：false
     **/
    public Collapse setAccordion(Boolean accordion) {
        setState("accordion", accordion);
        return this;
    }


    /**
     * 当前激活 tab 面板的 key
     **/
    public String getActiveKey() {
        return getState("activeKey", String.class);
    }

    /**
     * 当前激活 tab 面板的 key
     *
     * @param activeKey 默认值：手风琴模式下默认第一个元素
     **/
    public Collapse setActiveKey(String activeKey) {
        setState("activeKey", activeKey);
        return this;
    }


    /**
     * 带边框风格的折叠面板
     **/
    public Boolean getBordered() {
        return getState("bordered", Boolean.class);
    }

    /**
     * 带边框风格的折叠面板
     *
     * @param bordered 默认值：true
     **/
    public Collapse setBordered(Boolean bordered) {
        setState("bordered", bordered);
        return this;
    }


    /**
     * 所有子面板是否可折叠或指定可折叠触发区域
     **/
    public CollapsibleType getCollapsible() {
        return getState("collapsible", CollapsibleType.class);
    }

    /**
     * 所有子面板是否可折叠或指定可折叠触发区域
     *
     * @param collapsible 默认值：-
     **/
    public Collapse setCollapsible(CollapsibleType collapsible) {
        setState("collapsible", collapsible);
        return this;
    }


    /**
     * 初始化选中面板的 key
     **/
    public String getDefaultActiveKey() {
        return getState(STATE_DEFAULT_ACTIVE_KEY, String.class);
    }

    /**
     * 初始化选中面板的 key
     *
     * @param defaultActiveKey 默认值：-
     **/
    public Collapse setDefaultActiveKey(String defaultActiveKey) {
        setState(STATE_DEFAULT_ACTIVE_KEY, defaultActiveKey);
        return this;
    }

    /**
     * 初始化选中面板的 key
     *
     * @param defaultActiveKey 默认值：-
     **/
    public Collapse setDefaultActiveKey(Collection<String> defaultActiveKey) {
        setState(STATE_DEFAULT_ACTIVE_KEY, defaultActiveKey);
        return this;
    }


    /**
     * 销毁折叠隐藏的面板
     **/
    public Boolean getDestroyOnHidden() {
        return getState("destroyOnHidden", Boolean.class);
    }

    /**
     * 销毁折叠隐藏的面板
     *
     * @param destroyOnHidden 默认值：false
     **/
    public Collapse setDestroyOnHidden(Boolean destroyOnHidden) {
        setState("destroyOnHidden", destroyOnHidden);
        return this;
    }


    /**
     * 自定义切换图标
     **/
    public String getExpandIcon() {
        return getState("expandIcon", String.class);
    }

    /**
     * 自定义切换图标
     *
     * @param expandIcon 默认值：-
     **/
    public Collapse setExpandIcon(String expandIcon) {
        setState("expandIcon", expandIcon);
        return this;
    }


    /**
     * 设置图标位置
     **/
    public ExpandIconPosition getExpandIconPosition() {
        return getState("expandIconPosition", ExpandIconPosition.class);
    }

    /**
     * 设置图标位置
     *
     * @param expandIconPosition 默认值：-
     **/
    public Collapse setExpandIconPosition(ExpandIconPosition expandIconPosition) {
        setState("expandIconPosition", expandIconPosition);
        return this;
    }


    /**
     * 使折叠面板透明且无边框
     **/
    public Boolean getGhost() {
        return getState("ghost", Boolean.class);
    }

    /**
     * 使折叠面板透明且无边框
     *
     * @param ghost 默认值：false
     **/
    public Collapse setGhost(Boolean ghost) {
        setState("ghost", ghost);
        return this;
    }


    /**
     * 设置折叠面板大小
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 设置折叠面板大小
     *
     * @param size 默认值：middle
     **/
    public Collapse setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 折叠项目内容
     **/
    public String getItems() {
        return getState(STATE_ITEMS, String.class);
    }

    /**
     * 折叠项目内容
     *
     * @param items 默认值：-
     **/
    public Collapse setItems(Collection<CollapseItem> items) {
        setState(STATE_ITEMS, items);
        return this;
    }

    /**
     * 折叠项目内容
     *
     * @param items 默认值：-
     **/
    public Collapse setItems(CollapseItem... items) {
        return setItems(Arrays.asList(items));
    }

    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Collapse addChangeListener(ComponentEventListener<CollapseChangeEvent> listener) {
        super.addListener(CollapseChangeEvent.class, listener);
        return this;
    }


}