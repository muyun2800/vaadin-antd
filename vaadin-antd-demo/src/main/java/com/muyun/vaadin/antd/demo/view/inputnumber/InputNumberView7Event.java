package com.muyun.vaadin.antd.demo.view.inputnumber;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/input-number7")
@Slf4j
public class InputNumberView7Event extends Space {

    public InputNumberView7Event() {
        InputNumber<Integer> input1 = new InputNumber<>(Integer.class)
                .setMin(1)
                .setMax(99)
                .setDefaultValue(3)
                .addChangeListener(event -> log.info("change event = " + event))
                .addPressEnterListener(event -> log.info("press event = " + event))
                .addSteptListener(event -> log.info("step event = " + event));
        //
        add(input1);
        // Space容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setDirection(Direction.VERTICAL);

    }
}
