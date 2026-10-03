package com.muyun.vaadin.antd.demo.view.datepicker;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.datepicker.DatePicker;
import com.muyun.vaadin.antd.datepicker.event.DatePickerChangeEvent;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/date-picker2")
@Slf4j
public class DatePickerView2GetValue extends Space {
    //

    public DatePickerView2GetValue() {
        DatePicker datePicker1 = new DatePicker()
                .addChangeListener(this::handleSelectEvent);
        //
        Button button1 = new Button("获取值")
                .addClickListener(e -> log.info("getValue: " + datePicker1.getValue()));
        //
        add(datePicker1, button1);
        //  Space容器
        setDirection(Direction.VERTICAL);
    }


    private void handleSelectEvent(DatePickerChangeEvent event) {
        log.info("event.getDateString() = " + event.getDateString());
    }
}
