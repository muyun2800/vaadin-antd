package com.muyun.vaadin.antd.carousel;

import cn.hutool.core.util.RandomUtil;
import com.muyun.vaadin.antd.carousel.enums.CarouselEffect;
import com.muyun.vaadin.antd.carousel.enums.DotPosition;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static com.muyun.vaadin.antd.common.Constants.STATE_DRAGGABLE;

/**
 * Carousel
 *
 * @author muyun
 **/
@JsModule("./antd/carousel/carousel.tsx")
@Tag("antd-carousel")
public class Carousel extends BaseAntdComponent<Carousel> implements HasChildren<Carousel> {

    public Carousel() {
        // nop
    }


    /**
     * 是否显示箭头
     **/
    public Boolean getArrows() {
        return getState("arrows", Boolean.class);
    }

    /**
     * 是否显示箭头
     *
     * @param arrows 默认值：false
     **/
    public Carousel setArrows(Boolean arrows) {
        setState("arrows", arrows);
        return this;
    }


    /**
     * 是否自动切换，如果为 object 可以指定 dotDuration 来展示指示点进度条
     **/
    public Boolean getAutoplay() {
        return getState("autoplay", Boolean.class);
    }

    /**
     * 是否自动切换，如果为 object 可以指定 dotDuration 来展示指示点进度条
     *
     * @param autoplay 默认值：false
     **/
    public Carousel setAutoplay(Boolean autoplay) {
        setState("autoplay", autoplay);
        return this;
    }


    /**
     * 自动切换的间隔（毫秒）
     **/
    public Double getAutoplaySpeed() {
        return getState("autoplaySpeed", Double.class);
    }

    /**
     * 自动切换的间隔（毫秒）
     *
     * @param autoplaySpeed 默认值：3000
     **/
    public Carousel setAutoplaySpeed(Number autoplaySpeed) {
        setState("autoplaySpeed", autoplaySpeed);
        return this;
    }


    /**
     * 高度自适应
     **/
    public Boolean getAdaptiveHeight() {
        return getState("adaptiveHeight", Boolean.class);
    }

    /**
     * 高度自适应
     *
     * @param adaptiveHeight 默认值：false
     **/
    public Carousel setAdaptiveHeight(Boolean adaptiveHeight) {
        setState("adaptiveHeight", adaptiveHeight);
        return this;
    }


    /**
     * 面板指示点位置，可选 top bottom left right
     **/
    public DotPosition getDotPosition() {
        return getState("dotPosition", DotPosition.class);
    }

    /**
     * 面板指示点位置，可选 top bottom left right
     *
     * @param dotPosition 默认值：bottom
     **/
    public Carousel setDotPosition(DotPosition dotPosition) {
        setState("dotPosition", dotPosition);
        return this;
    }


    /**
     * 是否显示面板指示点，如果为 object 则可以指定 dotsClass
     **/
    public Boolean getDots() {
        return getState("dots", Boolean.class);
    }

    /**
     * 是否显示面板指示点，如果为 object 则可以指定 dotsClass
     *
     * @param dots 默认值：true
     **/
    public Carousel setDots(Boolean dots) {
        setState("dots", dots);
        return this;
    }


    /**
     * 是否启用拖拽切换
     **/
    public Boolean getDraggable() {
        return getState(STATE_DRAGGABLE, Boolean.class);
    }

    /**
     * 是否启用拖拽切换
     *
     * @param draggable 默认值：false
     **/
    public Carousel setDraggable(Boolean draggable) {
        setState(STATE_DRAGGABLE, draggable);
        return this;
    }


    /**
     * 使用渐变切换动效
     **/
    public Boolean getFade() {
        return getState("fade", Boolean.class);
    }

    /**
     * 使用渐变切换动效
     *
     * @param fade 默认值：false
     **/
    public Carousel setFade(Boolean fade) {
        setState("fade", fade);
        return this;
    }


    /**
     * 是否无限循环切换（实现方式是复制两份 children 元素，如果子元素有副作用则可能会引发 bug）
     **/
    public Boolean getInfinite() {
        return getState("infinite", Boolean.class);
    }

    /**
     * 是否无限循环切换（实现方式是复制两份 children 元素，如果子元素有副作用则可能会引发 bug）
     *
     * @param infinite 默认值：true
     **/
    public Carousel setInfinite(Boolean infinite) {
        setState("infinite", infinite);
        return this;
    }


    /**
     * 切换动效的时间（毫秒）
     **/
    public Double getSpeed() {
        return getState("speed", Double.class);
    }

    /**
     * 切换动效的时间（毫秒）
     *
     * @param speed 默认值：500
     **/
    public Carousel setSpeed(Number speed) {
        setState("speed", speed);
        return this;
    }


    /**
     * 动画效果
     **/
    public String getEasing() {
        return getState("easing", String.class);
    }

    /**
     * 动画效果
     *
     * @param easing 默认值：linear
     **/
    public Carousel setEasing(String easing) {
        setState("easing", easing);
        return this;
    }


    /**
     * 动画效果函数
     **/
    public CarouselEffect getEffect() {
        return getState("effect", CarouselEffect.class);
    }

    /**
     * 动画效果函数
     *
     * @param effect 默认值：scrollx
     **/
    public Carousel setEffect(CarouselEffect effect) {
        setState("effect", effect);
        return this;
    }


    /**
     * 切换面板的回调
     **/
    public Double getAfterChange() {
        return getState("afterChange", Double.class);
    }

    /**
     * 切换面板的回调
     *
     * @param afterChange 默认值：-
     **/
    public Carousel setAfterChange(Number afterChange) {
        setState("afterChange", afterChange);
        return this;
    }


    /**
     * 切换面板的回调
     **/
    public Double getBeforeChange() {
        return getState("beforeChange", Double.class);
    }

    /**
     * 切换面板的回调
     *
     * @param beforeChange 默认值：-
     **/
    public Carousel setBeforeChange(Number beforeChange) {
        setState("beforeChange", beforeChange);
        return this;
    }


    /**
     * 是否等待切换动画
     **/
    public Boolean getWaitForAnimate() {
        return getState("waitForAnimate", Boolean.class);
    }

    /**
     * 是否等待切换动画
     *
     * @param waitForAnimate 默认值：false
     **/
    public Carousel setWaitForAnimate(Boolean waitForAnimate) {
        setState("waitForAnimate", waitForAnimate);
        return this;
    }


    @Override
    public Carousel add(Collection<Component> children) {
        List<String> contentWrapperNameList = new ArrayList<>();
        // 创建 多个contentWrapper

        for (Component child : children) {
            String id = RandomUtil.randomString(10);
            String contentWrapperName = "contentWrapper-" + id;
            contentWrapperNameList.add(contentWrapperName);
            Element contentWrapper = getContentElement(contentWrapperName);
            contentWrapper.appendChild(child.getElement());
        }
        setState("contentWrapperNameList", contentWrapperNameList);
        return this;
    }


    @Override
    public Carousel add(Component... children) {
        return add(Arrays.asList(children));
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}