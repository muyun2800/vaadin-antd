package com.muyun.vaadin.antd.autocomplete;

import com.muyun.vaadin.antd.autocomplete.event.*;
import com.muyun.vaadin.antd.autocomplete.props.AutoCompleteOption;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * AutoComplete
 *
 * @author muyun
 **/

@JsModule("./antd/autocomplete/auto-complete.tsx")
@Tag("antd-auto-complete")
public class AutoComplete<T> extends BaseAntdComponent<AutoComplete<T>> {

    public AutoComplete() {
        // nop
    }


    /**
     * 支持清除
     **/
    public Boolean getAllowClear() {
        return getState(STATE_ALLOW_CLEAR, Boolean.class);
    }

    /**
     * 支持清除
     *
     * @param allowClear 默认值：false
     **/
    public AutoComplete<T> setAllowClear(Boolean allowClear) {
        setState(STATE_ALLOW_CLEAR, allowClear);
        return this;
    }


    /**
     * 自动获取焦点
     **/
    public Boolean getAutoFocus() {
        return getState(STATE_AUTO_FOCUS, Boolean.class);
    }

    /**
     * 自动获取焦点
     *
     * @param autoFocus 默认值：false
     **/
    public AutoComplete<T> setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * 使用键盘选择选项的时候把选中项回填到输入框中
     **/
    public Boolean getBackfill() {
        return getState("backfill", Boolean.class);
    }

    /**
     * 使用键盘选择选项的时候把选中项回填到输入框中
     *
     * @param backfill 默认值：false
     **/
    public AutoComplete<T> setBackfill(Boolean backfill) {
        setState("backfill", backfill);
        return this;
    }


    /**
     * 自动完成的数据源，不能和自定义输入框同时配置
     **/
    public String getReactChildren() {
        return getState("reactChildren", String.class);
    }

    /**
     * 自动完成的数据源，不能和自定义输入框同时配置
     *
     * @param reactChildren 默认值：-
     **/
    public AutoComplete<T> setReactChildren(String reactChildren) {
        setState("reactChildren", reactChildren);
        return this;
    }


    /**
     * 是否默认高亮第一个选项
     **/
    public Boolean getDefaultActiveFirstOption() {
        return getState("defaultActiveFirstOption", Boolean.class);
    }

    /**
     * 是否默认高亮第一个选项
     *
     * @param defaultActiveFirstOption 默认值：true
     **/
    public AutoComplete<T> setDefaultActiveFirstOption(Boolean defaultActiveFirstOption) {
        setState("defaultActiveFirstOption", defaultActiveFirstOption);
        return this;
    }


    /**
     * 是否默认展开下拉菜单
     **/
    public Boolean getDefaultOpen() {
        return getState("defaultOpen", Boolean.class);
    }

    /**
     * 是否默认展开下拉菜单
     *
     * @param defaultOpen 默认值：-
     **/
    public AutoComplete<T> setDefaultOpen(Boolean defaultOpen) {
        setState("defaultOpen", defaultOpen);
        return this;
    }


