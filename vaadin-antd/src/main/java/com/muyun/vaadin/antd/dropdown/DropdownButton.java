package com.muyun.vaadin.antd.dropdown;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.TriggerAction;
import com.muyun.vaadin.antd.dropdown.event.DropdownButtonClickEvent;
import com.muyun.vaadin.antd.dropdown.event.DropdownOpenChangeEvent;
import com.muyun.vaadin.antd.dropdown.props.MenuProps;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.List;

import static com.muyun.vaadin.antd.common.Constants.*;
import static com.muyun.vaadin.antd.icon.enums.IconName.ELLIPSIS_OUTLINED;

/**
 * Dropdown
 *
 * @author muyun
 **/
@JsModule("./antd/dropdown/dropdown-button.tsx")
@Tag("antd-dropdown-button")
public class DropdownButton extends BaseAntdComponent<DropdownButton> {


    public DropdownButton() {
        this.setIcon(ELLIPSIS_OUTLINED);
        // antd-button标签上的样式
        getElement().getStyle().set("display", "inline-block");
        // setTrigger(TriggerAction.HOVER, TriggerAction.CLICK);
    }

    public DropdownButton(String text) {
        this();
        setText(text);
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
    public DropdownButton setArrow(Boolean arrow) {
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
    public DropdownButton setAutoAdjustOverflow(Boolean autoAdjustOverflow) {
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
    public DropdownButton setAutoFocus(Boolean autoFocus) {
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
    public DropdownButton setDisabled(Boolean disabled) {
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
    public DropdownButton setDestroyOnHidden(Boolean destroyOnHidden) {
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
    public DropdownButton setPopupRender(String popupRender) {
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
    public DropdownButton setGetPopupContainer(String getPopupContainer) {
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
    public DropdownButton setMenu(MenuProps menuProps) {
        setState("menu", menuProps);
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
    public DropdownButton setOverlayClassName(String overlayClassName) {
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
    public DropdownButton setOverlayStyle(ReactStyle overlayStyle) {
        setState("overlayStyle", overlayStyle);
        return this;
    }


    /**
     * 菜单弹出位置：bottom bottomLeft bottomRight top topLeft topRight
     **/
    public String getPlacement() {
        return getState(STATE_PLACEMENT, String.class);
    }

    /**
     * 菜单弹出位置：bottom bottomLeft bottomRight top topLeft topRight
     *
     * @param placement 默认值：bottomLeft
     **/
    public DropdownButton setPlacement(String placement) {
        setState(STATE_PLACEMENT, placement);
        return this;
    }


    /**
     * 获取触发行为
     *
     * @return
     */
    public List<TriggerAction> getTrigger() {
        return getState(STATE_TRIGGER, new TypeReference<List<TriggerAction>>() {
        });
    }

    /**
     * 触发下拉的行为，移动端不支持 hover
     *
     * @param triggerActions 默认值：[hover]
     **/
    public DropdownButton setTrigger(TriggerAction... triggerActions) {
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
    public DropdownButton setOpen(Boolean open) {
        setState(STATE_OPEN, open);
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
    public DropdownButton addOpenChangeListener(ComponentEventListener<DropdownOpenChangeEvent> listener) {
        super.addListener(DropdownOpenChangeEvent.class, listener);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** DropdownButton特有的 **********************************************************
    // *****************************************************************************************************************

    /**
     * 自定义左右两个按钮
     *
     * @return
     */
    public DropdownButton setButtonsRender(String buttonsRender) {
        setState("buttonsRender", buttonsRender);
        return this;
    }


    /**
     * 设置按钮载入状态，和 Button 一致
     **/
    public DropdownButton setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }

    /**
     * 设置危险按钮	boolean	-	4.23.0
     *
     * @param danger
     * @return
     */
    public DropdownButton setDanger(Boolean danger) {
        setState("danger", danger);
        return this;
    }


    public DropdownButton setIcon(IconName iconName) {
        setState("iconName", iconName.getValue());
        return this;
    }


    /**
     * 按钮大小，和 Button 一致	large | middle | small	middle
     *
     * @param size
     * @return
     */
    public DropdownButton setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 按钮类型，和 Button 一致	primary | dashed | link | text | default	default
     *
     * @return
     */
    public DropdownButton setType(ButtonType type) {
        setState(STATE_TYPE, type);
        return this;
    }

    public DropdownButton setText(String text) {
        setState(STATE_TEXT, text);
        return this;
    }

    /**
     * 点击左侧按钮的回调
     *
     * @param listener
     */
    public DropdownButton addClickListener(ComponentEventListener<DropdownButtonClickEvent> listener) {
        super.addListener(DropdownButtonClickEvent.class, listener);
        return this;
    }

}