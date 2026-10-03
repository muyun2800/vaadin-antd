package com.muyun.vaadin.antd.popconfirm;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.AlignType;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.TriggerAction;
import com.muyun.vaadin.antd.popconfirm.event.PopconfirmCancelEvent;
import com.muyun.vaadin.antd.popconfirm.event.PopconfirmConfirmEvent;
import com.muyun.vaadin.antd.popconfirm.event.PopconfirmOpenChangeEvent;
import com.muyun.vaadin.antd.popconfirm.event.PopconfirmPopupClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Popconfirm
 *
 * @author muyun
 **/
@JsModule("./antd/popconfirm/popconfirm.tsx")
@Tag("antd-popconfirm")
public class Popconfirm extends BaseAntdComponent<Popconfirm> {

    public Popconfirm() {
        // 注册状态监听器
        addStateChangeListener(STATE_OPEN, Object.class, p -> {
        });
    }

    /**
     * cancel 按钮 props
     **/
    public String getCancelButtonProps() {
        return getState("cancelButtonProps", String.class);
    }

    /**
     * cancel 按钮 props
     *
     * @param cancelButtonProps 默认值：-
     **/
    public Popconfirm setCancelButtonProps(String cancelButtonProps) {
        setState("cancelButtonProps", cancelButtonProps);
        return this;
    }

    /**
     * 取消按钮文字
     **/
    public String getCancelText() {
        return getState("cancelText", String.class);
    }

    /**
     * 取消按钮文字
     *
     * @param cancelText 默认值：取消
     **/
    public Popconfirm setCancelText(String cancelText) {
        setState("cancelText", cancelText);
        return this;
    }

