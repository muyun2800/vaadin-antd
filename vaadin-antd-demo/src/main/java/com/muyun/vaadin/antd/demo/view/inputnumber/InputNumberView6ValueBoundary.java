package com.muyun.vaadin.antd.demo.view.inputnumber;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 当通过受控将 value 超出边界时，提供警告样式。
 *
 * @author muyun
 */
@Route("demo/input-number6")
public class InputNumberView6ValueBoundary extends Space {

    public InputNumberView6ValueBoundary() {
        InputNumber<Integer> input1 = new InputNumber<>(Integer.class)
                .setMin(1)
                .setMax(99)
                .setDefaultValue(3);
        //
        Button button1 = new Button("设置值为100.超过最大值限制")
                .addClickListener(e -> input1.setValue(100));
        //
        add(input1, button1);
        // Space容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setDirection(Direction.VERTICAL);

    }
}
