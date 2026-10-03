package com.muyun.vaadin.antd.demo.view.inputnumber;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 前置/后置标签
 *
 * @author muyun
 */
@Route("demo/input-number3")
public class InputNumberView3Addon extends Space {

    public InputNumberView3Addon() {
        InputNumber<Integer> input1 = new InputNumber<>(Integer.class)
                .setAddonBefore("+")
                .setAddonAfter("$")
                .setDefaultValue(100);
        //
        InputNumber<Integer> input2 = new InputNumber<>(Integer.class)
                .setDefaultValue(200)
                .setAddonBefore(new Icon("HomeOutlined"))
                .setAddonAfter(new Icon("SettingOutlined"));
        //
        add(input1, input2);
        // Space 容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setDirection(Direction.VERTICAL);

    }
}
