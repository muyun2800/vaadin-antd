package com.muyun.vaadin.antd.statistic;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.STATE_LOADING;
import static com.muyun.vaadin.antd.common.Constants.STATE_VALUE;

/**
 * Statistic
 *
 * @author muyun
 **/
@JsModule("./antd/statistic/statistic.tsx")
@Tag("antd-statistic")
public class Statistic extends BaseAntdComponent<Statistic> {

    public Statistic() {
    }

    public Statistic(Number value, String title) {
        setValue(value);
        setTitle(title);
    }

    public Statistic(Number value) {
        setValue(value);
    }


    /**
     * 设置小数点
     **/
    public String getDecimalSeparator() {
        return getState("decimalSeparator", String.class);
    }

    /**
     * 设置小数点
     *
     * @param decimalSeparator 默认值：.
     **/
    public Statistic setDecimalSeparator(String decimalSeparator) {
        setState("decimalSeparator", decimalSeparator);
        return this;
    }


    /**
     * 自定义数值展示
     **/
    public String getFormatter() {
        return getState("formatter", String.class);
    }

    /**
     * 自定义数值展示
     *
     * @param formatter 默认值：-
     **/
    public Statistic setFormatter(String formatter) {
        setState("formatter", formatter);
        return this;
    }


    /**
     * 设置千分位标识符
     **/
    public String getGroupSeparator() {
        return getState("groupSeparator", String.class);
    }

    /**
     * 设置千分位标识符
     *
     * @param groupSeparator 默认值：,
     **/
    public Statistic setGroupSeparator(String groupSeparator) {
        setState("groupSeparator", groupSeparator);
        return this;
    }


    /**
     * 数值是否加载中
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 数值是否加载中
     *
     * @param loading 默认值：false
     **/
    public Statistic setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }


    /**
     * 数值精度
     **/
    public Double getPrecision() {
        return getState("precision", Double.class);
    }

    /**
     * 数值精度
     *
     * @param precision 默认值：-
     **/
    public Statistic setPrecision(Number precision) {
        setState("precision", precision);
        return this;
    }


    /**
     * 数值内容
     **/
    public Double getValue() {
        return getState(STATE_VALUE, Double.class);
    }

    /**
     * 数值内容
     *
     * @param value 默认值：-
     **/
    public Statistic setValue(Number value) {
        setState(STATE_VALUE, value);
        return this;
    }


    /**
     * 设置数值区域的样式
     **/
    public ReactStyle getValueStyle() {
        return getState("valueStyle", ReactStyle.class);
    }

    /**
     * 设置数值区域的样式
     *
     * @param valueStyle 默认值：-
     **/
    public Statistic setValueStyle(ReactStyle valueStyle) {
        setState("valueStyle", valueStyle);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Statistic setHasPrefix(boolean hasPrefix) {
        setState("hasPrefix", hasPrefix);
        return this;
    }

    /**
     *
     **/
    public String getPrefix() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Statistic setPrefix(String prefixText) {
        setHasPrefix(true);
        Element prefixWrapper = getContentElement("prefixWrapper");
        prefixWrapper.setText(prefixText);
        return this;
    }

    /**
     *
     **/
    public Statistic setPrefix(Component prefix) {
        Element prefixWrapper = getContentElement("prefixWrapper");
        if (prefix == null) {
            setHasPrefix(false);
            prefixWrapper.removeAllChildren();
        } else {
            setHasPrefix(true);
            prefixWrapper.removeAllChildren();
            prefixWrapper.appendChild(prefix.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Statistic setHasSuffix(boolean hasSuffix) {
        setState("hasSuffix", hasSuffix);
        return this;
    }

    /**
     *
     **/
    public String getSuffix() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Statistic setSuffix(String suffixText) {
        setHasSuffix(true);
        Element suffixWrapper = getContentElement("suffixWrapper");
        suffixWrapper.setText(suffixText);
        return this;
    }

    /**
     *
     **/
    public Statistic setSuffix(Component suffix) {
        Element suffixWrapper = getContentElement("suffixWrapper");
        if (suffix == null) {
            setHasSuffix(false);
            suffixWrapper.removeAllChildren();
        } else {
            setHasSuffix(true);
            suffixWrapper.removeAllChildren();
            suffixWrapper.appendChild(suffix.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Statistic setHasTitle(boolean hasTitle) {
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
    public Statistic setTitle(String titleText) {
        setHasTitle(true);
        Element titleWrapper = getContentElement("titleWrapper");
        titleWrapper.setText(titleText);
        return this;
    }

    /**
     *
     **/
    public Statistic setTitle(Component title) {
        Element titleWrapper = getContentElement("titleWrapper");
        if (title == null) {
            setHasTitle(false);
            titleWrapper.removeAllChildren();
        } else {
            setHasTitle(true);
            titleWrapper.removeAllChildren();
            titleWrapper.appendChild(title.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}