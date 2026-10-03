package com.muyun.vaadin.antd.radio;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.muyun.vaadin.antd.radio.enums.RadioGroupOptionType;
import com.muyun.vaadin.antd.radio.event.RadioChangeEvent;
import com.muyun.vaadin.antd.radio.props.RadioOption;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Collection;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * RadioGroup
 *
 * @author muyun
 **/
@JsModule("./antd/radio/radio-group.tsx")
@CssImport(value = "./antd/radio/radio-group.css")
@Tag("antd-radio-group")
public class RadioGroup<T> extends BaseAntdComponent<RadioGroup<T>> {

    private Class<T> valueType;

    public RadioGroup(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // setValue(value);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
    }

    /**
     * RadioButton 的风格样式，目前有描边和填色两种风格
     **/
    public String getButtonStyle() {
        return getState("buttonStyle", String.class);
    }

    /**
     * RadioButton 的风格样式，目前有描边和填色两种风格
     *
     * @param buttonStyle 默认值：outline
     **/
    public RadioGroup<T> setButtonStyle(String buttonStyle) {
        setState("buttonStyle", buttonStyle);
        return this;
    }


    /**
     * 禁选所有子单选器
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 禁选所有子单选器
     *
     * @param disabled 默认值：false
     **/
    public RadioGroup<T> setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }

    /**
     * RadioGroup 下所有 input[type="radio"] 的 name 属性。若未设置，则将回退到随机生成的名称
     **/
    public String getName() {
        return getState(STATE_NAME, String.class);
    }

    /**
     * RadioGroup 下所有 input[type="radio"] 的 name 属性。若未设置，则将回退到随机生成的名称
     *
     * @param name 默认值：-
     **/
    public RadioGroup<T> setName(String name) {
        setState(STATE_NAME, name);
        return this;
    }

    /**
     * 以配置形式设置子元素
     *
     * @param options 默认值：-
     **/
    public RadioGroup<T> setOptions(Collection<RadioOption<T>> options) {
        setState(STATE_OPTIONS, options);
        return this;
    }

    /**
     * 用于设置 Radio options 类型
     **/
    public RadioGroupOptionType getOptionType() {
        return getState("optionType", RadioGroupOptionType.class);
    }

    /**
     * 用于设置 Radio options 类型
     *
     * @param optionType 默认值：default
     **/
    public RadioGroup<T> setOptionType(RadioGroupOptionType optionType) {
        setState("optionType", optionType);
        return this;
    }

    /**
     * 大小，只对按钮样式生效
     **/
    public String getSize() {
        return getState(STATE_SIZE, String.class);
    }

    /**
     * 大小，只对按钮样式生效
     *
     * @param size 默认值：-
     **/
    public RadioGroup<T> setSize(String size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 获取默认值
     **/
    public String getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, String.class);
    }

    /**
     * 设置默认值
     *
     * @param defaultValue 默认值：-
     **/
    public RadioGroup<T> setDefaultValue(T defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 将 RadioGroup 宽度调整为其父宽度的选项
     **/
    public Boolean getBlock() {
        return getState(STATE_BLOCK, Boolean.class);
    }

    /**
     * 将 RadioGroup 宽度调整为其父宽度的选项
     *
     * @param block 默认值：false
     **/
    public RadioGroup<T> setBlock(Boolean block) {
        setState(STATE_BLOCK, block);
        return this;
    }


    /**
     * 自定义属性。 vertical |  horizontal。 默认值：horizontal
     **/
    public String getLayout() {
        return getState(STATE_LAYOUT, String.class);
    }

    /**
     * 自定义属性。 vertical |  horizontal。 默认值：horizontal
     **/
    public RadioGroup<T> setLayout(Layout layout) {
        // 如果是垂直布局，则添加样式 group-vertical
        if (Layout.VERTICAL == layout) {
            addClassName("group-vertical");
        } else {
            removeClassName("group-vertical");
        }
        return this;
    }


    /**
     * 用于设置当前选中的值
     **/
    public T getValue() {
        try {
            return (T) getState(STATE_VALUE, Object.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * 用于设置当前选中的值
     *
     * @param value 默认值：-
     **/
    public RadioGroup<T> setValue(T value) {
        setState(STATE_VALUE, value);
        return this;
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
    public RadioGroup<T> addChangeListener(ComponentEventListener<RadioChangeEvent> listener) {
        super.addListener(RadioChangeEvent.class, listener);
        return this;
    }


}