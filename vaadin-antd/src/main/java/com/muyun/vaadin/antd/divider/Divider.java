package com.muyun.vaadin.antd.divider;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.divider.enums.DividerOrientation;
import com.muyun.vaadin.antd.divider.enums.DividerType;
import com.muyun.vaadin.antd.divider.enums.DividerVariant;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Divider
 *
 * @author muyun
 **/
@JsModule("./antd/divider/divider.tsx")
@Tag("antd-divider")
public class Divider extends BaseAntdComponent<Divider> {

    public Divider() {
        getElement().getStyle().setWidth("100%");
    }

    public Divider(String text) {
        getElement().getStyle().setWidth("100%");
        this.setText(text);
    }

    public String getText() {
        return getState(STATE_TEXT, String.class);
    }

    public Divider setText(String text) {
        setState(STATE_TEXT, text);
        return this;
    }

    public String getReactChildren() {
        return getState("reactChildren", String.class);
    }

    /**
     * 嵌套的标题
     *
     * @param reactChildren 默认值：-
     **/
    public Divider setReactChildren(String reactChildren) {
        setState("reactChildren", reactChildren);
        return this;
    }


    public Boolean getDashed() {
        return getState("dashed", Boolean.class);
    }

    /**
     * 是否虚线
     *
     * @param dashed 默认值：false
     **/
    public Divider setDashed(Boolean dashed) {
        setState("dashed", dashed);
        return this;
    }

    public DividerVariant getVariant() {
        return getState(STATE_VARIANT, DividerVariant.class);
    }

    /**
     * 分割线是虚线、点线还是实线
     *
     * @param variant 默认值：solid
     **/
    public Divider setVariant(DividerVariant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }

    public DividerOrientation getOrientation() {
        return getState("orientation", DividerOrientation.class);
    }

    /**
     * 分割线标题的位置
     *
     * @param orientation 默认值：center
     **/
    public Divider setOrientation(DividerOrientation orientation) {
        setState("orientation", orientation);
        return this;
    }

    public String getOrientationMargin() {
        return getState("orientationMargin", String.class);
    }

    /**
     * 标题和最近 left/right 边框之间的距离，去除了分割线，同时 orientation 不能为 center。如果传入 string 类型的数字且不带单位，默认单位是 px
     *
     * @param orientationMargin 默认值：- 0px
     **/
    public Divider setOrientationMargin(String orientationMargin) {
        setState("orientationMargin", orientationMargin);
        return this;
    }

    public Boolean getPlain() {
        return getState("plain", Boolean.class);
    }

    /**
     * 文字是否显示为普通正文样式
     *
     * @param plain 默认值：false
     **/
    public Divider setPlain(Boolean plain) {
        setState("plain", plain);
        return this;
    }


    public DividerType getType() {
        return getState(STATE_TYPE, DividerType.class);
    }

    /**
     * 水平还是垂直类型
     *
     * @param type 默认值：horizontal
     **/
    public Divider setType(DividerType type) {
        setState(STATE_TYPE, type);
        return this;
    }

}