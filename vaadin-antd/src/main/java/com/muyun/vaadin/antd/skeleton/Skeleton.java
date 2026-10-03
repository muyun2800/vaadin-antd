package com.muyun.vaadin.antd.skeleton;

import cn.hutool.core.util.RandomUtil;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.STATE_LOADING;
import static com.muyun.vaadin.antd.common.Constants.STATE_TITLE;

/**
 * Skeleton
 *
 * @author muyun
 **/
@JsModule("./antd/skeleton/skeleton.tsx")
@Tag("antd-skeleton")
public class Skeleton extends BaseAntdComponent<Skeleton> implements HasChildren<Skeleton> {

    public Skeleton() {
        setTitle(true);
        setParagraph(true);
        //
        setActive(false);
        setAvatar(false);
        setRound(false);
    }


    /**
     * 是否展示动画效果
     **/
    public Boolean getActive() {
        return getState("active", Boolean.class);
    }

    /**
     * 是否展示动画效果
     *
     * @param active 默认值：false
     **/
    public Skeleton setActive(Boolean active) {
        setState("active", active);
        return this;
    }


    /**
     * 是否显示头像占位图
     **/
    public Boolean getAvatar() {
        return getState("avatar", Boolean.class);
    }

    /**
     * 是否显示头像占位图
     *
     * @param avatar 默认值：false
     **/
    public Skeleton setAvatar(Boolean avatar) {
        setState("avatar", avatar);
        return this;
    }


    /**
     * 为 true 时，显示占位图。反之则直接展示子组件
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 为 true 时，显示占位图。反之则直接展示子组件
     *
     * @param loading 默认值：-
     **/
    public Skeleton setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }

    public Skeleton setRandom() {
        setState("random", RandomUtil.randomInt());
        return this;
    }


    /**
     * 是否显示段落占位图
     **/
    public Boolean getParagraph() {
        return getState("paragraph", Boolean.class);
    }

    /**
     * 是否显示段落占位图
     *
     * @param paragraph 默认值：true
     **/
    public Skeleton setParagraph(Boolean paragraph) {
        setState("paragraph", paragraph);
        return this;
    }


    /**
     * 为 true 时，段落和标题显示圆角
     **/
    public Boolean getRound() {
        return getState("round", Boolean.class);
    }

    /**
     * 为 true 时，段落和标题显示圆角
     *
     * @param round 默认值：false
     **/
    public Skeleton setRound(Boolean round) {
        setState("round", round);
        return this;
    }


    /**
     * 是否显示标题占位图
     **/
    public Boolean getTitle() {
        return getState(STATE_TITLE, Boolean.class);
    }

    /**
     * 是否显示标题占位图
     *
     * @param title 默认值：true
     **/
    public Skeleton setTitle(Boolean title) {
        setState(STATE_TITLE, title);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}