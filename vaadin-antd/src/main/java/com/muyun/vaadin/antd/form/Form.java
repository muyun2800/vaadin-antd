package com.muyun.vaadin.antd.form;

import cn.hutool.core.collection.CollUtil;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.form.enums.FormLabelAlign;
import com.muyun.vaadin.antd.form.enums.FormLayout;
import com.muyun.vaadin.antd.form.event.FormFinishEvent;
import com.muyun.vaadin.antd.form.event.FormFinishFailedEvent;
import com.muyun.vaadin.antd.form.props.FormCol;
import com.muyun.vaadin.antd.input.Input;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;
import lombok.extern.slf4j.Slf4j;

import java.util.*;

import static com.muyun.vaadin.antd.common.Constants.*;
import static com.muyun.vaadin.antd.form.FormUtils.*;

/**
 * Form
 *
 * @author muyun
 **/
@JsModule("./antd/form/form.tsx")
@Tag("antd-form")
@Slf4j
public class Form extends BaseAntdComponent<Form> {


    public Form() {
        // nop
    }


    /**
     * 配置 Form.Item 的 colon 的默认值。表示是否显示 label 后面的冒号 (只有在属性 layout 为 horizontal 时有效)
     **/
    public Boolean getColon() {
        return getState("colon", Boolean.class);
    }

    /**
     * 配置 Form.Item 的 colon 的默认值。表示是否显示 label 后面的冒号 (只有在属性 layout 为 horizontal 时有效)
     *
     * @param colon 默认值：true
     **/
    public Form setColon(Boolean colon) {
        setState("colon", colon);
        return this;
    }

