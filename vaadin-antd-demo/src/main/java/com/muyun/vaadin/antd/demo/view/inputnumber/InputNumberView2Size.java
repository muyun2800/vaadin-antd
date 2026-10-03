package com.muyun.vaadin.antd.demo.view.inputnumber;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 三种大小的数字输入框，当 size 分别为 large 和 small 时，输入框高度为 40px 和 24px ，默认高度为 32px。
 *
 * @author muyun
 */
@Route("demo/input-number2")
public class InputNumberView2Size extends Space {

    public InputNumberView2Size() {
        InputNumber<Integer> input1 = new InputNumber<>(Integer.class)
                .setSize(SizeType.LARGE)
                .setMin(1)
                .setMax(10000)
                .setDefaultValue(3);
        //
        InputNumber<Integer> input2 = new InputNumber<>(Integer.class)
                .setMin(1)
                .setMax(10000)
                .setDefaultValue(3);
        //
        InputNumber<Integer> input3 = new InputNumber<>(Integer.class)
                .setSize(SizeType.LARGE)
                .setMin(1)
                .setMax(10000)
                .setDefaultValue(3);
        //
        add(input1, input2, input3);
        // Space容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setWrap(true);

    }
}
