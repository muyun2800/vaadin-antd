package com.muyun.vaadin.antd.demo.view.datepicker;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.datepicker.DatePicker;
import com.muyun.vaadin.antd.datepicker.enums.PickerMode;
import com.muyun.vaadin.antd.datepicker.event.DatePickerChangeEvent;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/date-picker1")
@Slf4j
public class DatePickerView1 extends Space {

    public DatePickerView1() {
        DatePicker datePicker1 = new DatePicker()
                .addChangeListener(this::handleChangeEvent);
        datePicker1.setValue(LocalDateTime.now());
        //
        DatePicker datePicker2 = new DatePicker(PickerMode.WEEK)
                .addChangeListener(this::handleChangeEvent);
        datePicker2.setValue(LocalDateTime.now());
        //
        DatePicker datePicker3 = new DatePicker(PickerMode.MONTH)
                .addChangeListener(this::handleChangeEvent);
        datePicker3.setValue(LocalDateTime.now());
        //
        DatePicker datePicker4 = new DatePicker(PickerMode.QUARTER)
                .addChangeListener(this::handleChangeEvent);
        datePicker4.setValue(LocalDateTime.now());

        //
        DatePicker datePicker5 = new DatePicker(PickerMode.YEAR)
                .addChangeListener(this::handleChangeEvent);
        datePicker5.setValue(LocalDateTime.now());


        // 日期+时间选择器
        DatePicker datePicker6 = new DatePicker()
                .setShowTime(true)
                .addChangeListener(this::handleChangeEvent);
        datePicker6.setValue(LocalDateTime.now());


        add(datePicker1, datePicker2, datePicker3, datePicker4, datePicker5, datePicker6);
        // Space容器
        setDirection(Direction.VERTICAL);
    }

    private void handleChangeEvent(DatePickerChangeEvent event) {
        log.info("event  = " + event);
    }


}
