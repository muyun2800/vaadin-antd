package com.muyun.vaadin.antd.inputnumber;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.inputnumber.event.InputNumberChangeEvent;
import com.muyun.vaadin.antd.inputnumber.event.InputNumberPressEnterEvent;
import com.muyun.vaadin.antd.inputnumber.event.InputNumberStepEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * InputNumber
 *
 * @author muyun
 **/

@JsModule("./antd/inputnumber/input-number.tsx")
@Tag("antd-input-number")
public class InputNumber<T extends Number> extends BaseAntdComponent<InputNumber<T>> {

    public static final String DEFAULT_FORMATTER_SCRIPT_1 = """
            (value) => {
                return new Intl.NumberFormat().format(value);
            }
            """;

    public static final String DEFAULT_PARSER_SCRIPT_1 = """
            (value) => {
                const newValue = value.replace(
                    new RegExp(`(,*)`, 'g'),
                    '',
                )
                return newValue;
            }
                """;


    private final Class<T> valueType;


    public InputNumber(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 监听 value 改变
        addStateChangeListener(STATE_VALUE, String.class, p -> {
        });
    }


    //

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
    public InputNumber<T> setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }

    /**
     * 是否在失去焦点时，触发 onChange 事件（例如值超出范围时，重新限制回范围并触发事件）
     **/
    public Boolean getChangeOnBlur() {
        return getState("changeOnBlur", Boolean.class);
    }

    /**
     * 是否在失去焦点时，触发 onChange 事件（例如值超出范围时，重新限制回范围并触发事件）
     *
     * @param changeOnBlur 默认值：true
     **/
    public InputNumber<T> setChangeOnBlur(Boolean changeOnBlur) {
        setState("changeOnBlur", changeOnBlur);
        return this;
    }

    /**
     * 允许鼠标滚轮改变数值
     **/
    public Boolean getChangeOnWheel() {
        return getState("changeOnWheel", Boolean.class);
    }

    /**
     * 允许鼠标滚轮改变数值
     *
     * @param changeOnWheel 默认值：-
     **/
    public InputNumber<T> setChangeOnWheel(Boolean changeOnWheel) {
        setState("changeOnWheel", changeOnWheel);
        return this;
    }

    /**
     * 是否显示增减按钮，也可设置自定义箭头图标
     **/
    public Boolean getControls() {
        return getState("controls", Boolean.class);
    }

    /**
     * 是否显示增减按钮，也可设置自定义箭头图标
     *
     * @param controls 默认值：-
     **/
    public InputNumber<T> setControls(Boolean controls) {
        setState("controls", controls);
        return this;
    }

    /**
     * 小数点
     **/
    public String getDecimalSeparator() {
        return getState("decimalSeparator", String.class);
    }

    /**
     * 小数点
     *
     * @param decimalSeparator 默认值：-
     **/
    public InputNumber<T> setDecimalSeparator(String decimalSeparator) {
        setState("decimalSeparator", decimalSeparator);
        return this;
    }

    /**
     * 占位符
     **/
    public String getPlaceholder() {
        return getState(STATE_PLACEHOLDER, String.class);
    }

    /**
     * 占位符
     *
     * @param placeholder 默认值：-
     **/
    public InputNumber<T> setPlaceholder(String placeholder) {
        setState(STATE_PLACEHOLDER, placeholder);
        return this;
    }

    /**
     * 初始值
     **/
    public T getDefaultValue() {
        try {
            return (T) getState(STATE_DEFAULT_VALUE, Object.class);
        } catch (Exception e) {
            return null;
        }

    }

    /**
     * 初始值
     *
     * @param defaultValue 默认值：-
     **/
    public InputNumber<T> setDefaultValue(T defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }

    /**
     * 禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 禁用
     *
     * @param disabled 默认值：false
     **/
    public InputNumber<T> setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 是否启用键盘快捷行为
     **/
    public Boolean getKeyboard() {
        return getState("keyboard", Boolean.class);
    }

    /**
     * 是否启用键盘快捷行为
     *
     * @param keyboard 默认值：true
     **/
    public InputNumber<T> setKeyboard(Boolean keyboard) {
        setState("keyboard", keyboard);
        return this;
    }

    /**
     * 最大值
     **/
    public T getMax() {
        return (T) getState("max", Object.class);
    }

    /**
     * 最大值
     *
     * @param max 默认值：Double.MAX_SAFE_INTEGER
     **/
    public InputNumber<T> setMax(T max) {
        setState("max", max);
        return this;
    }

    /**
     * 最小值
     **/
    public T getMin() {
        return (T) getState("min", Object.class);
    }

    /**
     * 最小值
     *
     * @param min 默认值：Double.MIN_SAFE_INTEGER
     **/
    public InputNumber<T> setMin(T min) {
        setState("min", min);
        return this;
    }


    /**
     * 数值精度，配置 formatter 时会以 formatter 为准
     **/
    public Integer getPrecision() {
        return getState("precision", Integer.class);
    }

    /**
     * 数值精度，配置 formatter 时会以 formatter 为准
     *
     * @param precision 默认值：-
     **/
    public InputNumber<T> setPrecision(Integer precision) {
        setState("precision", precision);
        return this;
    }

    /**
     * 只读
     **/
    public Boolean getReadOnly() {
        return getState(STATE_READ_ONLY, Boolean.class);
    }

    /**
     * 只读
     *
     * @param readOnly 默认值：false
     **/
    public InputNumber<T> setReadOnly(Boolean readOnly) {
        setState(STATE_READ_ONLY, readOnly);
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
    public InputNumber<T> setStatus(InputStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }

    /**
     * 输入框大小
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 输入框大小
     *
     * @param size 默认值：-
     **/
    public InputNumber<T> setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 每次改变步数，可以为小数
     **/
    public Double getStep() {
        return getState("step", Double.class);
    }

    /**
     * 每次改变步数，可以为小数
     *
     * @param step 默认值：1
     **/
    public InputNumber<T> setStep(Double step) {
        setState("step", step);
        return this;
    }

    /**
     * 字符值模式，开启后支持高精度小数。同时 onChange 将返回 string 类型
     **/
    public Boolean getStringMode() {
        return getState("stringMode", Boolean.class);
    }

    /**
     * 字符值模式，开启后支持高精度小数。同时 onChange 将返回 string 类型
     *
     * @param stringMode 默认值：false
     **/
    public InputNumber<T> setStringMode(Boolean stringMode) {
        setState("stringMode", stringMode);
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
    public InputNumber<T> setVariant(Variant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }


    /**
     * 指定输入框展示值的格式
     **/
    public Boolean getFormatter() {
        return getState("formatter", Boolean.class);
    }

    /**
     * 指定输入框展示值的格式
     *
     * @param formatterScript
     * @return
     */
    public InputNumber<T> setFormatterScript(String formatterScript) {
        setState("formatterScript", formatterScript);
        return this;
    }


    /**
     * 指定从 formatter 里转换回数字的方式，和 formatter 搭配使用
     **/
    public Double getParser() {
        return getState("parser", Double.class);
    }

    /**
     * 指定从 formatter 里转换回数字的方式，和 formatter 搭配使用
     *
     * @param parserScript
     * @return
     */
    public InputNumber<T> setParserScript(String parserScript) {
        setState("parserScript", parserScript);
        return this;
    }


    /**
     *
     **/
    public T getValue() {
        // todo 待完善 BigDecimal 与js交换时可能会丢失精度，待处理
        return getState(STATE_VALUE, valueType);
    }


    public InputNumber<T> setValue(T value) {
        setState(STATE_VALUE, value);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // ****************************************** ReactNode: AddonBefore ************************************************

    private InputNumber<T> setHasAddonBefore(boolean hasAddonBefore) {
        setState("hasAddonBefore", hasAddonBefore);
        return this;
    }

    public String getAddonBefore() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置前置标签文本
     *
     * @param addonBeforeText
     */
    public InputNumber<T> setAddonBefore(String addonBeforeText) {
        setHasAddonBefore(true);
        Element addonBeforeWrapper = getContentElement("addonBeforeWrapper");
        addonBeforeWrapper.setText(addonBeforeText);
        return this;
    }

    /**
     * 设置前置标签
     *
     * @param addonBefore
     */
    public InputNumber<T> setAddonBefore(Component addonBefore) {
        Element addonBeforeWrapper = getContentElement("addonBeforeWrapper");
        if (addonBefore == null) {
            setHasAddonBefore(false);
            addonBeforeWrapper.removeAllChildren();
        } else {
            setHasAddonBefore(true);
            addonBeforeWrapper.removeAllChildren();
            addonBeforeWrapper.appendChild(addonBefore.getElement());
        }
        return this;
    }


    // ****************************************** ReactNode: AddonAfter ************************************************


    private InputNumber<T> setHasAddonAfter(boolean hasAddonAfter) {
        setState("hasAddonAfter", hasAddonAfter);
        return this;
    }

    /**
     * 带标签的 input，设置后置标签
     **/
    public String getAddonAfter() {
        throw new UnsupportedOperationException();
    }

    /**
     * 带标签的 input，设置后置标签
     *
     * @param addonAfterText 默认值：-
     **/
    public InputNumber<T> setAddonAfter(String addonAfterText) {
        setHasAddonAfter(true);
        Element addonAfterWrapper = getContentElement("addonAfterWrapper");
        addonAfterWrapper.setText(addonAfterText);
        return this;
    }

    /**
     * 带标签的 input，设置后置标签
     *
     * @param addonAfter 默认值：-
     **/
    public InputNumber<T> setAddonAfter(Component addonAfter) {
        Element addonAfterWrapper = getContentElement("addonAfterWrapper");
        if (addonAfter == null) {
            setHasAddonAfter(false);
            addonAfterWrapper.removeAllChildren();
        } else {
            setHasAddonAfter(true);
            addonAfterWrapper.removeAllChildren();
            addonAfterWrapper.appendChild(addonAfter.getElement());
        }
        return this;
    }

    // ****************************************** ReactNode: prefix ****************************************************

    private InputNumber<T> setHasPrefix(boolean hasPrefix) {
        setState("hasPrefix", hasPrefix);
        return this;
    }

    /**
     * 带有前缀图标的 input
     **/
    public String getPrefix() {
        throw new UnsupportedOperationException();
    }

    public InputNumber<T> setPrefix(String prefixText) {
        setHasPrefix(true);
        Element prefixWrapper = getContentElement("prefixWrapper");
        prefixWrapper.setText(prefixText);
        return this;
    }

    /**
     * @param prefix
     */
    public InputNumber<T> setPrefix(Component prefix) {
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


    // ****************************************** ReactNode: suffix ****************************************************

//    private InputNumber<T> setHasSuffix(boolean hasSuffix) {
//        setState("hasSuffix", hasSuffix);
//        return this;
//    }

    /**
     * 带有后缀图标的 input
     **/
    public String getSuffix() {
        throw new UnsupportedOperationException();
    }

    public InputNumber<T> setSuffix(String suffixText) {
        // setHasSuffix(true);
        Element suffixWrapper = getContentElement("suffixWrapper");
        suffixWrapper.setText(suffixText);
        return this;
    }

    /**
     * 带有后缀图标的 input
     *
     * @param suffix 默认值：-
     **/
    public InputNumber<T> setSuffix(Component suffix) {
        Element suffixWrapper = getContentElement("suffixWrapper");
        // setHasSuffix(true);
        suffixWrapper.removeAllChildren();
        suffixWrapper.appendChild(suffix.getElement());
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public InputNumber<T> addChangeListener(ComponentEventListener<InputNumberChangeEvent> listener) {
        super.addListener(InputNumberChangeEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public InputNumber<T> addPressEnterListener(ComponentEventListener<InputNumberPressEnterEvent> listener) {
        super.addListener(InputNumberPressEnterEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public InputNumber<T> addSteptListener(ComponentEventListener<InputNumberStepEvent> listener) {
        super.addListener(InputNumberStepEvent.class, listener);
        return this;
    }


}