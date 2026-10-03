package com.muyun.vaadin.antd.demo.view.inputnumber;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 启用鼠标滚轮控制。
 *
 * @author muyun
 */
@Route("demo/input-number5")
public class InputNumberView5Wheel extends Space {

    public InputNumberView5Wheel() {
        InputNumber<Integer> input1 = new InputNumber<>(Integer.class)
                .setDefaultValue(100)
                .setChangeOnWheel(true);
        //
        add(input1);
        // Space容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setDirection(Direction.VERTICAL);


    }
}
