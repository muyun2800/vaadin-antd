package com.muyun.vaadin.antd.timepicker.event;

import com.muyun.vaadin.antd.timepicker.TimePicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.time.LocalTime;

import static com.muyun.vaadin.antd.common.util.DayjsUtils.parseFromUtc;

/**
 *
 */
@DomEvent("timePickerChange")
@Getter
@ToString
public class TimePickerChangeEvent extends ComponentEvent<TimePicker> {

    private String dateString;

    /**
     * UTC时间
     */
    private LocalTime date;


    public TimePickerChangeEvent(TimePicker source, boolean fromClient,
                                 @EventData("event.detail.date") String dateUtc,
                                 @EventData("event.detail.dateString") String dateString) {

        super(source, fromClient);
        this.dateString = dateString;
        // 前端使用了dayjs，它的toJson方法返回 utc 0时区时间， 需要转换成本地时间
        LocalDateTime localDateTime = parseFromUtc(dateUtc);
        this.date = localDateTime.toLocalTime();
    }


}