    /**
     * 设置表单组件禁用，仅对 antd 组件有效
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 设置表单组件禁用，仅对 antd 组件有效
     *
     * @param disabled 默认值：false
     **/
    public Form setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }

    /**
     * 设置 Form 渲染元素，为 false 则不创建 DOM 节点
     **/
    public String getComponent() {
        return getState("component", String.class);
    }

    /**
     * 设置 Form 渲染元素，为 false 则不创建 DOM 节点
     *
     * @param component 默认值：form
     **/
    public Form setComponent(String component) {
        setState("component", component);
        return this;
    }

    /**
     * 通过状态管理（如 redux）控制表单字段，如非强需求不推荐使用。查看示例
     **/
    public String getFields() {
        return getState("fields", String.class);
    }

    /**
     * 通过状态管理（如 redux）控制表单字段，如非强需求不推荐使用。查看示例
     *
     * @param fields 默认值：-
     **/
    public Form setFields(String fields) {
        setState("fields", fields);
        return this;
    }

    /**
     * 经 Form.useForm() 创建的 form 控制实例，不提供时会自动创建
     **/
    public String getForm() {
        return getState("form", String.class);
    }

    /**
     * 经 Form.useForm() 创建的 form 控制实例，不提供时会自动创建
     *
     * @param form 默认值：-
     **/
    public Form setForm(String form) {
        setState("form", form);
        return this;
    }

    /**
     * 当 Form.Item 有 hasFeedback 属性时可以自定义图标
     **/
    public String getFeedbackIcons() {
        return getState("feedbackIcons", String.class);
    }

    /**
     * 当 Form.Item 有 hasFeedback 属性时可以自定义图标
     *
     * @param feedbackIcons 默认值：-
     **/
    public Form setFeedbackIcons(String feedbackIcons) {
        setState("feedbackIcons", feedbackIcons);
        return this;
    }

    /**
     * 表单默认值，只有初始化以及重置时生效
     **/
    public String getInitialValues() {
        return getState("initialValues", String.class);
    }

    /**
     * 表单默认值，只有初始化以及重置时生效
     *
     * @param initialValues 默认值：-
     **/
    public Form setInitialValues(Map<String, Object> initialValues) {
        setState("initialValues", initialValues);
        return this;
    }

    /**
     * label 标签的文本对齐方式
     **/
    public FormLabelAlign getLabelAlign() {
        return getState("labelAlign", FormLabelAlign.class);
    }

    /**
     * label 标签的文本对齐方式
     *
     * @param labelAlign 默认值：right
     **/
    public Form setLabelAlign(FormLabelAlign labelAlign) {
        setState("labelAlign", labelAlign);
        return this;
    }

    /**
     * @param autoComplete 值为：on 或 off
     * @return
     */
    public Form setAutoComplete(String autoComplete) {
        setState("autoComplete", autoComplete);
        return this;
    }


    public String getAutoComplete() {
        try {
            return getState("autoComplete", String.class);
        } catch (Exception e) {
            return "off";
        }
    }


    /**
     * label 标签的文本换行方式
     **/
    public Boolean getLabelWrap() {
        return getState("labelWrap", Boolean.class);
    }

    /**
     * label 标签的文本换行方式
     *
     * @param labelWrap 默认值：false
     **/
    public Form setLabelWrap(Boolean labelWrap) {
        setState("labelWrap", labelWrap);
        return this;
    }

    /**
     * label 标签布局，同 <Col> 组件，设置 span offset 值，如 {span: 3, offset: 12} 或 sm: {span: 3, offset: 12}
     **/
    public FormCol getLabelCol() {
        try {
            return getState("labelCol", FormCol.class);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * label 标签布局，同 <Col> 组件，设置 span offset 值，如 {span: 3, offset: 12} 或 sm: {span: 3, offset: 12}
     *
     * @param labelCol 默认值：-
     **/
    public Form setLabelCol(FormCol labelCol) {
        setState("labelCol", labelCol);
        return this;
    }

    /**
     * 表单布局
     **/
    public FormLayout getLayout() {
        try {
            return getState(STATE_LAYOUT, FormLayout.class);
        } catch (Exception exp) {
            return null;
        }
    }

    /**
     * 表单布局
     *
     * @param layout 默认值：horizontal
     **/
    public Form setLayout(FormLayout layout) {
        setState(STATE_LAYOUT, layout);
        return this;
    }

    /**
     * 表单名称，会作为表单字段 id 前缀使用
     **/
    public String getName() {
        return getState(STATE_NAME, String.class);
    }

    /**
     * 表单名称，会作为表单字段 id 前缀使用
     *
     * @param name 默认值：-
     **/
    public Form setName(String name) {
        setState(STATE_NAME, name);
        return this;
    }

    /**
     * 当字段被删除时保留字段值。你可以通过 getFieldsValue(true) 来获取保留字段值
     **/
    public Boolean getPreserve() {
        return getState("preserve", Boolean.class);
    }

    /**
     * 当字段被删除时保留字段值。你可以通过 getFieldsValue(true) 来获取保留字段值
     *
     * @param preserve 默认值：true
     **/
    public Form setPreserve(Boolean preserve) {
        setState("preserve", preserve);
        return this;
    }

    /**
     * 必选样式，可以切换为必选或者可选展示样式。此为 Form 配置，Form.Item 无法单独配置
     **/
    public Boolean getRequiredMark() {
        return getState("requiredMark", Boolean.class);
    }

    /**
     * 必选样式，可以切换为必选或者可选展示样式。此为 Form 配置，Form.Item 无法单独配置
     *
     * @param requiredMark 默认值：true
     **/
    public Form setRequiredMark(Boolean requiredMark) {
        setState("requiredMark", requiredMark);
        return this;
    }

    /**
     * 提交失败自动滚动到第一个错误字段
     **/
    public Boolean getScrollToFirstError() {
        return getState("scrollToFirstError", Boolean.class);
    }

    /**
     * 提交失败自动滚动到第一个错误字段
     *
     * @param scrollToFirstError 默认值：false
     **/
    public Form setScrollToFirstError(Boolean scrollToFirstError) {
        setState("scrollToFirstError", scrollToFirstError);
        return this;
    }

    /**
     * 设置字段组件的尺寸（仅限 antd 组件）
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 设置字段组件的尺寸（仅限 antd 组件）
     *
     * @param size 默认值：-
     **/
    public Form setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 验证提示模板，说明见下
     **/
    public String getValidateMessages() {
        return getState("validateMessages", String.class);
    }

    /**
     * 验证提示模板，说明见下
     *
     * @param validateMessages 默认值：-
     **/
    public Form setValidateMessages(String validateMessages) {
        setState("validateMessages", validateMessages);
        return this;
    }

    /**
     * 统一设置字段触发验证的时机
     **/
    public String getValidateTrigger() {
        return getState("validateTrigger", String.class);
    }

    /**
     * 统一设置字段触发验证的时机
     *
     * @param validateTrigger 默认值：onChange
     **/
    public Form setValidateTrigger(String validateTrigger) {
        setState("validateTrigger", validateTrigger);
        return this;
    }

    /**
     * 表单内控件变体
     **/
    public Variant getVariant() {
        return getState(STATE_VARIANT, Variant.class);
    }

    /**
     * 表单内控件变体
     *
     * @param variant 默认值：outlined
     **/
    public Form setVariant(Variant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }

    /**
     * 需要为输入控件设置布局样式时，使用该属性，用法同 labelCol
     **/
    public FormCol getWrapperCol() {
        try {
            return getState("wrapperCol", FormCol.class);
        } catch (Exception e) {
            return null;
        }

    }

    /**
     * 需要为输入控件设置布局样式时，使用该属性，用法同 labelCol
     *
     * @param wrapperCol 默认值：-
     **/
    public Form setWrapperCol(FormCol wrapperCol) {
        setState("wrapperCol", wrapperCol);
        return this;
    }

    /**
     * 当表单被卸载时清空表单值
     **/
    public Boolean getClearOnDestroy() {
        return getState("clearOnDestroy", Boolean.class);
    }

    /**
     * 当表单被卸载时清空表单值
     *
     * @param clearOnDestroy 默认值：false
     **/
    public Form setClearOnDestroy(Boolean clearOnDestroy) {
        setState("clearOnDestroy", clearOnDestroy);
        return this;
    }


    private final List<Component> childrenComponentList = new ArrayList<>();

    /**
     * 添加子元素
     *
     * @param children
     */
    @SuppressWarnings("java:S3740")
    public void add(Component... children) {
        Objects.requireNonNull(children, "Children must not be null");
        //
        childrenComponentList.addAll(List.of(children));
        //
        Element contentWrapper = getContentElement("formContentWrapper");
        for (Component child : children) {
            contentWrapper.appendChild(child.getElement());
            // todo 处理 autoComplete, layout, labelCol, wrapperCol
            // 若子元素不是 FormItem 则跳过
            if (!(child instanceof BaseFormItem formItem)) {
                continue;
            }
            // labelCol
            if (this.getLabelCol() != null && formItem.getLabelCol() == null) {
                formItem.setLabelCol(this.getLabelCol());
            }
            // wrapperCol
            if (this.getWrapperCol() != null && formItem.getWrapperCol() == null) {
                formItem.setWrapperCol(this.getWrapperCol());
            }
            // layout
            if (this.getLayout() != null && formItem.getLayout() == null) {
                formItem.setLayout(this.getLayout());
            }
            // field处理
            formItem.checkChildren();
            List<Component> fieldComponentList = formItem.getChildren().toList();
            Component fieldComponent = fieldComponentList.get(0);
            if (fieldComponent instanceof Input input && this.getAutoComplete() != null && input.getAutocomplete() == null) {
                input.setAutoComplete(this.getAutoComplete());
                // todo PasswordInput
            }

        }

    }


    /**
     * 重置表单
     */
    public void reset() {
        resetFormChildren(childrenComponentList);
    }


    /**
     * 递归所有的子元素和和它们的子元素， 将这些元素的value设置为defaultValue
     *
     * @param children
     */
    @SuppressWarnings("java:S3740")
    private void resetFormChildren(Collection<Component> children) {
        if (CollUtil.isEmpty(children)) {
            return;
        }
        for (Component childComponent : children) {
            //采用反射, 调用 setValue +  getDefaultValue 方法。antd组件基本都存在 setValue + getDefaultValue 方法
            if (hasSetValueMethod(childComponent) && hasGetDefaultValueMethod(childComponent)) {
                Object defaultValue = callGetDefaultValueMethod(childComponent);
                callSetValueMethod(childComponent, defaultValue);
            }
            //  容器元素的处理, 比如 Div, BaseFormItem
            else {
                resetFormChildren(childComponent.getChildren().toList());
            }
        }
    }


    /**
     * 清空表单
     */
    public void clear() {
        clearFormChildren(childrenComponentList);
    }


    /**
     * 递归所有的子元素和和它们的子元素， 将这些元素的value设置为"", 0
     *
     * @param children
     */
    @SuppressWarnings("java:S3740")
    private void clearFormChildren(Collection<Component> children) {
        if (CollUtil.isEmpty(children)) {
            return;
        }
        for (Component childComponent : children) {
            // 采用反射, 调用 setValue方法。antd组件基本都存在 setValue方法
            if (hasSetValueMethod(childComponent)) {
                callSetValueMethod(childComponent, null);
            }
            //  容器元素的处理, 比如 Div, BaseFormItem
            else {
                clearFormChildren(childComponent.getChildren().toList());
            }
        }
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
    public Form addFinishListener(ComponentEventListener<FormFinishEvent> listener) {
        super.addListener(FormFinishEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Form addFinishFailedListener(ComponentEventListener<FormFinishFailedEvent> listener) {
        super.addListener(FormFinishFailedEvent.class, listener);
        return this;
    }


}