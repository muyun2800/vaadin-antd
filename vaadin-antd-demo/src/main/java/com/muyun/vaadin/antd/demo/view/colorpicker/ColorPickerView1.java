package com.muyun.vaadin.antd.demo.view.colorpicker;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.colorpicker.ColorPicker;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/colorpicker1")
@Slf4j
@SuppressWarnings("java:S1199")
public class ColorPickerView1 extends Div {

    public ColorPickerView1() {
        ColorPicker colorPicker = new ColorPicker()
                .setDefaultValue("#1677ff")
                .addChangeListener(event -> log.info("ChangeEvent:{}", event))
                .addChangeCompleteListener(event -> log.info("ChangeCompleteEvent:{}", event));

        //
        Button button = new Button("获取值")
                .addClickListener(event -> {
                    log.info("getValue:" + colorPicker.getValue());
                });
        //
        add(colorPicker, button);
    }
}
