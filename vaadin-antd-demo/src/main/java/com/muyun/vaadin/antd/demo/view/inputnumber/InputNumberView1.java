package com.muyun.vaadin.antd.demo.view.inputnumber;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

/**
 * 数字输入框。
 *
 * @author muyun
 */
@Route("demo/input-number1")
@Slf4j
public class InputNumberView1 extends Div {

    public InputNumberView1() {
        InputNumber<Integer> input1 = new InputNumber<>(Integer.class)
                .setMin(1)
                .setMax(10)
                .setValue(3);
        //
        InputNumber<Double> input2 = new InputNumber<>(Double.class)
                .setValue(100.0);
        //
        InputNumber<BigDecimal> input3 = new InputNumber<>(BigDecimal.class)
                .setValue(new BigDecimal("200.8888"));

        //
        Button button1 = new Button("获取值", ButtonType.PRIMARY)
                .addClickListener(e -> {
                    log.info("input1 (Integer) value:{} ", input1.getValue());
                    log.info("input2 (Double) value:{} ", input2.getValue());
                    log.info("input3 (BigDecimal) value:{} ", input3.getValue());
                });
        //
        add(input1, input2, input3, button1);


        // 容器样式
        getStyle().setWidth("400px");

    }
}
