package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.input.InputPassword;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/input7")
public class InputView7Password extends Flex {

    public InputView7Password() {
        InputPassword input1 = new InputPassword()
                .setPlaceholder("input password")
                .setAllowClear(true)
                .setVisibilityToggle(true);
        //
        InputPassword input2 = new InputPassword()
                .setPlaceholder("disable input password")
                .setDisabled(true);
        //
        add(input1, input2);
        // Flex容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setGap(20);
        setVertical(true);
    }
}
