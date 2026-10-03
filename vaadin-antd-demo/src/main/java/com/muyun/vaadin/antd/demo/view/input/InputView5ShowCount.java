package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.input.Input;
import com.vaadin.flow.router.Route;

/**
 * 展示字数提示。
 *
 * @author muyun
 */
@Route("demo/input5")
public class InputView5ShowCount extends Flex {
    public InputView5ShowCount() {
        Input input1 = new Input()
                .setShowCount(true)
                .setMaxLength(30);
        //
        add(input1);
        // Flex容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setGap(20);
        setVertical(true);
    }
}
