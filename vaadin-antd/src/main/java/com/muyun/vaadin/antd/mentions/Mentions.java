package com.muyun.vaadin.antd.mentions;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.mentions.enums.MentionsPlacement;
import com.muyun.vaadin.antd.mentions.event.*;
import com.muyun.vaadin.antd.mentions.props.MentionsOption;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Mentions
 *
 * @author muyun
 **/
@JsModule("./antd/mentions/mentions.tsx")
@Tag("antd-mentions")
public class Mentions<T> extends BaseAntdComponent<Mentions<T>> {

    public Mentions() {
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
    }


    /**
     * 可以点击清除图标删除内容
     **/
    public Boolean getAllowClear() {
        return getState(STATE_ALLOW_CLEAR, Boolean.class);
    }

    /**
     * 可以点击清除图标删除内容
     *
     * @param allowClear 默认值：false
     **/
    public Mentions<T> setAllowClear(Boolean allowClear) {
        setState(STATE_ALLOW_CLEAR, allowClear);
        return this;
    }


    /**
     * 自动获得焦点
     **/
    public Boolean getAutoFocus() {
        return getState(STATE_AUTO_FOCUS, Boolean.class);
    }

    /**
     * 自动获得焦点
     *
     * @param autoFocus 默认值：false
     **/
    public Mentions<T> setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * 自适应内容高度，可设置为 true | false 或对象：{ minRows: 2, maxRows: 6 }
     **/
    public Boolean getAutoSize() {
        return getState("autoSize", Boolean.class);
    }

    /**
     * 自适应内容高度，可设置为 true | false 或对象：{ minRows: 2, maxRows: 6 }
     *
     * @param autoSize 默认值：false
     **/
    public Mentions<T> setAutoSize(Boolean autoSize) {
        setState("autoSize", autoSize);
        return this;
    }


    /**
     * 默认值
     **/
    public T getDefaultValue() {
        return (T) getState(STATE_DEFAULT_VALUE, String.class);
    }

    /**
     * 默认值
     *
     * @param defaultValue 默认值：-
     **/
    public Mentions<T> setDefaultValue(String defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 自定义过滤逻辑
     **/
    public Boolean getFilterOption() {
        return getState("filterOption", Boolean.class);
    }

    /**
     * 自定义过滤逻辑
     *
     * @param filterOption 默认值：-
     **/
    public Mentions<T> setFilterOption(Boolean filterOption) {
        setState("filterOption", filterOption);
        return this;
    }


    /**
     * 指定建议框挂载的 HTML 节点
     **/
    public String getGetPopupContainer() {
        return getState("getPopupContainer", String.class);
    }

    /**
     * 指定建议框挂载的 HTML 节点
     *
     * @param getPopupContainer 默认值：-
     **/
    public Mentions<T> setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
        return this;
    }


    /**
     * 弹出层展示位置
     **/
    public MentionsPlacement getPlacement() {
        return getState(STATE_PLACEMENT, MentionsPlacement.class);
    }

    /**
     * 弹出层展示位置
     *
     * @param placement 默认值：bottom
     **/
    public Mentions<T> setPlacement(MentionsPlacement placement) {
        setState(STATE_PLACEMENT, placement);
        return this;
    }


    /**
     * 设置触发关键字
     **/
    public String getPrefix() {
        return getState("prefix", String.class);
    }

    /**
     * 设置触发关键字
     *
     * @param prefix 默认值：@
     **/
    public Mentions<T> setPrefix(String prefix) {
        setState("prefix", prefix);
        return this;
    }


    /**
     * 设置选中项前后分隔符
     **/
    public String getSplit() {
        return getState("split", String.class);
    }

    /**
     * 设置选中项前后分隔符
     *
     * @param split 默认值：
     **/
    public Mentions<T> setSplit(String split) {
        setState("split", split);
        return this;
    }


    /**
     * 设置校验状态
     **/
    public InputStatus getStatus() {
        return getState(STATE_STATUS, InputStatus.class);
    }

    /**
     * 设置校验状态
     *
     * @param status 默认值：-
     **/
    public Mentions<T> setStatus(InputStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }


    /**
     * 自定义触发验证逻辑
     **/
    public String getValidateSearch() {
        return getState("validateSearch", String.class);
    }

    /**
     * 自定义触发验证逻辑
     *
     * @param validateSearch 默认值：-
     **/
    public Mentions<T> setValidateSearch(String validateSearch) {
        setState("validateSearch", validateSearch);
        return this;
    }


    /**
     * 设置值
     **/
    public T getValue() {
        return (T) getState(STATE_VALUE, String.class);
    }

    /**
     * 设置值
     *
     * @param value 默认值：-
     **/
    public Mentions<T> setValue(T value) {
        setState(STATE_VALUE, value);
        return this;
    }


    /**
     * 形态变体
     **/
    public Variant getVariant() {
        return getState(STATE_VARIANT, Variant.class);
    }

    /**
     * 形态变体
     *
     * @param variant 默认值：outlined
     **/
    public Mentions<T> setVariant(Variant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }


    /**
     * 选项配置
     **/
    public String getOptions() {
        return getState(STATE_OPTIONS, String.class);
    }

    /**
     * 选项配置
     *
     * @param options 默认值：[]
     **/
    public Mentions<T> setOptions(Collection<MentionsOption<T>> options) {
        setState(STATE_OPTIONS, options);
        return this;
    }

    /**
     * 选项配置
     *
     * @param options 默认值：[]
     **/
    public Mentions<T> setOptions(MentionsOption... options) {
        return setOptions(Arrays.asList(options));
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Mentions<T> setHasNotFoundContent(boolean hasNotFoundContent) {
        setState("hasNotFoundContent", hasNotFoundContent);
        return this;
    }

    /**
     *
     **/
    public String getNotFoundContent() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Mentions<T> setNotFoundContent(String notFoundContentText) {
        setHasNotFoundContent(true);
        Element notFoundContentWrapper = getContentElement("notFoundContentWrapper");
        notFoundContentWrapper.setText(notFoundContentText);
        return this;
    }

    /**
     *
     **/
    public Mentions<T> setNotFoundContent(Component notFoundContent) {
        Element notFoundContentWrapper = getContentElement("notFoundContentWrapper");
        if (notFoundContent == null) {
            setHasNotFoundContent(false);
            notFoundContentWrapper.removeAllChildren();
        } else {
            setHasNotFoundContent(true);
            notFoundContentWrapper.removeAllChildren();
            notFoundContentWrapper.appendChild(notFoundContent.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Mentions<T> addBlurListener(ComponentEventListener<MentionsBlurEvent> listener) {
        super.addListener(MentionsBlurEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Mentions<T> addChangeListener(ComponentEventListener<MentionsChangeEvent> listener) {
        super.addListener(MentionsChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Mentions<T> addClearListener(ComponentEventListener<MentionsClearEvent> listener) {
        super.addListener(MentionsClearEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Mentions<T> addFocusListener(ComponentEventListener<MentionsFocusEvent> listener) {
        super.addListener(MentionsFocusEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Mentions<T> addResizeListener(ComponentEventListener<MentionsResizeEvent> listener) {
        super.addListener(MentionsResizeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Mentions<T> addSearchListener(ComponentEventListener<MentionsSearchEvent> listener) {
        super.addListener(MentionsSearchEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Mentions<T> addSelectListener(ComponentEventListener<MentionsSelectEvent> listener) {
        super.addListener(MentionsSelectEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Mentions<T> addPopupScrollListener(ComponentEventListener<MentionsPopupScrollEvent> listener) {
        super.addListener(MentionsPopupScrollEvent.class, listener);
        return this;
    }


}