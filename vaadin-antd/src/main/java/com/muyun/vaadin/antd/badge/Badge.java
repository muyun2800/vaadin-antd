package com.muyun.vaadin.antd.badge;

import com.muyun.vaadin.antd.badge.enums.BadgeSize;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.enums.PresetStatusColorType;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Badge
 *
 * @author muyun
 **/
@JsModule("./antd/badge/badge.tsx")
@Tag("antd-badge")
public class Badge extends BaseAntdComponent<Badge> implements HasChildren<Badge> {

    public Badge() {
        // nop
    }


    /**
     * 自定义小圆点的颜色
     **/
    public String getColor() {
        return getState("color", String.class);
    }

    /**
     * 自定义小圆点的颜色
     *
     * @param color 默认值：-
     **/
    public Badge setColor(String color) {
        setState("color", color);
        return this;
    }


    /**
     * 不展示数字，只有一个小红点
     **/
    public Boolean getDot() {
        return getState("dot", Boolean.class);
    }

    /**
     * 不展示数字，只有一个小红点
     *
     * @param dot 默认值：false
     **/
    public Badge setDot(Boolean dot) {
        setState("dot", dot);
        return this;
    }


    /**
     * 设置状态点的位置偏移
     **/
    public Double getOffset() {
        return getState(STATE_OFFSET, Double.class);
    }

    /**
     * 设置状态点的位置偏移
     *
     * @param offset 默认值：-
     **/
    public Badge setOffset(Number offset) {
        setState(STATE_OFFSET, offset);
        return this;
    }


    /**
     * 展示封顶的数字值
     **/
    public Double getOverflowCount() {
        return getState("overflowCount", Double.class);
    }

    /**
     * 展示封顶的数字值
     *
     * @param overflowCount 默认值：99
     **/
    public Badge setOverflowCount(Number overflowCount) {
        setState("overflowCount", overflowCount);
        return this;
    }


    /**
     * 当数值为 0 时，是否展示 Badge
     **/
    public Boolean getShowZero() {
        return getState("showZero", Boolean.class);
    }

    /**
     * 当数值为 0 时，是否展示 Badge
     *
     * @param showZero 默认值：false
     **/
    public Badge setShowZero(Boolean showZero) {
        setState("showZero", showZero);
        return this;
    }


    /**
     * 在设置了 count 的前提下有效，设置小圆点的大小
     **/
    public BadgeSize getSize() {
        return getState(STATE_SIZE, BadgeSize.class);
    }

    /**
     * 在设置了 count 的前提下有效，设置小圆点的大小
     *
     * @param size 默认值：-
     **/
    public Badge setSize(BadgeSize size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 设置 Badge 为状态点
     **/
    public PresetStatusColorType getStatus() {
        return getState(STATE_STATUS, PresetStatusColorType.class);
    }

    /**
     * 设置 Badge 为状态点
     *
     * @param status 默认值：-
     **/
    public Badge setStatus(PresetStatusColorType status) {
        setState(STATE_STATUS, status);
        return this;
    }


    /**
     * 设置鼠标放在状态点上时显示的文字
     **/
    public String getTitle() {
        return getState(STATE_TITLE, String.class);
    }

    /**
     * 设置鼠标放在状态点上时显示的文字
     *
     * @param title 默认值：-
     **/
    public Badge setTitle(String title) {
        setState(STATE_TITLE, title);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Badge setHasCount(boolean hasCount) {
        setState("hasCount", hasCount);
        return this;
    }

    /**
     *
     **/
    public String getCount() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Badge setCount(String countText) {
        setHasCount(true);
        Element countWrapper = getContentElement("countWrapper");
        countWrapper.setText(countText);
        return this;
    }

    public Badge setCount(Integer countNumber) {
        setState("countNumber", countNumber);
        return this;
    }


    /**
     *
     **/
    public Badge setCount(Component count) {
        Element countWrapper = getContentElement("countWrapper");
        if (count == null) {
            setHasCount(false);
            countWrapper.removeAllChildren();
        } else {
            setHasCount(true);
            countWrapper.removeAllChildren();
            countWrapper.appendChild(count.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Badge setHasText(boolean hasText) {
        setState("hasText", hasText);
        return this;
    }

    /**
     *
     **/
    public String getText() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Badge setTextText(String textText) {
        setHasText(true);
        Element textWrapper = getContentElement("textWrapper");
        textWrapper.setText(textText);
        return this;
    }

    /**
     *
     **/
    public Badge setText(Component text) {
        Element textWrapper = getContentElement("textWrapper");
        if (text == null) {
            setHasText(false);
            textWrapper.removeAllChildren();
        } else {
            setHasText(true);
            textWrapper.removeAllChildren();
            textWrapper.appendChild(text.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}