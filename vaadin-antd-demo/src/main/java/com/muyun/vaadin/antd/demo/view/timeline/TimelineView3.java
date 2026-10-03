package com.muyun.vaadin.antd.demo.view.timeline;

import com.muyun.vaadin.antd.timeline.Timeline;
import com.muyun.vaadin.antd.timeline.enums.TimelineMode;
import com.muyun.vaadin.antd.timeline.props.TimelineItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 使用 label 标签单独展示时间。
 * 使用mode控制label的位置。
 *
 * @author muyun
 */
@Route("demo/timeline3")
@SuppressWarnings("java:S1199")
public class TimelineView3 extends Div {

    public TimelineView3() {
        Timeline timeline1 = new Timeline()
                .setItems(getTimelineItems())
                .setMode(TimelineMode.LEFT);
        //
        Timeline timeline2 = new Timeline()
                .setItems(getTimelineItems())
                .setMode(TimelineMode.ALTERNATE);
        //
        Timeline timeline3 = new Timeline()
                .setItems(getTimelineItems())
                .setMode(TimelineMode.RIGHT);
        //
        add(timeline1, timeline2, timeline3);
        // 容器样式
        getStyle().setMarginTop("50px").setMarginLeft("50px");
    }

    /**
     * @return
     */
    private static List<TimelineItem> getTimelineItems() {
        List<TimelineItem> itmes = List.of(
                new TimelineItem("Create a services site ", "2015-09-01"),
                new TimelineItem("Solve initial network problems ", "2015-09-02"),
                new TimelineItem("Technical testing "),
                new TimelineItem("Network problems being solved ", "2019-09-01"));
        return itmes;
    }
}
