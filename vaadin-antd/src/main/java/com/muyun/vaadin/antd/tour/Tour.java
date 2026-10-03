package com.muyun.vaadin.antd.tour;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.tour.enums.TourPlacement;
import com.muyun.vaadin.antd.tour.event.TourChangeEvent;
import com.muyun.vaadin.antd.tour.event.TourCloseEvent;
import com.muyun.vaadin.antd.tour.event.TourFinishEvent;
import com.muyun.vaadin.antd.tour.props.TourStep;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Tour
 *
 * @author muyun
 **/
@JsModule("./antd/tour/tour.tsx")
@Tag("antd-tour")
public class Tour extends BaseAntdComponent<Tour> {

    public Tour() {
        setOpen(false);
        addStateChangeListener(STATE_OPEN, Object.class, p -> {
        });
    }


    /**
     * 是否显示箭头，包含是否指向元素中心的配置
     **/
    public Boolean getArrow() {
        return getState(STATE_ARROW, Boolean.class);
    }

    /**
     * 是否显示箭头，包含是否指向元素中心的配置
     *
     * @param arrow 默认值：true
     **/
    public Tour setArrow(Boolean arrow) {
        setState(STATE_ARROW, arrow);
        return this;
    }


    /**
     * 自定义关闭按钮
     **/
    public String getCloseIcon() {
        return getState("closeIcon", String.class);
    }

    /**
     * 自定义关闭按钮
     *
     * @param closeIcon 默认值：true
     **/
    public Tour setCloseIcon(String closeIcon) {
        setState("closeIcon", closeIcon);
        return this;
    }


    /**
     * 禁用高亮区域交互
     **/
    public Boolean getDisabledInteraction() {
        return getState("disabledInteraction", Boolean.class);
    }

    /**
     * 禁用高亮区域交互
     *
     * @param disabledInteraction 默认值：false
     **/
    public Tour setDisabledInteraction(Boolean disabledInteraction) {
        setState("disabledInteraction", disabledInteraction);
        return this;
    }


    /**
     * 控制高亮区域的圆角边框和显示间距
     **/
    public Double getGap() {
        return getState(STATE_GAP, Double.class);
    }

    /**
     * 控制高亮区域的圆角边框和显示间距
     *
     * @param gap 默认值：{ offset?: 6 ; radius?: 2 }
     **/
    public Tour setGap(Number gap) {
        setState(STATE_GAP, gap);
        return this;
    }


    /**
     * 引导卡片相对于目标元素的位置
     **/
    public TourPlacement getPlacement() {
        return getState(STATE_PLACEMENT, TourPlacement.class);
    }

    /**
     * 引导卡片相对于目标元素的位置
     *
     * @param placement 默认值：bottom
     **/
    public Tour setPlacement(TourPlacement placement) {
        setState(STATE_PLACEMENT, placement);
        return this;
    }


    /**
     * 是否启用蒙层，也可传入配置改变蒙层样式和填充色
     **/
    public ReactStyle getMask() {
        return getState("mask", ReactStyle.class);
    }

    /**
     * 是否启用蒙层，也可传入配置改变蒙层样式和填充色
     *
     * @param mask 默认值：true
     **/
    public Tour setMask(ReactStyle mask) {
        setState("mask", mask);
        return this;
    }

    /**
     * 是否启用蒙层，也可传入配置改变蒙层样式和填充色
     *
     * @param mask 默认值：true
     **/
    public Tour setMask(Boolean mask) {
        setState("mask", mask);
        return this;
    }


    /**
     * 类型，影响底色与文字颜色
     **/
    public String getType() {
        return getState(STATE_TYPE, String.class);
    }

    /**
     * 类型，影响底色与文字颜色
     *
     * @param type 默认值：default
     **/
    public Tour setType(String type) {
        setState(STATE_TYPE, type);
        return this;
    }


    /**
     * 打开引导
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 打开引导
     *
     * @param open 默认值：-
     **/
    public Tour setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return this;
    }


    /**
     * 当前处于哪一步
     **/
    public Double getCurrent() {
        return getState(STATE_CURRENT, Double.class);
    }

    /**
     * 当前处于哪一步
     *
     * @param current 默认值：-
     **/
    public Tour setCurrent(Number current) {
        setState(STATE_CURRENT, current);
        return this;
    }


    /**
     * 是否支持当前元素滚动到视窗内，也可传入配置指定滚动视窗的相关参数
     **/
    public Boolean getScrollIntoViewOptions() {
        return getState("scrollIntoViewOptions", Boolean.class);
    }

    /**
     * 是否支持当前元素滚动到视窗内，也可传入配置指定滚动视窗的相关参数
     *
     * @param scrollIntoViewOptions 默认值：true
     **/
    public Tour setScrollIntoViewOptions(Boolean scrollIntoViewOptions) {
        setState("scrollIntoViewOptions", scrollIntoViewOptions);
        return this;
    }


    /**
     * 自定义指示器
     **/
    public Double getIndicatorsRender() {
        return getState("indicatorsRender", Double.class);
    }

    /**
     * 自定义指示器
     *
     * @param indicatorsRender 默认值：-
     **/
    public Tour setIndicatorsRender(Number indicatorsRender) {
        setState("indicatorsRender", indicatorsRender);
        return this;
    }


    /**
     * 自定义操作按钮
     **/
    public Double getActionsRender() {
        return getState("actionsRender", Double.class);
    }

    /**
     * 自定义操作按钮
     *
     * @param actionsRender 默认值：-
     **/
    public Tour setActionsRender(Number actionsRender) {
        setState("actionsRender", actionsRender);
        return this;
    }


    /**
     * Tour 的层级
     **/
    public Double getZIndex() {
        return getState("zIndex", Double.class);
    }

    /**
     * Tour 的层级
     *
     * @param zIndex 默认值：1001
     **/
    public Tour setZIndex(Number zIndex) {
        setState("zIndex", zIndex);
        return this;
    }


    /**
     * 设置 Tour 浮层的渲染节点，默认是 body
     **/
    public String getGetPopupContainer() {
        return getState("getPopupContainer", String.class);
    }

    /**
     * 设置 Tour 浮层的渲染节点，默认是 body
     *
     * @param getPopupContainer 默认值：body
     **/
    public Tour setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
        return this;
    }


    /**
     *
     **/
    public Tour setSteps(Collection<TourStep> steps) {
        setState("steps", steps);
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
    public Tour addCloseListener(ComponentEventListener<TourCloseEvent> listener) {
        super.addListener(TourCloseEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tour addFinishListener(ComponentEventListener<TourFinishEvent> listener) {
        super.addListener(TourFinishEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tour addChangeListener(ComponentEventListener<TourChangeEvent> listener) {
        super.addListener(TourChangeEvent.class, listener);
        return this;
    }


}