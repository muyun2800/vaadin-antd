package com.muyun.vaadin.antd.demo.view.timepicker;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.timepicker.TimeRangePicker;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalTime;
import java.util.List;

/**
 * @author muyun
 */
@Route("demo/time-range-picker1")
@Slf4j
@SuppressWarnings("java:S1199")
public class TimeRangePickerView1 extends Div {

    public TimeRangePickerView1() {
        TimeRangePicker timeRangePicker = new TimeRangePicker()
                .addChangeListener(event -> log.info("ChangeEvent = " + event));
        timeRangePicker.setValue(List.of(LocalTime.now(), LocalTime.now().plusHours(5)));


        //
        Button button1 = new Button("获取时间范围值")
                .addClickListener(e -> {
                    log.info("getValue: " + timeRangePicker.getValue());
                });
        //
        add(timeRangePicker, button1);
    }


}
