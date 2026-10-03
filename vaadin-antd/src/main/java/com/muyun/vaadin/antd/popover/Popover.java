package com.muyun.vaadin.antd.popover;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.AlignType;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.TriggerAction;
import com.muyun.vaadin.antd.common.util.VaadinUtils;
import com.muyun.vaadin.antd.popover.event.PopoverOpenChangeEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Popover
 *
 * @author muyun
 **/
@JsModule("./antd/popover/popover.tsx")
@Tag("antd-popover")
public class Popover extends BaseAntdComponent<Popover> {

    public Popover() {
        setHasContent(true);
        setHasTitle(true);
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
    public Popover setAlign(AlignType align) {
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
    public Popover setArrow(Boolean arrow) {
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
    public Popover setAutoAdjustOverflow(Boolean autoAdjustOverflow) {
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
    public Popover setColor(String color) {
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
    public Popover setDefaultOpen(Boolean defaultOpen) {
        setState("defaultOpen", defaultOpen);
        return this;
    }


    /**
     * 关闭后是否销毁 dom
     **/
    public Boolean getDestroyOnHidden() {
        return getState("destroyOnHidden", Boolean.class);
    }

    /**
     * 关闭后是否销毁 dom
     *
     * @param destroyOnHidden 默认值：false
     **/
    public Popover setDestroyOnHidden(Boolean destroyOnHidden) {
        setState("destroyOnHidden", destroyOnHidden);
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
    public Popover setFresh(Boolean fresh) {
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
    public Popover setGetPopupContainer(String getPopupContainer) {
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
    public Popover setMouseEnterDelay(Number mouseEnterDelay) {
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
    public Popover setMouseLeaveDelay(Number mouseLeaveDelay) {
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
    public Popover setPlacement(String placement) {
        Objects.requireNonNull(placement);
        setState(STATE_PLACEMENT, placement);
//        AlignType align = null;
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
    public Popover setTrigger(TriggerAction... trigger) {
        setState(STATE_TRIGGER, trigger);
        return this;
    }


    public Popover setTriggerNode(String triggerNode) {
        setState("triggerNode", triggerNode);
        return this;
    }


    public Popover setTriggerNode(Component triggerNode) {
        setState("triggerNode", triggerNode.getElement().getAttribute("id"));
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
    public Popover setOpen(Boolean open) {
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
    public Popover setZIndex(Number zIndex) {
        setState("zIndex", zIndex);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Popover setHasContent(boolean hasContent) {
        setState("hasContent", hasContent);
        return this;
    }

    /**
     *
     **/
    public String getContent() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Popover setContent(String contentText) {
        setHasContent(true);
        Element contentWrapper = getContentElement(CONTENT_WRAPPER);
        contentWrapper.setText(contentText);
        return this;
    }


    /**
     *
     **/
    public Popover setContent(Component content) {
        VaadinUtils.updateUiWithDelay(200, () -> {
            Element contentWrapper = getContentElement(CONTENT_WRAPPER);
            if (content == null) {
                setHasContent(false);
                contentWrapper.removeAllChildren();
            } else {
                setHasContent(true);
                contentWrapper.removeAllChildren();
                contentWrapper.appendChild(content.getElement());
            }
        });
        return this;
    }

    /**
     *
     **/
    private Popover setHasTitle(boolean hasTitle) {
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
    public Popover setTitle(String titleText) {
        VaadinUtils.updateUiWithDelay(500, () -> {
            setHasTitle(true);
            Element titleWrapper = getContentElement("titleWrapper");
            titleWrapper.setText(titleText);
        });
        return this;
    }


    /**
     *
     **/
    public Popover setTitle(Component title) {
        VaadinUtils.updateUiWithDelay(200, () -> {
            Element titleWrapper = getContentElement("titleWrapper");
            if (title == null) {
                setHasTitle(false);
                titleWrapper.removeAllChildren();
            } else {
                setHasTitle(true);
                titleWrapper.removeAllChildren();
                titleWrapper.appendChild(title.getElement());
            }
        });
        return this;
    }


    /**
     * 添加子元素
     *
     * @param target
     */

    public Popover add(Component target) {
        Element targetElement = target.getElement();
        //
        Element childrenWrapper = getContentElement("childrenWrapper");
        childrenWrapper.removeAllChildren();
        childrenWrapper.appendChild(targetElement);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Popover addOpenChangeListener(ComponentEventListener<PopoverOpenChangeEvent> listener) {
        super.addListener(PopoverOpenChangeEvent.class, listener);
        return this;
    }


}