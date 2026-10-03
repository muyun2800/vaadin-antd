package com.muyun.vaadin.antd.common;

import com.fasterxml.jackson.core.type.TypeReference;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.internal.JsonUtils;
import com.vaadin.flow.shared.Registration;
import elemental.json.JsonValue;

/**
 * AntComponent
 *
 * @author muyun
 **/
public class BaseAntdComponent<T extends BaseAntdComponent<T>> extends ExtReactAdapterComponent {

    /**
     * 类名
     **/
    public String getReactClassName() {
        return getState("reactClassName", String.class);
    }

    /**
     * 类名
     *
     * @param reactClassName 默认值：-
     **/
    @SuppressWarnings("unchecked")
    public T setReactClassName(String reactClassName) {
        setState("reactClassName", reactClassName);

        return (T) this;
    }

    /**
     * 样式
     **/
    public ReactStyle getReactStyle() {
        return getState("reactStyle", ReactStyle.class);
    }

    /**
     * 样式
     *
     * @param reactStyle 默认值：-
     **/
    @SuppressWarnings("unchecked")
    public T setReactStyle(ReactStyle reactStyle) {
        setState("reactStyle", reactStyle);
        return (T) this;
    }

    /**
     * @return
     * @description 不推荐使用，请使用 setReactStyle
     * @deprecated 从 1.0 版本开始不推荐使用。 这个方法用于设置外层WC容器的样式，设置组件的样式请使用 {@link #setReactStyle(ReactStyle)} 方法。
     */
    @Deprecated(since = "1.0", forRemoval = false)
    @Override
    @SuppressWarnings("java:S1133")
    public Style getStyle() {
        return getElement().getStyle();
    }


    @Override
    protected Element getContentElement(String name) {
        return super.getContentElement(name);
    }


    @Override
    protected <T extends ComponentEvent<?>> Registration addListener(Class<T> eventType, ComponentEventListener<T> listener) {
        return super.addListener(eventType, listener);
    }


    /**
     * Converts JsonValue into Java object of given type.
     *
     * @param jsonValue JSON value to convert, not {@code null}
     * @param typeClass type class of converted object instance
     * @param <T>       type of result instance
     * @return converted object instance
     */

    protected static <T> T readFromJson(JsonValue jsonValue,
                                        Class<T> typeClass) {
        if (jsonValue.toNative() == null) {
            return null;
        }
        return JsonUtils.readValue(jsonValue, typeClass);
    }

    /**
     * Converts JsonValue into Java object of given type.
     *
     * @param jsonValue     JSON value to convert, not {@code null}
     * @param typeReference type reference of converted object instance
     * @param <T>           type of result instance
     * @return converted object instance
     */
    protected static <T> T readFromJson(JsonValue jsonValue,
                                        TypeReference<T> typeReference) {
        if (jsonValue.toNative() == null) {
            return null;
        }
        return JsonUtils.readValue(jsonValue, typeReference);
    }
}
