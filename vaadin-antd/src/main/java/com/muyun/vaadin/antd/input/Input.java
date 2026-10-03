package com.muyun.vaadin.antd.input;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import lombok.extern.slf4j.Slf4j;

/**
 * Input
 *
 * @author muyun
 **/

@JsModule("./antd/input/input.tsx")
@Tag("antd-input")
@Slf4j
public class Input extends BaseInput<Input> {

    public Input() {
        super();
    }
}