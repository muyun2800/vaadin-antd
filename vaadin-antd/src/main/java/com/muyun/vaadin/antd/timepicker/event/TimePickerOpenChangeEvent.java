package com.muyun.vaadin.antd.timepicker.event;

import com.muyun.vaadin.antd.timepicker.TimePicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("timePickerOpenChange")
@Getter
@ToString
public class TimePickerOpenChangeEvent extends ComponentEvent<TimePicker> {


    public TimePickerOpenChangeEvent(TimePicker source, boolean fromClient) {
        super(source, fromClient);
    }


}
