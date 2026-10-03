package com.muyun.vaadin.antd.form;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ReflectUtil;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.form.enums.FormLabelAlign;
import com.muyun.vaadin.antd.form.enums.FormLayout;
import com.muyun.vaadin.antd.form.enums.ValidateStatus;
import com.muyun.vaadin.antd.form.props.FormCol;
import com.muyun.vaadin.antd.input.Input;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.select.Select;
import com.muyun.vaadin.antd.treeselect.TreeSelect;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.shared.HasValidationProperties;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.shared.Registration;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import static com.muyun.vaadin.antd.common.Constants.*;
import static com.muyun.vaadin.antd.form.FormUtils.*;

/**
 * FormItem
 *
 * @author muyun
 **/
@JsModule("./antd/form/form-item.tsx")
@Tag("antd-form-item")
@Slf4j
@SuppressWarnings("java:S3740")
public class BaseFormItem<T, V> extends BaseAntdComponent<BaseFormItem<T, V>> implements
        HasValueAndElement<AbstractField.ComponentValueChangeEvent<BaseFormItem, V>, V>,
        HasValidationProperties {


    public BaseFormItem() {
        setHasLabel(false);
    }


    /**
     * 显示错误信息
     *
     * @param errorMessage
     */
    public void showErrorMessage(String errorMessage) {
        setHasFeedback(true);
        setValidateStatus(ValidateStatus.ERROR);
        setHelp(errorMessage);
    }


    /**
     * 隐藏错误信息
     */
    public void hideErrorMessage() {
        setHasFeedback(false);
        setValidateStatus(ValidateStatus.SUCCESS);
        setHelp("");
    }

    /**
     * 配合 label 属性使用，表示是否显示 label 后面的冒号
     **/
    public Boolean getColon() {
        return getState("colon", Boolean.class);
    }

    /**
     * 配合 label 属性使用，表示是否显示 label 后面的冒号
     *
     * @param colon 默认值：true
     **/
    public T setColon(Boolean colon) {
        setState("colon", colon);
        return (T) this;
    }

    /**
     * 设置依赖字段，说明见下
     **/
    public String getDependencies() {
        return getState("dependencies", String.class);
    }

    /**
     * 设置依赖字段，说明见下
     *
     * @param dependencies 默认值：-
     **/
    public T setDependencies(String dependencies) {
        setState("dependencies", dependencies);
        return (T) this;
    }

    /**
     * 设置如何将 event 的值转换成字段值
     **/
    public String getGetValueFromEvent() {
        return getState("getValueFromEvent", String.class);
    }

    /**
     * 设置如何将 event 的值转换成字段值
     *
     * @param getValueFromEvent 默认值：-
     **/
    public T setGetValueFromEvent(String getValueFromEvent) {
        setState("getValueFromEvent", getValueFromEvent);
        return (T) this;
    }

    /**
     * 为子元素添加额外的属性 (不建议通过 getValueProps 生成动态函数 prop，请直接将其传递给子组件)
     **/
    public String getGetValueProps() {
        return getState("getValueProps", String.class);
    }

    /**
     * 为子元素添加额外的属性 (不建议通过 getValueProps 生成动态函数 prop，请直接将其传递给子组件)
     *
     * @param getValueProps 默认值：-
     **/
    public T setGetValueProps(String getValueProps) {
        setState("getValueProps", getValueProps);
        return (T) this;
    }

    /**
     * 配合 validateStatus 属性使用，展示校验状态图标，建议只配合 Input 组件使用 此外，它还可以通过 Icons 属性获取反馈图标。
     **/
    public Boolean getHasFeedback() {
        return getState("hasFeedback", Boolean.class);
    }

    /**
     * 配合 validateStatus 属性使用，展示校验状态图标，建议只配合 Input 组件使用
     * 此外，它还可以通过 Icons 属性获取反馈图标。
     *
     * @param hasFeedback 默认值：false
     **/
    public T setHasFeedback(boolean hasFeedback) {
        List<Component> componentList = getChildren().toList();
        //
        if (hasFeedback) {
            for (Component component : componentList) {
                if (component instanceof Input input) {
                    input.setStatus(InputStatus.ERROR);
                } else if (component instanceof InputNumber inputNumber) {
                    inputNumber.setStatus(InputStatus.ERROR);
                } else if (component instanceof Select<?> select) {
                    select.setStatus(InputStatus.ERROR);
                } else if (component instanceof TreeSelect<?> treeSelect) {
                    treeSelect.setStatus(InputStatus.ERROR);
                }
                // 采用反射来兜底
                else if (hasSetStatusMethod(component)) {
                    callSetStatusMethod(component, InputStatus.ERROR);
                }
            }
        }
        // 清除错误标识
        else {
            for (Component component : componentList) {
                if (component instanceof Input input) {
                    input.setStatus(InputStatus.EMPTY);
                } else if (component instanceof InputNumber inputNumber) {
                    inputNumber.setStatus(InputStatus.EMPTY);
                } else if (component instanceof Select<?> select) {
                    select.setStatus(InputStatus.EMPTY);
                } else if (component instanceof TreeSelect<?> treeSelect) {
                    treeSelect.setStatus(InputStatus.EMPTY);
                }
                // 采用反射来兜底
                else if (hasSetStatusMethod(component)) {
                    callSetStatusMethod(component, InputStatus.EMPTY);
                }
            }
        }
        return (T) this;
    }


    /**
     * @param component
     * @return
     */
    private boolean hasSetStatusMethod(Component component) {
        try {
            Method setStatusMethod = ReflectUtil.getMethodOfObj(component, "setStatus");
            return setStatusMethod != null;
        } catch (Exception exp) {
            return false;
        }
    }

    /**
     * @param component
     * @return
     */
    private Object callSetStatusMethod(Component component, Object... args) {
        try {
            Method setStatusMethod = ReflectUtil.getMethodOfObj(component, "setStatus");
            //  调用 childComponent的 setStatus
            return ReflectUtil.invoke(component, setStatusMethod, args);
        } catch (Exception exp) {
            log.debug("callSetStatusMethod 调用反射失败, 错误信息:{}", exp.getMessage());
            return null;
        }
    }


    /**
     * 是否隐藏字段（依然会收集和校验字段）
     **/
    public Boolean getHidden() {
        return getState("hidden", Boolean.class);
    }

    /**
     * 是否隐藏字段（依然会收集和校验字段）
     *
     * @param hidden 默认值：false
     **/
    public T setHidden(Boolean hidden) {
        setState("hidden", hidden);
        return (T) this;
    }

    /**
     * 设置子元素 label htmlFor 属性
     **/
    public String getHtmlFor() {
        return getState("htmlFor", String.class);
    }

    /**
     * 设置子元素 label htmlFor 属性
     *
     * @param htmlFor 默认值：-
     **/
    public T setHtmlFor(String htmlFor) {
        setState("htmlFor", htmlFor);
        return (T) this;
    }

    /**
     * 设置子元素默认值，如果与 Form 的 initialValues 冲突则以 Form 为准
     **/
    public V getInitialValue() {
        return (V) getState("initialValue", Object.class);
    }

    /**
     * 设置子元素默认值，如果与 Form 的 initialValues 冲突则以 Form 为准
     *
     * @param initialValue 默认值：-
     **/
    public T setInitialValue(V initialValue) {
        setState("initialValue", initialValue);
        return (T) this;
    }

    /**
     * 标签文本对齐方式
     **/
    public FormLabelAlign getLabelAlign() {
        return getState("labelAlign", FormLabelAlign.class);
    }

    /**
     * 标签文本对齐方式
     *
     * @param labelAlign 默认值：right
     **/
    public T setLabelAlign(FormLabelAlign labelAlign) {
        setState("labelAlign", labelAlign);
        return (T) this;
    }

    /**
     * label 标签布局，同 <Col> 组件，设置 span offset 值，如 {span: 3, offset: 12} 或 sm: {span: 3, offset: 12}。你可以通过 Form 的 labelCol
     * 进行统一设置，不会作用于嵌套 Item。当和 Form 同时设置时，以 Item 为准
     **/
    public FormCol getLabelCol() {
        try {
            return getState("labelCol", FormCol.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * label 标签布局，同 <Col> 组件，设置 span offset 值，如 {span: 3, offset: 12} 或 sm: {span: 3, offset: 12}。你可以通过 Form 的 labelCol
     * 进行统一设置，不会作用于嵌套 Item。当和 Form 同时设置时，以 Item 为准
     *
     * @param labelCol 默认值：-
     **/
    public T setLabelCol(FormCol labelCol) {
        setState("labelCol", labelCol);
        return (T) this;
    }

    /**
     * 默认验证字段的信息，查看详情
     **/
    public String getMessageVariables() {
        return getState("messageVariables", String.class);
    }

    /**
     * 默认验证字段的信息，查看详情
     *
     * @param messageVariables 默认值：-
     **/
    public T setMessageVariables(String messageVariables) {
        setState("messageVariables", messageVariables);
        return (T) this;
    }

    /**
     * 字段名，支持数组
     **/
    public String getName() {
        return getState(STATE_NAME, String.class);
    }

    /**
     * 字段名，支持数组
     *
     * @param name 默认值：-
     **/
    public T setName(String name) {
        setState(STATE_NAME, name);
        return (T) this;
    }

    /**
     * 组件获取值后进行转换，再放入 Form 中。不支持异步
     **/
    public String getNormalize() {
        return getState("normalize", String.class);
    }

    /**
     * 组件获取值后进行转换，再放入 Form 中。不支持异步
     *
     * @param normalize 默认值：-
     **/
    public T setNormalize(String normalize) {
        setState("normalize", normalize);
        return (T) this;
    }

    /**
     * 为 true 时不带样式，作为纯字段控件使用。当自身没有 validateStatus 而父元素存在有 validateStatus 的 Form.Item 会继承父元素的 validateStatus
     **/
    public Boolean getNoStyle() {
        return getState("noStyle", Boolean.class);
    }

    /**
     * 为 true 时不带样式，作为纯字段控件使用。当自身没有 validateStatus 而父元素存在有 validateStatus 的 Form.Item 会继承父元素的 validateStatus
     *
     * @param noStyle 默认值：false
     **/
    public T setNoStyle(Boolean noStyle) {
        setState("noStyle", noStyle);
        return (T) this;
    }

    /**
     * 当字段被删除时保留字段值
     **/
    public Boolean getPreserve() {
        return getState("preserve", Boolean.class);
    }

    /**
     * 当字段被删除时保留字段值
     *
     * @param preserve 默认值：true
     **/
    public T setPreserve(Boolean preserve) {
        setState("preserve", preserve);
        return (T) this;
    }

    /**
     * 必填样式设置。如不设置，则会根据校验规则自动生成
     **/
    public Boolean getRequired() {
        return getState("required", Boolean.class);
    }

    /**
     * 必填样式设置。如不设置，则会根据校验规则自动生成
     *
     * @param required 默认值：false
     **/
    public T setRequired(Boolean required) {
        setState("required", required);
        return (T) this;
    }

    /**
     * 校验规则，设置字段的校验逻辑。点击此处查看示例
     **/
    public String getRules() {
        return getState("rules", String.class);
    }


    /**
     * 自定义字段更新逻辑，说明见下
     **/
    public Boolean getShouldUpdate() {
        return getState("shouldUpdate", Boolean.class);
    }

    /**
     * 自定义字段更新逻辑，说明见下
     *
     * @param shouldUpdate 默认值：false
     **/
    public T setShouldUpdate(Boolean shouldUpdate) {
        setState("shouldUpdate", shouldUpdate);
        return (T) this;
    }

    /**
     * 设置收集字段值变更的时机。点击此处查看示例
     **/
    public String getTrigger() {
        return getState(STATE_TRIGGER, String.class);
    }

    /**
     * 设置收集字段值变更的时机。点击此处查看示例
     *
     * @param trigger 默认值：onChange
     **/
    public T setTrigger(String trigger) {
        setState(STATE_TRIGGER, trigger);
        return (T) this;
    }

    /**
     * 当某一规则校验不通过时，是否停止剩下的规则的校验。设置 parallel 时会并行校验
     **/
    public Boolean getValidateFirst() {
        return getState("validateFirst", Boolean.class);
    }

    /**
     * 当某一规则校验不通过时，是否停止剩下的规则的校验。设置 parallel 时会并行校验
     *
     * @param validateFirst 默认值：false
     **/
    public T setValidateFirst(Boolean validateFirst) {
        setState("validateFirst", validateFirst);
        return (T) this;
    }

    /**
     * 设置防抖，延迟毫秒数后进行校验
     **/
    public Double getValidateDebounce() {
        return getState("validateDebounce", Double.class);
    }

    /**
     * 设置防抖，延迟毫秒数后进行校验
     *
     * @param validateDebounce 默认值：-
     **/
    public T setValidateDebounce(Number validateDebounce) {
        setState("validateDebounce", validateDebounce);
        return (T) this;
    }

    /**
     * 校验状态，如不设置，则会根据校验规则自动生成，可选：'success' 'warning' 'error' 'validating'
     **/
    public ValidateStatus getValidateStatus() {
        return getState("validateStatus", ValidateStatus.class);
    }

    /**
     * 校验状态，如不设置，则会根据校验规则自动生成，可选：'success' 'warning' 'error' 'validating'
     *
     * @param validateStatus 默认值：-
     **/
    public T setValidateStatus(ValidateStatus validateStatus) {
        setState("validateStatus", validateStatus);
        return (T) this;
    }

    /**
     * 设置字段校验的时机
     **/
    public String getValidateTrigger() {
        return getState("validateTrigger", String.class);
    }

    /**
     * 设置字段校验的时机
     *
     * @param validateTrigger 默认值：onChange
     **/
    public T setValidateTrigger(String validateTrigger) {
        setState("validateTrigger", validateTrigger);
        return (T) this;
    }

    /**
     * 子节点的值的属性。注意：Switch、Checkbox 的 valuePropName 应该是 checked，否则无法获取这个两个组件的值。该属性为 getValueProps 的封装，自定义 getValueProps
     * 后会失效
     **/
    public String getValuePropName() {
        return getState("valuePropName", String.class);
    }

    /**
     * 子节点的值的属性。注意：Switch、Checkbox 的 valuePropName 应该是 checked，否则无法获取这个两个组件的值。该属性为 getValueProps 的封装，自定义 getValueProps
     * 后会失效
     *
     * @param valuePropName 默认值：value
     **/
    public T setValuePropName(String valuePropName) {
        setState("valuePropName", valuePropName);
        return (T) this;
    }

    /**
     * 需要为输入控件设置布局样式时，使用该属性，用法同 labelCol。你可以通过 Form 的 wrapperCol 进行统一设置，不会作用于嵌套 Item。当和 Form 同时设置时，以 Item 为准
     **/
    public FormCol getWrapperCol() {
        try {
            return getState("wrapperCol", FormCol.class);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 需要为输入控件设置布局样式时，使用该属性，用法同 labelCol。你可以通过 Form 的 wrapperCol 进行统一设置，不会作用于嵌套 Item。当和 Form 同时设置时，以 Item 为准
     *
     * @param wrapperCol 默认值：-
     **/
    public T setWrapperCol(FormCol wrapperCol) {
        setState("wrapperCol", wrapperCol);
        return (T) this;
    }

    /**
     * 表单项布局
     **/
    public FormLayout getLayout() {
        try {
            return getState(STATE_LAYOUT, FormLayout.class);
        } catch (Exception exp) {
            return null;
        }
    }

    /**
     * 表单项布局
     *
     * @param layout 默认值：-
     **/
    public T setLayout(FormLayout layout) {
        setState(STATE_LAYOUT, layout);
        return (T) this;
    }


    /**
     * 添加子元素
     *
     * @param children
     */
    public T add(Component... children) {
        Objects.requireNonNull(children, "Children must not be null");
        Element contentWrapper = getContentElement("itemContentWrapper");
        for (Component child : children) {
            contentWrapper.appendChild(child.getElement());
        }
        return (T) this;
    }

    /**
     * @return
     */
    @Override
    public Stream<Component> getChildren() {
        Element contentWrapper = getContentElement("itemContentWrapper");
        Stream.Builder<Component> childComponents = Stream.builder();
        contentWrapper.getChildren().forEach(childElement -> ComponentUtil
                .findComponents(childElement, childComponents::add));
        return childComponents.build();
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private T setHasExtra(boolean hasExtra) {
        setState("hasExtra", hasExtra);
        return (T) this;
    }

    /**
     *
     **/
    public String getExtra() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public T setExtra(String extraText) {
        setHasExtra(true);
        Element extraWrapper = getContentElement("extraWrapper");
        extraWrapper.setText(extraText);
        return (T) this;
    }

    /**
     *
     **/
    public T setExtra(Component extra) {
        Element extraWrapper = getContentElement("extraWrapper");
        if (extra == null) {
            setHasExtra(false);
            extraWrapper.removeAllChildren();
        } else {
            setHasExtra(true);
            extraWrapper.removeAllChildren();
            extraWrapper.appendChild(extra.getElement());
        }
        return (T) this;
    }


    /**
     *
     **/
    public String getHelp() {
        throw new UnsupportedOperationException();
    }

    /**
     * todo #setHelp() 实现接受 Component 参数
     **/
    public T setHelp(String helpText) {
        setState("help", helpText);
        return (T) this;
    }


    /**
     *
     **/
    private T setHasLabel(boolean hasLabel) {
        setState("hasLabel", hasLabel);
        return (T) this;
    }

    /**
     *
     **/
    public String getLabel() {
        throw new UnsupportedOperationException();
    }

    /**
     * todo 待完善. 实现完整的reactNode
     **/
    public T setLabel(String labelText) {
        setState("label", labelText);
        return (T) this;
    }


    /**
     *
     **/
    private T setHasTooltip(boolean hasTooltip) {
        setState("hasTooltip", hasTooltip);
        return (T) this;
    }

    /**
     *
     **/
    public String getTooltip() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public T setTooltip(String tooltipText) {
        setHasTooltip(true);
        Element tooltipWrapper = getContentElement("tooltipWrapper");
        tooltipWrapper.setText(tooltipText);
        return (T) this;
    }

    /**
     *
     **/
    public T setTooltip(Component tooltip) {
        Element tooltipWrapper = getContentElement("tooltipWrapper");
        if (tooltip == null) {
            setHasTooltip(false);
            tooltipWrapper.removeAllChildren();
        } else {
            setHasTooltip(true);
            tooltipWrapper.removeAllChildren();
            tooltipWrapper.appendChild(tooltip.getElement());
        }
        return (T) this;
    }


    @Override
    public BaseFormItem<T, V> setReactStyle(ReactStyle reactStyle) {
        super.setReactStyle(reactStyle);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


    // *****************************************************************************************************************
    // ********************************************** HasValue接口 相关 **************************************************
    // *****************************************************************************************************************

    @SuppressWarnings("java:S3740")
    @Override
    public void setValue(V value) {
        checkChildren();
        List<Component> componentList = getChildren().toList();
        Component component = componentList.get(0);
        //采用反射, 调用 setValue 方法。antd组件基本都存在 setValue 方法
        if (hasSetValueMethod(component)) {
            callSetValueMethod(component, value);
        }


    }


    @Override
    @SuppressWarnings("java:S3740")
    public V getValue() {
        // 检查子元素数量
        checkChildren();
        //
        List<Component> childrenComponents = getChildren().toList();
        Component component = childrenComponents.get(0);
        //
        //采用反射, 调用 getValue 方法。antd组件基本都存在 getValue 方法
        if (hasGetValueMethod(component)) {
            return (V) callGetValueMethod(component);

        } else {
            // todo 返回值类型 V，不同类型区分
            return (V) "";
        }
    }

    @Override
    public void setRequiredIndicatorVisible(boolean requiredIndicatorVisible) {
        HasValueAndElement.super.setRequiredIndicatorVisible(requiredIndicatorVisible);
    }

    @Override
    public boolean isRequiredIndicatorVisible() {
        return HasValueAndElement.super.isRequiredIndicatorVisible();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        HasValueAndElement.super.setReadOnly(readOnly);
    }

    @Override
    public boolean isReadOnly() {
        return HasValueAndElement.super.isReadOnly();
    }

    @Override
    public Registration addValueChangeListener(ValueChangeListener<? super AbstractField.ComponentValueChangeEvent<BaseFormItem, V>> listener) {
        return null;
    }


    /**
     * 检查子元素, 如果子元素数量大于1，或者0个，则抛出异常
     */
    public void checkChildren() {
        List<Component> componentList = getChildren().toList();
        if (CollUtil.isEmpty(componentList)) {
            throw new IllegalStateException("formItem中没有子元素");
        }
        if (CollUtil.size(componentList) > 1) {
            throw new IllegalStateException("formItem的子元素仅能有1个，当前数量:" + CollUtil.size(componentList));
        }
    }


    // *****************************************************************************************************************
    // ******************************************** HasValidationProperties 接口相关 *************************************
    // *****************************************************************************************************************


    @Override
    public void setErrorMessage(String errorMessage) {
        HasValidationProperties.super.setErrorMessage(errorMessage);
        showErrorMessage(errorMessage);
    }

    @Override
    public void setInvalid(boolean invalid) {
        HasValidationProperties.super.setInvalid(invalid);
        if (!invalid) {
            hideErrorMessage();
        }

    }


}