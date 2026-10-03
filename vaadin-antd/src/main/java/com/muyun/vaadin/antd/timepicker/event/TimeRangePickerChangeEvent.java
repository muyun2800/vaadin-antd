package com.muyun.vaadin.antd.timepicker.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.common.util.DayjsUtils;
import com.muyun.vaadin.antd.timepicker.TimeRangePicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonArray;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalTime;
import java.util.List;

/**
 *
 */
@DomEvent("timeRangePickerChange")
@Getter
@ToString
public class TimeRangePickerChangeEvent extends ComponentEvent<TimeRangePicker> {

    /**
     * UTC时间
     */
    private List<LocalTime> dateRange;

    private List<String> dateStringRange;


    public TimeRangePickerChangeEvent(TimeRangePicker source, boolean fromClient,
                                      @EventData("event.detail.dates") JsonArray dateUtcArray,
                                      @EventData("event.detail.dateStrings") JsonArray dateStringArray) {
        super(source, fromClient);
        //
        if (dateUtcArray != null) {
            String dateRangeJson = JsonUtil.stringify(dateUtcArray);
            List<String> dateUtcRange = JSONUtil.toList(dateRangeJson, String.class);
            this.dateRange = DayjsUtils.parseFromUtcList(dateUtcRange);
        }
        //
        if (dateStringArray != null) {
            String dateStringRangeJson = JsonUtil.stringify(dateStringArray);
            this.dateStringRange = JSONUtil.toList(dateStringRangeJson, String.class);
        }
    }

}
