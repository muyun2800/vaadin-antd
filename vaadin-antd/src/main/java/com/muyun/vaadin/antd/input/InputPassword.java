package com.muyun.vaadin.antd.input;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * Input
 *
 * @author muyun
 **/

@JsModule("./antd/input/input-password.tsx")
@Tag("antd-input-password")
public class InputPassword extends BaseInput<InputPassword> {


    public InputPassword() {
        super();
    }


    // *****************************************************************************************************************
    // ********************************************** InputPassword 特有的 ************************************************
    // *****************************************************************************************************************

    /**
     * 是否显示切换按钮或者控制密码显隐
     **/
    public Boolean getVisibilityToggle() {
        return getState("visibilityToggle", Boolean.class);
    }

    /**
     * 是否显示切换按钮或者控制密码显隐
     *
     * @param visibilityToggle 默认值：false
     **/
    public InputPassword setVisibilityToggle(Boolean visibilityToggle) {
        setState("visibilityToggle", visibilityToggle);
        return this;
    }


}