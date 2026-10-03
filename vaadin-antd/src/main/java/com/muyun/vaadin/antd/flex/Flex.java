package com.muyun.vaadin.antd.flex;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.enums.css.AlignItems;
import com.muyun.vaadin.antd.common.enums.css.FlexWrap;
import com.muyun.vaadin.antd.common.enums.css.JustifyContent;
import com.muyun.vaadin.antd.flex.enums.FlexGap;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * flex 弹性布局
 * <p>
 * 适合设置元素之间的间距。 适合设置各种水平、垂直对齐方式。
 * <p/>
 * 参见：<a href="https://ant.design/components/flex-cn“>Flex</a>
 *
 * @author muyun
 **/
@JsModule("./antd/flex/flex.tsx")
@Tag("antd-flex")
public class Flex extends BaseAntdComponent<Flex> implements HasChildren<Flex> {

    public Flex() {
        getElement().getStyle().setWidth("100%").setWidth("100%");
    }

    public Flex(int gap) {
        getElement().getStyle().setWidth("100%").setWidth("100%");
        this.setGap(gap);
    }

    public Boolean getVertical() {
        return getState("vertical", Boolean.class);
    }

    /**
     * flex 主轴的方向是否垂直，使用 flex-direction: column
     *
     * @param vertical 默认值：false
     **/
    public Flex setVertical(Boolean vertical) {
        setState("vertical", vertical);
        return this;
    }

    public FlexWrap getWrap() {
        return getState(STATE_WRAP, FlexWrap.class);
    }

    /**
     * 设置元素单行显示还是多行显示
     *
     * @param wrap 默认值：nowrap
     **/
    public Flex setWrap(FlexWrap wrap) {
        setState(STATE_WRAP, wrap);
        return this;
    }

    /**
     * 设置元素单行显示还是多行显示
     *
     * @param wrap 默认值：nowrap
     **/
    public Flex setWrap(Boolean wrap) {
        setState(STATE_WRAP, wrap);
        return this;
    }

    public JustifyContent getJustify() {
        return getState(STATE_JUSTIFY, JustifyContent.class);
    }

    /**
     * 设置元素在主轴方向上的对齐方式
     *
     * @param justify 默认值：normal
     **/
    public Flex setJustify(JustifyContent justify) {
        setState(STATE_JUSTIFY, justify);
        return this;
    }

    public AlignItems getAlign() {
        return getState(STATE_ALIGN, AlignItems.class);
    }

    /**
     * 设置元素在交叉轴方向上的对齐方式
     *
     * @param align 默认值：normal
     **/
    public Flex setAlign(AlignItems align) {
        setState(STATE_ALIGN, align);
        return this;
    }

    public String getFlex() {
        return getState("flex", String.class);
    }

    /**
     * flex CSS 简写属性
     *
     * @param flex 默认值：normal
     **/
    public Flex setFlex(String flex) {
        setState("flex", flex);
        return this;
    }

    public String getGap() {
        return getState(STATE_GAP, String.class);
    }


    /**
     * 设置网格之间的间隙
     *
     * @param gap 默认值：-
     **/
    public Flex setGap(String gap) {
        setState(STATE_GAP, gap);
        return this;
    }

    /**
     * 设置网格之间的间隙
     *
     * @param gap 默认值：-
     **/
    public Flex setGap(FlexGap gap) {
        setState(STATE_GAP, gap);
        return this;
    }


    /**
     * 设置网格之间的间隙
     *
     * @param gap 默认值：-
     **/
    public Flex setGap(Integer gap) {
        setState(STATE_GAP, gap);
        return this;
    }

    public String getComponent() {
        return getState("component", String.class);
    }

    /**
     * 自定义元素类型
     *
     * @param component 默认值：div
     **/
    public Flex setComponent(String component) {
        setState("component", component);
        return this;
    }


}