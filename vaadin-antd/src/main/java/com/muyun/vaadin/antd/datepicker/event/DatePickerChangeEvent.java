package com.muyun.vaadin.antd.datepicker.event;

import com.muyun.vaadin.antd.datepicker.DatePicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

import static com.muyun.vaadin.antd.common.util.DayjsUtils.parseFromUtc;

/**
 *
 */
@DomEvent("datePickerChange")
@Getter
@ToString
public class DatePickerChangeEvent extends ComponentEvent<DatePicker> {

    /**
     * UTC时间
     */
    private LocalDateTime date;

    /**
     *
     */
    private String dateString;


    public DatePickerChangeEvent(DatePicker source, boolean fromClient,
                                 @EventData("event.detail.date") String dateUtc,
                                 @EventData("event.detail.dateString") String dateString) {
        super(source, fromClient);
        this.dateString = dateString;
        // 前端使用了dayjs，它的toJson方法返回 utc 0时区时间， 需要转换成本地时间
        this.date = parseFromUtc(dateUtc);
    }

}
