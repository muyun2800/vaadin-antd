package com.muyun.vaadin.antd.input;

import com.muyun.vaadin.antd.input.event.InputSearchEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.STATE_LOADING;

/**
 * Input
 *
 * @author muyun
 **/

@JsModule("./antd/input/input-search.tsx")
@Tag("antd-input-search")
public class InputSearch extends BaseInput<InputSearch> {

    public InputSearch() {
        super();
    }


    // *****************************************************************************************************************
    // ********************************************** InputSearch 特有的 ************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 搜索 loading
     **/
    public InputSearch setloading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }


    /**
     * 是否有确认按钮，可设为按钮文字。该属性会与 addonAfter 冲突。
     * 默认值为 false
     **/
    public InputSearch setEnterButton(Boolean enterButton) {
        setState("enterButton", enterButton);
        return this;
    }


    /**
     * @param enterButton
     * @return
     */
    public InputSearch setEnterButton(String enterButton) {
        setState("enterButton", enterButton);
        return this;
    }


    /**
     * 点击搜索图标、清除图标，或按下回车键时的回调
     *
     * @param listener
     */
    public InputSearch addSearchListener(ComponentEventListener<InputSearchEvent> listener) {
        super.addListener(InputSearchEvent.class, listener);
        return this;
    }
    // *****************************************************************************************************************
    // ********************************************** 包装父类set方法 ****************************************************
    // *****************************************************************************************************************


}