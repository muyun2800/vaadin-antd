package com.muyun.vaadin.antd.timeline;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.timeline.enums.TimelineMode;
import com.muyun.vaadin.antd.timeline.props.TimelineItem;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.STATE_ITEMS;
import static com.muyun.vaadin.antd.common.Constants.STATE_MODE;

/**
 * Timeline
 *
 * @author muyun
 **/
@JsModule("./antd/timeline/timeline.tsx")
@Tag("antd-timeline")
public class Timeline extends BaseAntdComponent<Timeline> {

    public Timeline() {
        setReverse(false);
    }


    /**
     * 通过设置 mode 可以改变时间轴和内容的相对位置
     **/
    public TimelineMode getMode() {
        return getState(STATE_MODE, TimelineMode.class);
    }


    /**
     * 通过设置 mode 可以改变时间轴和内容的相对位置
     * - 'left'  label时间标签出现在左边
     * -  'right' label时间标签出现在右边
     * -  'alternate' label时间标签交替出现在左右两边
     *
     * @param mode 默认值：-
     **/
    public Timeline setMode(TimelineMode mode) {
        setState(STATE_MODE, mode);
        return this;
    }


    /**
     * 节点排序
     **/
    public Boolean getReverse() {
        return getState("reverse", Boolean.class);
    }

    /**
     * 节点排序
     *
     * @param reverse 默认值：false
     **/
    public Timeline setReverse(Boolean reverse) {
        setState("reverse", reverse);
        return this;
    }


    /**
     * 选项配置
     **/
    public String getItems() {
        return getState(STATE_ITEMS, String.class);
    }

    /**
     * 选项配置
     *
     * @param items 默认值：-
     **/
    public Timeline setItems(Collection<TimelineItem> items) {
        setState(STATE_ITEMS, items);
        return this;
    }

    /**
     * 选项配置
     *
     * @param items 默认值：-
     **/
    public Timeline setItems(TimelineItem... items) {
        return setItems(Arrays.asList(items));
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Timeline setHasPending(boolean hasPending) {
        setState("hasPending", hasPending);
        return this;
    }

    /**
     *
     **/
    public String getPending() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Timeline setPending(String pendingText) {
        setHasPending(true);
        Element pendingWrapper = getContentElement("pendingWrapper");
        pendingWrapper.setText(pendingText);
        return this;
    }

    /**
     *
     **/
    public Timeline setPending(Component pending) {
        Element pendingWrapper = getContentElement("pendingWrapper");
        if (pending == null) {
            setHasPending(false);
            pendingWrapper.removeAllChildren();
        } else {
            setHasPending(true);
            pendingWrapper.removeAllChildren();
            pendingWrapper.appendChild(pending.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Timeline setHasPendingDot(boolean hasPendingDot) {
        setState("hasPendingDot", hasPendingDot);
        return this;
    }

    /**
     *
     **/
    public String getPendingDot() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Timeline setPendingDot(String pendingDotText) {
        setHasPendingDot(true);
        Element pendingDotWrapper = getContentElement("pendingDotWrapper");
        pendingDotWrapper.setText(pendingDotText);
        return this;
    }

    /**
     *
     **/
    public Timeline setPendingDot(Component pendingDot) {
        Element pendingDotWrapper = getContentElement("pendingDotWrapper");
        if (pendingDot == null) {
            setHasPendingDot(false);
            pendingDotWrapper.removeAllChildren();
        } else {
            setHasPendingDot(true);
            pendingDotWrapper.removeAllChildren();
            pendingDotWrapper.appendChild(pendingDot.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}