package com.muyun.vaadin.antd.steps;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.steps.enums.StepsLabelPlacement;
import com.muyun.vaadin.antd.steps.enums.StepsSize;
import com.muyun.vaadin.antd.steps.enums.StepsStatus;
import com.muyun.vaadin.antd.steps.enums.StepsType;
import com.muyun.vaadin.antd.steps.event.StepsChangeEvent;
import com.muyun.vaadin.antd.steps.props.StepItem;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Steps
 *
 * @author muyun
 **/

@JsModule("./antd/steps/steps.tsx")
@Tag("antd-steps")
public class Steps extends BaseAntdComponent<Steps> {

    public Steps() {
        addStateChangeListener(STATE_CURRENT, Integer.class, p -> {
        });
    }

    /**
     * 指定当前步骤，从 0 开始记数。在子 Step 元素中，可以通过 status 属性覆盖状态
     **/
    public Integer getCurrent() {
        return getState(STATE_CURRENT, Integer.class);
    }

    /**
     * 指定当前步骤，从 0 开始记数。在子 Step 元素中，可以通过 status 属性覆盖状态
     *
     * @param current 默认值：0
     **/
    public Steps setCurrent(Integer current) {
        setState(STATE_CURRENT, current);
        return this;
    }

    /**
     * 指定步骤条方向。目前支持水平（horizontal）和竖直（vertical）两种方向
     **/
    public Direction getDirection() {
        return getState(STATE_DIRECTION, Direction.class);
    }

    /**
     * 指定步骤条方向。目前支持水平（horizontal）和竖直（vertical）两种方向
     *
     * @param direction 默认值：horizontal
     **/
    public Steps setDirection(Direction direction) {
        setState(STATE_DIRECTION, direction);
        return this;
    }

    /**
     * 起始序号，从 0 开始记数
     **/
    public Double getInitial() {
        return getState("initial", Double.class);
    }

    /**
     * 起始序号，从 0 开始记数
     *
     * @param initial 默认值：0
     **/
    public Steps setInitial(Number initial) {
        setState("initial", initial);
        return this;
    }

    /**
     * 指定标签放置位置，默认水平放图标右侧，可选 vertical 放图标下方
     **/
    public StepsLabelPlacement getLabelPlacement() {
        return getState("labelPlacement", StepsLabelPlacement.class);
    }

    /**
     * 指定标签放置位置，默认水平放图标右侧，可选 vertical 放图标下方
     *
     * @param labelPlacement 默认值：horizontal
     **/
    public Steps setLabelPlacement(StepsLabelPlacement labelPlacement) {
        setState("labelPlacement", labelPlacement);
        return this;
    }

    /**
     * 当前 process 步骤显示的进度条进度（只对基本类型的 Steps 生效）
     **/
    public Double getPercent() {
        return getState("percent", Double.class);
    }

    /**
     * 当前 process 步骤显示的进度条进度（只对基本类型的 Steps 生效）
     *
     * @param percent 默认值：-
     **/
    public Steps setPercent(Number percent) {
        setState("percent", percent);
        return this;
    }

    /**
     * 点状步骤条，可以设置为一个 function，labelPlacement 将强制为 vertical
     **/
    public Boolean getProgressDot() {
        return getState("progressDot", Boolean.class);
    }

    /**
     * 点状步骤条，可以设置为一个 function，labelPlacement 将强制为 vertical
     *
     * @param progressDot 默认值：false
     **/
    public Steps setProgressDot(Boolean progressDot) {
        setState("progressDot", progressDot);
        return this;
    }

    /**
     * 当屏幕宽度小于 532px 时自动变为垂直模式
     **/
    public Boolean getResponsive() {
        return getState("responsive", Boolean.class);
    }

    /**
     * 当屏幕宽度小于 532px 时自动变为垂直模式
     *
     * @param responsive 默认值：true
     **/
    public Steps setResponsive(Boolean responsive) {
        setState("responsive", responsive);
        return this;
    }

    /**
     * 指定大小，目前支持普通（default）和迷你（small）
     **/
    public StepsSize getSize() {
        return getState(STATE_SIZE, StepsSize.class);
    }

    /**
     * 指定大小，目前支持普通（default）和迷你（small）
     *
     * @param size 默认值：default
     **/
    public Steps setSize(StepsSize size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 指定当前步骤的状态，可选 wait process finish error
     **/
    public StepsStatus getStatus() {
        return getState(STATE_STATUS, StepsStatus.class);
    }

    /**
     * 指定当前步骤的状态，可选 wait process finish error
     *
     * @param status 默认值：process
     **/
    public Steps setStatus(StepsStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }

    /**
     * 步骤条类型，可选 default navigation inline
     **/
    public StepsType getType() {
        return getState(STATE_TYPE, StepsType.class);
    }

    /**
     * 步骤条类型，可选 default navigation inline
     *
     * @param type 默认值：default
     **/
    public Steps setType(StepsType type) {
        setState(STATE_TYPE, type);
        return this;
    }


    /**
     * 配置选项卡内容
     **/
    public String getItems() {
        return getState(STATE_ITEMS, String.class);
    }

    /**
     * 配置选项卡内容
     *
     * @param items 默认值：[]
     **/
    public Steps setItems(Collection<StepItem> items) {
        setState(STATE_ITEMS, items);
        return this;
    }

    public Steps setItems(StepItem... items) {
        return setItems(Arrays.asList(items));
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Steps addChangeListener(ComponentEventListener<StepsChangeEvent> listener) {
        super.addListener(StepsChangeEvent.class, listener);
        return this;
    }


}