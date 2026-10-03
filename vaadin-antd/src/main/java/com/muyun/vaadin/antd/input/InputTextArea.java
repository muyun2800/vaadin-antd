package com.muyun.vaadin.antd.input;

import com.muyun.vaadin.antd.input.event.InputChangeEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * Input
 *
 * @author muyun
 **/

@JsModule("./antd/input/input-text-area.tsx")
@Tag("antd-input-text-area")
public class InputTextArea extends BaseInput<InputTextArea> {


    public InputTextArea() {
        super();
    }


    // *****************************************************************************************************************
    // ********************************************** InputTextArea 特有的 ************************************************
    // *****************************************************************************************************************


    /**
     * @param autoSize 默认值：false
     **/
    public InputTextArea setAutoSize(Boolean autoSize) {
        setState("autoSize", autoSize);
        return this;
    }


    public InputTextArea setRows(Number rows) {
        setState("rows", rows);
        return this;
    }


    /**
     * @param listener
     */
    public InputTextArea addChangeListener(ComponentEventListener<InputChangeEvent> listener) {
        super.addListener(InputChangeEvent.class, listener);
        return this;
    }


}