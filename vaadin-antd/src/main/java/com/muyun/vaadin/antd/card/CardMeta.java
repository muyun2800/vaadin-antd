package com.muyun.vaadin.antd.card;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.STATE_TITLE;

/**
 * CardMeta
 *
 * @author muyun
 **/
@JsModule("./antd/card/card-meta.tsx")
@Tag("antd-card-meta")
public class CardMeta extends BaseAntdComponent<CardMeta> {

    public CardMeta() {
        // nop
    }


    /**
     * 头像/图标
     **/
    public String getAvatar() {
        return getState("avatar", String.class);
    }

    /**
     * 头像/图标
     *
     * @param avatar 默认值：-
     **/
    public CardMeta setAvatar(String avatar) {
        setState("avatar", avatar);
        return this;
    }


    /**
     * 描述内容
     **/
    public String getDescription() {
        return getState("description", String.class);
    }

    /**
     * 描述内容
     *
     * @param description 默认值：-
     **/
    public CardMeta setDescription(String description) {
        setState("description", description);
        return this;
    }


    /**
     * 标题内容
     **/
    public String getTitle() {
        return getState(STATE_TITLE, String.class);
    }

    /**
     * 标题内容
     *
     * @param title 默认值：-
     **/
    public CardMeta setTitle(String title) {
        setState(STATE_TITLE, title);
        return this;
    }


}