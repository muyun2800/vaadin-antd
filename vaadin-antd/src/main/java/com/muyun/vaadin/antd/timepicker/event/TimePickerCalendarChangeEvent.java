package com.muyun.vaadin.antd.timepicker.event;

import com.muyun.vaadin.antd.timepicker.TimePicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("timePickerCalendarChange")
@Getter
@ToString
public class TimePickerCalendarChangeEvent extends ComponentEvent<TimePicker> {


    public TimePickerCalendarChangeEvent(TimePicker source, boolean fromClient) {
        super(source, fromClient);
    }


}
