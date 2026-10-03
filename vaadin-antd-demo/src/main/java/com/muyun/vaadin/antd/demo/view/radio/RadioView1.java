package com.muyun.vaadin.antd.demo.view.radio;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.radio.RadioGroup;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.demo.view.radio.RadioViewUtils.getRadioOptions;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/radio1")
@Slf4j
public class RadioView1 extends Space {

    public RadioView1() {
        RadioGroup<Integer> radioGroup = new RadioGroup<>(Integer.class)
                .setOptions(getRadioOptions())
                .addChangeListener(event -> log.info("radioGroup change event:" + event));
        radioGroup.setValue(2);
        //
        Button button1 = new Button("获取值")
                .addClickListener(event -> log.info("radioGroup.getValue():" + radioGroup.getValue()));
        //
        add(radioGroup, button1);
        // Space容器
        setDirection(Direction.VERTICAL);
    }


}
