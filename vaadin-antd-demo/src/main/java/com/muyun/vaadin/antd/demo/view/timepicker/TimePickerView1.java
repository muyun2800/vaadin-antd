package com.muyun.vaadin.antd.demo.view.timepicker;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.timepicker.TimePicker;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalTime;

/**
 * @author muyun
 */
@Route("demo/time-picker1")
@Slf4j
@SuppressWarnings("java:S1199")
public class TimePickerView1 extends Div {

    public TimePickerView1() {
        TimePicker timePicker = new TimePicker()
                //  .setValue("02:22:00")
                .addChangeListener(event -> log.info("ChangeEvent = " + event));
        timePicker.setValue(LocalTime.now());
        //
        Button button1 = new Button("获取时间值")
                .addClickListener(e -> {
                    log.info("getValue: " + timePicker.getValue());
                });
        //
        add(timePicker, button1);
    }


}
