package com.muyun.vaadin.antd.dropdown;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.AlignType;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.TooltipPlacement;
import com.muyun.vaadin.antd.dropdown.enums.DropdownTriggerAction;
import com.muyun.vaadin.antd.dropdown.event.DropdownMenuClickEvent;
import com.muyun.vaadin.antd.dropdown.event.DropdownOpenChangeEvent;
import com.muyun.vaadin.antd.dropdown.props.MenuProps;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.List;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Dropdown
 *
 * @author muyun
 **/
@JsModule("./antd/dropdown/dropdown.tsx")
@Tag("antd-dropdown")
public class Dropdown extends BaseAntdComponent<Dropdown> implements HasChildren<Dropdown> {

    public Dropdown() {
        //
        //  setTrigger(DropdownTriggerAction.HOVER, DropdownTriggerAction.CLICK);
        addStateChangeListener(STATE_OPEN, Boolean.class, p -> {
        });

    }


    /**
     * 下拉框箭头是否显示
     **/
    public Boolean getArrow() {
        return getState(STATE_ARROW, Boolean.class);
    }

    /**
     * 下拉框箭头是否显示
     *
     * @param arrow 默认值：false
     **/
    public Dropdown setArrow(Boolean arrow) {
        setState(STATE_ARROW, arrow);
        return this;
    }


    /**
     * 下拉框被遮挡时自动调整位置
     **/
    public Boolean getAutoAdjustOverflow() {
        return getState("autoAdjustOverflow", Boolean.class);
    }

    /**
     * 下拉框被遮挡时自动调整位置
     *
     * @param autoAdjustOverflow 默认值：true
     **/
    public Dropdown setAutoAdjustOverflow(Boolean autoAdjustOverflow) {
        setState("autoAdjustOverflow", autoAdjustOverflow);
        return this;
    }


    /**
     * 打开后自动聚焦下拉框
     **/
    public Boolean getAutoFocus() {
        return getState(STATE_AUTO_FOCUS, Boolean.class);
    }

    /**
     * 打开后自动聚焦下拉框
     *
     * @param autoFocus 默认值：false
     **/
    public Dropdown setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * 菜单是否禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 菜单是否禁用
     *
     * @param disabled 默认值：-
     **/
    public Dropdown setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 关闭后是否销毁 Dropdown
     **/
    public Boolean getDestroyOnHidden() {
        return getState("destroyOnHidden", Boolean.class);
    }

    /**
     * 关闭后是否销毁 Dropdown
     *
     * @param destroyOnHidden 默认值：false
     **/
    public Dropdown setDestroyOnHidden(Boolean destroyOnHidden) {
        setState("destroyOnHidden", destroyOnHidden);
        return this;
    }


    /**
     * 自定义弹出框内容
     **/
    public String getPopupRender() {
        return getState("popupRender", String.class);
    }

    /**
     * 自定义弹出框内容
     *
     * @param popupRender 默认值：-
     **/
    public Dropdown setPopupRender(String popupRender) {
        setState("popupRender", popupRender);
        return this;
    }


    /**
     * 菜单渲染父节点。默认渲染到 body 上，如果你遇到菜单滚动定位问题，试试修改为滚动的区域，并相对其定位。示例
     **/
    public String getGetPopupContainer() {
        return getState("getPopupContainer", String.class);
    }

    /**
     * 菜单渲染父节点。默认渲染到 body 上，如果你遇到菜单滚动定位问题，试试修改为滚动的区域，并相对其定位。示例
     *
     * @param getPopupContainer 默认值：() => document.body
     **/
    public Dropdown setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
        return this;
    }


    /**
     * 菜单配置项
     **/
    public String getMenu() {
        return getState("menu", String.class);
    }

    /**
     * 菜单配置项
     *
     * @param menuProps 默认值：-
     **/
    public Dropdown setMenu(MenuProps menuProps) {
        setState("menu", menuProps);
        //
        if (menuProps.getMenuClickListener() != null) {
            super.addListener(DropdownMenuClickEvent.class, event -> {
                ComponentEventListener<DropdownMenuClickEvent> menuClickListener = menuProps.getMenuClickListener();
                menuClickListener.onComponentEvent(event);
            });
        }
        return this;
    }


    /**
     * 下拉根元素的类名称
     **/
    public String getOverlayClassName() {
        return getState("overlayClassName", String.class);
    }

    /**
     * 下拉根元素的类名称
     *
     * @param overlayClassName 默认值：-
     **/
    public Dropdown setOverlayClassName(String overlayClassName) {
        setState("overlayClassName", overlayClassName);
        return this;
    }


    /**
     * 下拉根元素的样式
     **/
    public ReactStyle getOverlayStyle() {
        return getState("overlayStyle", ReactStyle.class);
    }

    /**
     * 下拉根元素的样式
     *
     * @param overlayStyle 默认值：-
     **/
    public Dropdown setOverlayStyle(ReactStyle overlayStyle) {
        setState("overlayStyle", overlayStyle);
        return this;
    }


    /**
     * 菜单弹出位置：bottom bottomLeft bottomRight top topLeft topRight
     **/
    public TooltipPlacement getPlacement() {
        return getState(STATE_PLACEMENT, TooltipPlacement.class);
    }

    /**
     * 菜单弹出位置：bottom bottomLeft bottomRight top topLeft topRight
     *
     * @param placement 默认值：bottomLeft
     **/
    public Dropdown setPlacement(TooltipPlacement placement) {
        setState(STATE_PLACEMENT, placement);
        return this;
    }


    /**
     * 获取触发行为
     *
     * @return
     */
    public List<DropdownTriggerAction> getTrigger() {
        return getState(STATE_TRIGGER, new TypeReference<List<DropdownTriggerAction>>() {
        });
    }

    /**
     * 触发下拉的行为
     *
     * @param triggerActions 默认值：click
     **/
    public Dropdown setTrigger(DropdownTriggerAction... triggerActions) {
        setState(STATE_TRIGGER, triggerActions);
        return this;
    }


    /**
     * 菜单是否显示，小于 4.23.0 使用 visible（为什么?）
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 菜单是否显示，小于 4.23.0 使用 visible（为什么?）
     *
     * @param open 默认值：-
     **/
    public Dropdown setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return this;
    }


    public Dropdown setAlign(AlignType align) {
        setState(STATE_ALIGN, align);
        return this;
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
    public Dropdown addOpenChangeListener(ComponentEventListener<DropdownOpenChangeEvent> listener) {
        super.addListener(DropdownOpenChangeEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Dropdown addMenuClickListener(ComponentEventListener<DropdownMenuClickEvent> listener) {
        super.addListener(DropdownMenuClickEvent.class, listener);
        return this;
    }


}