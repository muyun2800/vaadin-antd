package com.muyun.vaadin.antd.demo.view.datepicker;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.datepicker.DateRangePicker;
import com.muyun.vaadin.antd.datepicker.enums.PickerMode;
import com.muyun.vaadin.antd.datepicker.event.DateRangePickerChangeEvent;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/date-range-picker1")
@Slf4j
public class DateRangePickerView1 extends Space {

    public DateRangePickerView1() {
        DateRangePicker datePicker1 = new DateRangePicker()
                .addChangeListener(this::handleChangeEvent);
        datePicker1.setValue(List.of(LocalDateTime.now(), LocalDateTime.now().plusDays(2)));

        //
        DateRangePicker datePicker2 = new DateRangePicker(PickerMode.WEEK)
                .addChangeListener(this::handleChangeEvent);
        datePicker2.setValue(List.of(LocalDateTime.now(), LocalDateTime.now().plusWeeks(2)));

        //
        DateRangePicker datePicker3 = new DateRangePicker(PickerMode.MONTH)
                .addChangeListener(this::handleChangeEvent);
        datePicker3.setValue(List.of(LocalDateTime.now(), LocalDateTime.now().plusMonths(2)));
        //
        DateRangePicker datePicker4 = new DateRangePicker(PickerMode.QUARTER)
                .addChangeListener(this::handleChangeEvent);
        datePicker4.setValue(List.of(LocalDateTime.now(), LocalDateTime.now().plusMonths(6)));

        //
        DateRangePicker datePicker5 = new DateRangePicker(PickerMode.YEAR)
                .addChangeListener(this::handleChangeEvent);
        datePicker5.setValue(List.of(LocalDateTime.now(), LocalDateTime.now().plusYears(1)));

//
//
        // 日期+时间选择器
        DateRangePicker datePicker6 = new DateRangePicker()
                .setShowTime(true)
                .addChangeListener(this::handleChangeEvent);
        datePicker6.setValue(List.of(LocalDateTime.now(), LocalDateTime.now().plusDays(1)));


        add(datePicker1, datePicker2, datePicker3, datePicker4, datePicker5, datePicker6);

        // Space容器
        setDirection(Direction.VERTICAL);
    }

    private void handleChangeEvent(DateRangePickerChangeEvent event) {
        log.info("event  = " + event);
    }


}