    /**
     * 阻止点击 Popconfirm 子元素时弹出确认框
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 阻止点击 Popconfirm 子元素时弹出确认框
     *
     * @param disabled 默认值：false
     **/
    public Popconfirm setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }

    /**
     * ok 按钮 props
     **/
    public String getOkButtonProps() {
        return getState("okButtonProps", String.class);
    }

    /**
     * ok 按钮 props
     *
     * @param okButtonProps 默认值：-
     **/
    public Popconfirm setOkButtonProps(String okButtonProps) {
        setState("okButtonProps", okButtonProps);
        return this;
    }

    /**
     * 确认按钮文字
     **/
    public String getOkText() {
        return getState("okText", String.class);
    }

    /**
     * 确认按钮文字
     *
     * @param okText 默认值：确定
     **/
    public Popconfirm setOkText(String okText) {
        setState("okText", okText);
        return this;
    }

    /**
     * 确认按钮类型
     **/
    public String getOkType() {
        return getState("okType", String.class);
    }

    /**
     * 确认按钮类型
     *
     * @param okType 默认值：primary
     **/
    public Popconfirm setOkType(String okType) {
        setState("okType", okType);
        return this;
    }

    /**
     * 是否显示取消按钮
     **/
    public Boolean getShowCancel() {
        return getState("showCancel", Boolean.class);
    }

    /**
     * 是否显示取消按钮
     *
     * @param showCancel 默认值：true
     **/
    public Popconfirm setShowCancel(Boolean showCancel) {
        setState("showCancel", showCancel);
        return this;
    }

    /**
     * 该值将合并到 placement 的配置中，设置参考 dom-align
     **/
    public AlignType getAlign() {
        return getState(STATE_ALIGN, AlignType.class);
    }

    /**
     * 该值将合并到 placement 的配置中，设置参考 dom-align
     *
     * @param align 默认值：-
     **/
    public Popconfirm setAlign(AlignType align) {
        setState(STATE_ALIGN, align);
        return this;
    }

    /**
     * 修改箭头的显示状态以及修改箭头是否指向目标元素中心
     **/
    public Boolean getArrow() {
        return getState(STATE_ARROW, Boolean.class);
    }

    /**
     * 修改箭头的显示状态以及修改箭头是否指向目标元素中心
     *
     * @param arrow 默认值：true
     **/
    public Popconfirm setArrow(Boolean arrow) {
        setState(STATE_ARROW, arrow);
        return this;
    }

    /**
     * 气泡被遮挡时自动调整位置
     **/
    public Boolean getAutoAdjustOverflow() {
        return getState("autoAdjustOverflow", Boolean.class);
    }

    /**
     * 气泡被遮挡时自动调整位置
     *
     * @param autoAdjustOverflow 默认值：true
     **/
    public Popconfirm setAutoAdjustOverflow(Boolean autoAdjustOverflow) {
        setState("autoAdjustOverflow", autoAdjustOverflow);
        return this;
    }

    /**
     * 背景颜色
     **/
    public String getColor() {
        return getState("color", String.class);
    }

    /**
     * 背景颜色
     *
     * @param color 默认值：-
     **/
    public Popconfirm setColor(String color) {
        setState("color", color);
        return this;
    }

    /**
     * 默认是否显隐
     **/
    public Boolean getDefaultOpen() {
        return getState("defaultOpen", Boolean.class);
    }

    /**
     * 默认是否显隐
     *
     * @param defaultOpen 默认值：false
     **/
    public Popconfirm setDefaultOpen(Boolean defaultOpen) {
        setState("defaultOpen", defaultOpen);
        return this;
    }

    /**
     * 关闭后是否销毁 Tooltip
     **/
    public Boolean getDestroyTooltipOnHide() {
        return getState("destroyTooltipOnHide", Boolean.class);
    }

    /**
     * 关闭后是否销毁 Tooltip
     *
     * @param destroyTooltipOnHide 默认值：false
     **/
    public Popconfirm setDestroyTooltipOnHide(Boolean destroyTooltipOnHide) {
        setState("destroyTooltipOnHide", destroyTooltipOnHide);
        return this;
    }

    /**
     * 默认情况下，Tooltip 在关闭时会缓存内容。设置该属性后会始终保持更新
     **/
    public Boolean getFresh() {
        return getState("fresh", Boolean.class);
    }

    /**
     * 默认情况下，Tooltip 在关闭时会缓存内容。设置该属性后会始终保持更新
     *
     * @param fresh 默认值：false
     **/
    public Popconfirm setFresh(Boolean fresh) {
        setState("fresh", fresh);
        return this;
    }

    /**
     * 浮层渲染父节点，默认渲染到 body 上
     **/
    public String getGetPopupContainer() {
        return getState("getPopupContainer", String.class);
    }

    /**
     * 浮层渲染父节点，默认渲染到 body 上
     *
     * @param getPopupContainer 默认值：() => document.body
     **/
    public Popconfirm setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
        return this;
    }

    /**
     * 鼠标移入后延时多少才显示 Tooltip，单位：秒
     **/
    public Double getMouseEnterDelay() {
        return getState("mouseEnterDelay", Double.class);
    }

    /**
     * 鼠标移入后延时多少才显示 Tooltip，单位：秒
     *
     * @param mouseEnterDelay 默认值：0.1
     **/
    public Popconfirm setMouseEnterDelay(Number mouseEnterDelay) {
        setState("mouseEnterDelay", mouseEnterDelay);
        return this;
    }

    /**
     * 鼠标移出后延时多少才隐藏 Tooltip，单位：秒
     **/
    public Double getMouseLeaveDelay() {
        return getState("mouseLeaveDelay", Double.class);
    }

    /**
     * 鼠标移出后延时多少才隐藏 Tooltip，单位：秒
     *
     * @param mouseLeaveDelay 默认值：0.1
     **/
    public Popconfirm setMouseLeaveDelay(Number mouseLeaveDelay) {
        setState("mouseLeaveDelay", mouseLeaveDelay);
        return this;
    }

    /**
     * 气泡框位置，可选 top left right bottom topLeft topRight bottomLeft bottomRight leftTop leftBottom rightTop rightBottom
     **/
    public String getPlacement() {
        return getState(STATE_PLACEMENT, String.class);
    }

    /**
     * 气泡框位置，可选 top left right bottom topLeft topRight bottomLeft bottomRight leftTop leftBottom rightTop rightBottom
     *
     * @param placement 默认值：top
     **/
    public Popconfirm setPlacement(String placement) {
        Objects.requireNonNull(placement);
        setState(STATE_PLACEMENT, placement);
        //  AlignType align = null;
//        switch (placement) {
//            case "top", "bottom":
//                align = new AlignType(-36, 0);
//                break;
//            case "left", "topLeft", "bottomLeft", "leftTop", "leftBottom":
//                align = new AlignType(0, 0);
//                break;
//            case "right", "topRight", "bottomRight", "rightTop", "rightBottom":
//                align = new AlignType(-72, 0);
//                break;
//            default:
//                throw new IllegalArgumentException("Invalid placement value: " + placement);
//        }
//        this.setAlign(align);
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
     * 触发行为
     *
     * @param trigger 默认值：hover
     **/
    public Popconfirm setTrigger(TriggerAction... trigger) {
        setState(STATE_TRIGGER, trigger);
        return this;
    }

    /**
     * 用于手动控制浮层显隐，
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 用于手动控制浮层显隐
     *
     * @param open 默认值：false
     **/
    public Popconfirm setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return this;
    }

    /**
     * 设置 Tooltip 的 z-index
     **/
    public Double getZIndex() {
        return getState("zIndex", Double.class);
    }

    /**
     * 设置 Tooltip 的 z-index
     *
     * @param zIndex 默认值：-
     **/
    public Popconfirm setZIndex(Number zIndex) {
        setState("zIndex", zIndex);
        return this;
    }


    /**
     * 添加子元素
     *
     * @param target
     */

    public Popconfirm add(Component target) {
        Element targetElement = target.getElement();
        //
        Element contentWrapper = getContentElement(CONTENT_WRAPPER);
        contentWrapper.removeAllChildren();
        contentWrapper.appendChild(targetElement);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Popconfirm setHasIcon(boolean hasIcon) {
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
    public Popconfirm setIcon(Component icon) {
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


    public Popconfirm setTitle(String title) {
        setState(STATE_TITLE, title);
        return this;
    }

    public Popconfirm setDescription(String description) {
        setState("description", description);
        return this;
    }


    /**
     * @param content
     */
    public Popconfirm setContent(Component content) {
        Objects.requireNonNull(content, "Children must not be null");
        Element contentWrapper = getContentElement(CONTENT_WRAPPER);
        contentWrapper.appendChild(content.getElement());
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Popconfirm addCancelListener(ComponentEventListener<PopconfirmCancelEvent> listener) {
        super.addListener(PopconfirmCancelEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Popconfirm addConfirmListener(ComponentEventListener<PopconfirmConfirmEvent> listener) {
        super.addListener(PopconfirmConfirmEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Popconfirm addOpenChangeListener(ComponentEventListener<PopconfirmOpenChangeEvent> listener) {
        super.addListener(PopconfirmOpenChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Popconfirm addPopupClickListener(ComponentEventListener<PopconfirmPopupClickEvent> listener) {
        super.addListener(PopconfirmPopupClickEvent.class, listener);
        return this;
    }

}