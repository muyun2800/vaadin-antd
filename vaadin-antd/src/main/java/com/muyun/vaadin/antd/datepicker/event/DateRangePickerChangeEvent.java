package com.muyun.vaadin.antd.datepicker.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.common.util.DayjsUtils;
import com.muyun.vaadin.antd.datepicker.DateRangePicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonArray;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

/**
 *
 */
@DomEvent("dateRangePickerChange")
@Getter
@ToString
public class DateRangePickerChangeEvent extends ComponentEvent<DateRangePicker> {

    /**
     * UTC时间
     */
    private List<LocalDateTime> dateRange;

    private List<String> dateStringRange;


    public DateRangePickerChangeEvent(DateRangePicker source, boolean fromClient,
                                      @EventData("event.detail.dates") JsonArray dateUtcArray,
                                      @EventData("event.detail.dateStrings") JsonArray dateStringArray) {
        super(source, fromClient);
        //
        if (dateUtcArray != null) {
            String dateRangeJson = JsonUtil.stringify(dateUtcArray);
            List<String> dateUtcRange = JSONUtil.toList(dateRangeJson, String.class);
            this.dateRange = dateUtcRange.stream()
                                         .map(DayjsUtils::parseFromUtc).toList();
        }
        //
        if (dateStringArray != null) {
            String dateStringRangeJson = JsonUtil.stringify(dateStringArray);
            this.dateStringRange = JSONUtil.toList(dateStringRangeJson, String.class);
        }
        // this.dateString = dateString;
        // 前端使用了dayjs，它的toJson方法返回 utc 0时区时间， 需要转换成本地时间
        //
    }

}
