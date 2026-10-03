package com.muyun.vaadin.antd.demo.view.timeline;

import com.muyun.vaadin.antd.timeline.Timeline;
import com.muyun.vaadin.antd.timeline.props.TimelineItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 基本的时间轴。
 *
 * @author muyun
 */
@Route("demo/timeline1")
@SuppressWarnings("java:S1199")
public class TimelineView1 extends Div {

    public TimelineView1() {
        Timeline timeline = new Timeline()
                .setItems(getTimelineItems());
        //
        add(timeline);
        // 容器样式
        getStyle().setMarginTop("50px").setMarginLeft("50px");
    }

    private static List<TimelineItem> getTimelineItems() {
        List<TimelineItem> itmes = List.of(
                new TimelineItem("Create a services site 2015-09-01"),
                new TimelineItem("Solve initial network problems 2015-09-01"),
                new TimelineItem("Technical testing 2015-09-01"),
                new TimelineItem("Network problems being solved 2015-09-01"));
        return itmes;
    }
}