    /**
     * 指定默认选中的条目
     **/
    public String getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, String.class);
    }

    /**
     * 指定默认选中的条目
     *
     * @param defaultValue 默认值：-
     **/
    public AutoComplete<T> setDefaultValue(String defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 是否禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 是否禁用
     *
     * @param disabled 默认值：false
     **/
    public AutoComplete<T> setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 自定义下拉框内容
     **/
    public String getPopupRender() {
        return getState("popupRender", String.class);
    }

    /**
     * 自定义下拉框内容
     *
     * @param popupRender 默认值：-
     **/
    public AutoComplete<T> setPopupRender(String popupRender) {
        setState("popupRender", popupRender);
        return this;
    }


    /**
     * 下拉菜单和选择器同宽。默认将设置 min-width，当值小于选择框宽度时会被忽略。false 时会关闭虚拟滚动
     **/
    public Boolean getPopupMatchSelectWidth() {
        return getState("popupMatchSelectWidth", Boolean.class);
    }

    /**
     * 下拉菜单和选择器同宽。默认将设置 min-width，当值小于选择框宽度时会被忽略。false 时会关闭虚拟滚动
     *
     * @param popupMatchSelectWidth 默认值：true
     **/
    public AutoComplete<T> setPopupMatchSelectWidth(Boolean popupMatchSelectWidth) {
        setState("popupMatchSelectWidth", popupMatchSelectWidth);
        return this;
    }


    /**
     * 是否根据输入项进行筛选。当其为一个函数时，会接收 inputValue option 两个参数，当 option 符合筛选条件时，应返回 true，反之则返回 false
     **/
    public Boolean getFilterOption() {
        return getState("filterOption", Boolean.class);
    }

    /**
     * 是否根据输入项进行筛选。当其为一个函数时，会接收 inputValue option 两个参数，当 option 符合筛选条件时，应返回 true，反之则返回 false
     *
     * @param filterOption 默认值：true
     **/
    public AutoComplete<T> setFilterOption(Boolean filterOption) {
        setState("filterOption", filterOption);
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
    public AutoComplete<T> setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
        return this;
    }


    /**
     * 是否展开下拉菜单
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 是否展开下拉菜单
     *
     * @param open 默认值：-
     **/
    public AutoComplete<T> setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return this;
    }


    /**
     * 数据化配置选项内容，相比 jsx 定义会获得更好的渲染性能
     **/
    public String getOptions() {
        return getState(STATE_OPTIONS, String.class);
    }

    /**
     * 数据化配置选项内容，相比 jsx 定义会获得更好的渲染性能
     *
     * @param options 默认值：-
     **/
    public AutoComplete<T> setOptions(Collection<AutoCompleteOption<T>> options) {
        setState(STATE_OPTIONS, options);
        return this;
    }

    /**
     * 数据化配置选项内容，相比 jsx 定义会获得更好的渲染性能
     *
     * @param options 默认值：-
     **/
    public AutoComplete<T> setOptions(AutoCompleteOption<T>... options) {
        return setOptions(Arrays.asList(options));
    }


    /**
     * 输入框提示
     **/
    public String getPlaceholder() {
        return getState(STATE_PLACEHOLDER, String.class);
    }

    /**
     * 输入框提示
     *
     * @param placeholder 默认值：-
     **/
    public AutoComplete<T> setPlaceholder(String placeholder) {
        setState(STATE_PLACEHOLDER, placeholder);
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
    public AutoComplete<T> setStatus(InputStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }


    /**
     * 控件大小
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 控件大小
     *
     * @param size 默认值：-
     **/
    public AutoComplete<T> setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 指定当前选中的条目
     **/
    public String getValue() {
        return getState(STATE_VALUE, String.class);
    }

    /**
     * 指定当前选中的条目
     *
     * @param value 默认值：-
     **/
    public AutoComplete<T> setValue(String value) {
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
    public AutoComplete<T> setVariant(Variant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }


    /**
     * 设置 false 时关闭虚拟滚动
     **/
    public Boolean getVirtual() {
        return getState("virtual", Boolean.class);
    }

    /**
     * 设置 false 时关闭虚拟滚动
     *
     * @param virtual 默认值：true
     **/
    public AutoComplete<T> setVirtual(Boolean virtual) {
        setState("virtual", virtual);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private AutoComplete<T> setHasNotFoundContent(boolean hasNotFoundContent) {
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
    public AutoComplete<T> setNotFoundContent(String notFoundContentText) {
        setHasNotFoundContent(true);
        Element notFoundContentWrapper = getContentElement("notFoundContentWrapper");
        notFoundContentWrapper.setText(notFoundContentText);
        return this;
    }

    /**
     *
     **/
    public AutoComplete<T> setNotFoundContent(Component notFoundContent) {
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
    public AutoComplete<T> addBlurListener(ComponentEventListener<AutoCompleteBlurEvent> listener) {
        super.addListener(AutoCompleteBlurEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public AutoComplete<T> addChangeListener(ComponentEventListener<AutoCompleteChangeEvent> listener) {
        super.addListener(AutoCompleteChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public AutoComplete<T> addOpenChangeListener(ComponentEventListener<AutoCompleteOpenChangeEvent> listener) {
        super.addListener(AutoCompleteOpenChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public AutoComplete<T> addFocusListener(ComponentEventListener<AutoCompleteFocusEvent> listener) {
        super.addListener(AutoCompleteFocusEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public AutoComplete<T> addSearchListener(ComponentEventListener<AutoCompleteSearchEvent> listener) {
        super.addListener(AutoCompleteSearchEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public AutoComplete<T> addSelectListener(ComponentEventListener<AutoCompleteSelectEvent> listener) {
        super.addListener(AutoCompleteSelectEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public AutoComplete<T> addClearListener(ComponentEventListener<AutoCompleteClearEvent> listener) {
        super.addListener(AutoCompleteClearEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public AutoComplete<T> addInputKeyDownListener(ComponentEventListener<AutoCompleteInputKeyDownEvent> listener) {
        super.addListener(AutoCompleteInputKeyDownEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public AutoComplete<T> addPopupScrollListener(ComponentEventListener<AutoCompletePopupScrollEvent> listener) {
        super.addListener(AutoCompletePopupScrollEvent.class, listener);
        return this;
    }


}