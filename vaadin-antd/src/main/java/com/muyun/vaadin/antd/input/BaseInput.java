package com.muyun.vaadin.antd.input;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.input.event.InputChangeEvent;
import com.muyun.vaadin.antd.input.event.InputClearEvent;
import com.muyun.vaadin.antd.input.event.InputPressEnterEvent;
import com.muyun.vaadin.antd.input.props.CountConfig;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.dom.Element;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Input
 *
 * @author muyun
 **/


@Slf4j
public class BaseInput<T extends BaseInput<T>> extends BaseAntdComponent<BaseInput<T>> {


    public BaseInput() {
        addStateChangeListener(STATE_VALUE, String.class, p -> {
        });
    }


    /**
     * placeholder
     **/
    public String getPlaceholder() {
        return getState(STATE_PLACEHOLDER, String.class);
    }

    public T setPlaceholder(String placeholder) {
        setState(STATE_PLACEHOLDER, placeholder);
        return (T) this;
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
     * @param allowClear 默认值：-
     **/
    public T setAllowClear(Boolean allowClear) {
        setState(STATE_ALLOW_CLEAR, allowClear);
        // 在服务端实现 allowClear功能
//        if (allowClear) {
//            Icon clearIcon = Icon.of(IconName.CLOSE_CIRCLE_OUTLINED);
//            setSuffix(clearIcon);
//            // 添加样式, 使用 ant-input-clear-icon 样式
//            clearIcon.addClassName("ant-input-clear-icon");
//            // 添加点击事件
//            clearIcon.addClickListener(event -> {
//                setValue("");
//                // 触发 clear事件
//                InputClearEvent clearEvent = new InputClearEvent(this, true);
//                fireEvent(clearEvent);
//            });
//        } else {
//            setSuffix(false);
//        }
        return (T) this;
    }


    /**
     * 字符计数配置
     **/
    public CountConfig getCount() {
        return getState("count", CountConfig.class);
    }

    /**
     * 字符计数配置
     *
     * @param count 默认值：-
     **/
    public T setCount(CountConfig count) {
        setState("count", count);
        return (T) this;
    }

    /**
     * 输入框默认内容
     **/
    public String getDefaultValue() {
        try {
            return getState(STATE_DEFAULT_VALUE, String.class);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * 输入框默认内容
     *
     * @param defaultValue 默认值：-
     **/
    public T setDefaultValue(String defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return (T) this;
    }

    /**
     * 是否禁用状态，默认为 false
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 是否禁用状态，默认为 false
     *
     * @param disabled 默认值：false
     **/
    public T setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return (T) this;
    }


//    public T setReactId(String reactId) {
//        setState("reactId", reactId);
//        return (T) this;
//    }


    /**
     * @param autoComplete
     */
    public T setAutoComplete(String autoComplete) {
        setState("autoComplete", autoComplete);
        return (T) this;
    }

    /**
     * todo 待完善
     */
    public String getAutocomplete() {
        try {
            return getState("autoComplete", String.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * 最大长度
     **/
    public Double getMaxLength() {
        return getState("maxLength", Double.class);
    }

    /**
     * 最大长度
     *
     * @param maxLength 默认值：-
     **/
    public T setMaxLength(Number maxLength) {
        setState("maxLength", maxLength);
        return (T) this;
    }

    /**
     * 是否展示字数
     **/
    public Boolean getShowCount() {
        return getState("showCount", Boolean.class);
    }

    /**
     * 是否展示字数
     *
     * @param showCount 默认值：false
     **/
    public T setShowCount(Boolean showCount) {
        setState("showCount", showCount);
        return (T) this;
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
    public T setStatus(InputStatus status) {
        setState(STATE_STATUS, status);
        return (T) this;
    }


    /**
     * 控件大小。注：标准表单内的输入框大小限制为 middle
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 控件大小。注：标准表单内的输入框大小限制为 middle
     *
     * @param size 默认值：-
     **/
    public T setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return (T) this;
    }

    /**
     * 声明 input 类型，同原生 input 标签的 type 属性，见：MDN(请直接使用 Input.TextArea 代替 type="textarea")
     **/
    public String getType() {
        return getState(STATE_TYPE, String.class);
    }

    /**
     * 声明 input 类型，同原生 input 标签的 type 属性，见：MDN(请直接使用 Input.TextArea 代替 type="textarea")
     *
     * @param type 默认值：text
     **/
    public T setType(String type) {
        setState(STATE_TYPE, type);
        return (T) this;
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
    public T setVariant(Variant variant) {
        setState(STATE_VARIANT, variant);
        return (T) this;
    }


    /**
     * 输入框内容
     **/
    public String getValue() {
        try {
            return getState(STATE_VALUE, String.class);
        } catch (Exception e) {
            return "";
        }
    }


    /**
     * 输入框内容
     *
     * @param value 默认值：-
     **/
    public T setValue(String value) {
        setState(STATE_VALUE, value);
        return (T) this;
    }


    /**
     * @return
     */
    public Boolean getReadOnly() {
        return getState(STATE_READ_ONLY, Boolean.class);
    }


    /**
     * @param readOnly
     * @return
     */
    public T setReadOnly(Boolean readOnly) {
        setState(STATE_READ_ONLY, readOnly);
        return (T) this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // ****************************************** ReactNode: AddonBefore ************************************************
    private static final String ADDON_BEFORE_WRAPPER = "addonBeforeWrapper";


    private void setHasAddonBefore(boolean hasAddonBefore) {
        setState("hasAddonBefore", hasAddonBefore);
    }


    public String getAddonBefore() {
        throw new UnsupportedOperationException();
    }


    /**
     * @param addonBeforeText
     * @return
     */
    public T setAddonBefore(String addonBeforeText) {
        setHasAddonBefore(true);
        Element addonBeforeWrapper = getContentElement(ADDON_BEFORE_WRAPPER);
        addonBeforeWrapper.setText(addonBeforeText);
        return (T) this;
    }


    /**
     * @param addonBefore
     */
    public T setAddonBefore(Component addonBefore) {
        setHasAddonBefore(true);
        Element addonBeforeWrapper = getContentElement(ADDON_BEFORE_WRAPPER);
        addonBeforeWrapper.removeAllChildren();
        addonBeforeWrapper.appendChild(addonBefore.getElement());
        return (T) this;
    }


    /**
     * 设置为false时，将移除addonBefore
     *
     * @param addonBeforeFlag
     * @return
     */
    public T setAddonBefore(boolean addonBeforeFlag) {
        if (!addonBeforeFlag) {
            setHasAddonBefore(false);
            Element addonBeforeWrapper = getContentElement(ADDON_BEFORE_WRAPPER);
            addonBeforeWrapper.removeAllChildren();
        }
        return (T) this;
    }


    // ****************************************** ReactNode: AddonAfter ************************************************
    private static final String ADDON_AFTER_WRAPPER = "addonAfterWrapper";


    private void setHasAddonAfter(boolean hasAddonAfter) {
        setState("hasAddonAfter", hasAddonAfter);
    }


    public String getAddonAfter() {
        throw new UnsupportedOperationException();
    }


    /**
     * @param addonAfterText
     * @return
     */
    public T setAddonAfter(String addonAfterText) {
        setHasAddonAfter(true);
        Element addonAfterWrapper = getContentElement(ADDON_AFTER_WRAPPER);
        addonAfterWrapper.setText(addonAfterText);
        return (T) this;
    }


    /**
     * @param addonAfter
     */
    public T setAddonAfter(Component addonAfter) {
        setHasAddonAfter(true);
        Element addonAfterWrapper = getContentElement(ADDON_AFTER_WRAPPER);
        addonAfterWrapper.removeAllChildren();
        addonAfterWrapper.appendChild(addonAfter.getElement());
        return (T) this;
    }


    /**
     * 设置为false时，将移除addonAfter
     *
     * @param addonAfterFlag
     * @return
     */
    public T setAddonAfter(boolean addonAfterFlag) {
        if (!addonAfterFlag) {
            setHasAddonAfter(false);
            Element addonAfterWrapper = getContentElement(ADDON_AFTER_WRAPPER);
            addonAfterWrapper.removeAllChildren();
        }
        return (T) this;
    }

    // ****************************************** ReactNode: Prefix ****************************************************

    private static final String PREFIX_WRAPPER = "prefixWrapper";

    private BaseInput<T> setHasPrefix(boolean hasPrefix) {
        setState("hasPrefix", hasPrefix);
        return (T) this;
    }

    /**
     * 带有前缀图标的 input
     **/
    public String getPrefix() {
        throw new UnsupportedOperationException();
    }

    /**
     * @param prefixText
     * @return
     */
    public T setPrefix(String prefixText) {
        setHasPrefix(true);
        Element prefixWrapper = getContentElement(PREFIX_WRAPPER);
        prefixWrapper.setText(prefixText);
        return (T) this;
    }


    /**
     * @param prefix
     */
    public T setPrefix(Component prefix) {
        setHasPrefix(true);
        Element prefixWrapper = getContentElement(PREFIX_WRAPPER);
        prefixWrapper.removeAllChildren();
        prefixWrapper.appendChild(prefix.getElement());
        return (T) this;
    }

    /**
     * 移除
     *
     * @param prefixFlag
     * @return
     */
    public T setPrefix(boolean prefixFlag) {
        if (!prefixFlag) {
            setHasPrefix(false);
            Element suffixWrapper = getContentElement(PREFIX_WRAPPER);
            suffixWrapper.removeAllChildren();
        }
        return (T) this;
    }


    // ****************************************** ReactNode: Suffix ****************************************************

    private static final String SUFFIX_WRAPPER = "suffixWrapper";


//    private void setHasSuffix(boolean hasSuffix) {
//        setState("hasSuffix", hasSuffix);
//    }


    public String getSuffix() {
        throw new UnsupportedOperationException();
    }


    /**
     * @param suffixText
     * @return
     */
    public T setSuffix(String suffixText) {
        // setHasSuffix(true);
        Element suffixWrapper = getContentElement(SUFFIX_WRAPPER);
        suffixWrapper.setText(suffixText);
        return (T) this;
    }


    /**
     * @param suffix
     */
    public T setSuffix(Component suffix) {
        //setHasSuffix(true);
        Element suffixWrapper = getContentElement(SUFFIX_WRAPPER);
        suffixWrapper.removeAllChildren();
        suffixWrapper.appendChild(suffix.getElement());
        return (T) this;
    }


//    /**
//     * 设置为false时，将移除suffix
//     *
//     * @param suffixFlag
//     * @return
//     */
//    public T setSuffix(boolean suffixFlag) {
//        if (!suffixFlag) {
//            setHasSuffix(false);
//            Element suffixWrapper = getContentElement(SUFFIX_WRAPPER);
//            suffixWrapper.removeAllChildren();
//        }
//        return (T) this;
//    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public T addChangeListener(ComponentEventListener<InputChangeEvent> listener) {
        super.addListener(InputChangeEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addPressEnterListener(ComponentEventListener<InputPressEnterEvent> listener) {
        super.addListener(InputPressEnterEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addClearListener(ComponentEventListener<InputClearEvent> listener) {
        super.addListener(InputClearEvent.class, listener);
        return (T) this;
    }


}