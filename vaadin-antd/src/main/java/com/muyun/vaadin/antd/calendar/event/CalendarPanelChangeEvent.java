package com.muyun.vaadin.antd.calendar.event;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.muyun.vaadin.antd.calendar.Calendar;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 */
@DomEvent("calendarPanelChange")
@Getter
@ToString
public class CalendarPanelChangeEvent extends ComponentEvent<Calendar> {

    private LocalDateTime dateTime;

    public CalendarPanelChangeEvent(Calendar source, boolean fromClient,
                                    @EventData("event.detail.date") String dateStr) {
        super(source, fromClient);
        // js侧返回的日期格式为：2025-04-27T12:14:11.852Z，需要转换成java.util.Date格式
        this.dateTime = LocalDateTimeUtil.parse(dateStr, DateTimeFormatter.ISO_INSTANT);
    }


}
