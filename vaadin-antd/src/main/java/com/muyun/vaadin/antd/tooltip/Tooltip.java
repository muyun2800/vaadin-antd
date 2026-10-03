package com.muyun.vaadin.antd.tooltip;


import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.AlignType;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.TooltipPlacement;
import com.muyun.vaadin.antd.common.enums.TriggerAction;
import com.muyun.vaadin.antd.tooltip.event.TooltipOpenChangeEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.List;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * 鼠标移入则显示提示，移出消失，气泡浮层不承载复杂文本和操作。
 * 可用来代替系统默认的 title 提示，提供一个 按钮/文字/操作 的文案解释。
 *
 * @author muyun
 **/

@JsModule("./antd/tooltip/tooltip.tsx")
@Tag("antd-tooltip")
public class Tooltip extends BaseAntdComponent<Tooltip> {

    // Component targetComponent;


    public Tooltip() {
        // 默认触发方式
        // setTrigger(TriggerAction.HOVER);
        // 默认显示位置
        // setPlacement(TooltipPlacement.TOP);
    }


    /**
     * 该值将合并到 placement 的配置中，设置参考 dom-align
     **/
    public String getAlign() {
        return getState(STATE_ALIGN, String.class);
    }

    /**
     * 该值将合并到 placement 的配置中，设置参考 dom-align
     *
     * @param align 默认值：-
     **/
    public Tooltip setAlign(AlignType align) {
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
    public Tooltip setArrow(Boolean arrow) {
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
    public Tooltip setAutoAdjustOverflow(Boolean autoAdjustOverflow) {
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
    public Tooltip setColor(String color) {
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
    public Tooltip setDefaultOpen(Boolean defaultOpen) {
        setState("defaultOpen", defaultOpen);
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
    public Tooltip setFresh(Boolean fresh) {
        setState("fresh", fresh);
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
    public Tooltip setMouseEnterDelay(Number mouseEnterDelay) {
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
    public Tooltip setMouseLeaveDelay(Number mouseLeaveDelay) {
        setState("mouseLeaveDelay", mouseLeaveDelay);
        return this;
    }


    /**
     * 气泡框位置，可选 top left right bottom topLeft topRight bottomLeft bottomRight leftTop leftBottom rightTop rightBottom
     **/
    public TooltipPlacement getPlacement() {
        return getState(STATE_PLACEMENT, TooltipPlacement.class);
    }


    /**
     * 气泡框位置，可选 top left right bottom topLeft topRight bottomLeft bottomRight leftTop leftBottom rightTop rightBottom
     *
     * @param placement 默认值：top
     **/
    public Tooltip setPlacement(TooltipPlacement placement) {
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
     * 触发行为 ,可使用数组设置多个触发行为
     *
     * @param triggerAction 默认值：hover
     **/
    public Tooltip setTrigger(TriggerAction... triggerAction) {
        setState(STATE_TRIGGER, triggerAction);
        return this;
    }


    /**
     * 用于手动控制浮层显隐，小于 4.23.0 使用 visible（为什么?）
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 用于手动控制浮层显隐，小于 4.23.0 使用 visible（为什么?）
     *
     * @param open 默认值：false
     **/
    public Tooltip setOpen(Boolean open) {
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
    public Tooltip setZIndex(Number zIndex) {
        setState("zIndex", zIndex);
        return this;
    }


    /**
     * 添加子元素
     *
     * @param target
     */

    public Tooltip add(Component target) {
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
    public String getTitle() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Tooltip setTitle(String titleText) {
        Element titleWrapper = getContentElement("titleWrapper");
        titleWrapper.setText(titleText);
        return this;
    }

    /**
     *
     **/
    public Tooltip setTitle(Component title) {
        Element titleWrapper = getContentElement("titleWrapper");
        titleWrapper.removeAllChildren();
        titleWrapper.appendChild(title.getElement());
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Tooltip addOpenChangeListener(ComponentEventListener<TooltipOpenChangeEvent> listener) {
        super.addListener(TooltipOpenChangeEvent.class, listener);
        return this;
    }


}