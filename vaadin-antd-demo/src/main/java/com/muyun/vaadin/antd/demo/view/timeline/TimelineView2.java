package com.muyun.vaadin.antd.demo.view.timeline;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.timeline.Timeline;
import com.muyun.vaadin.antd.timeline.props.TimelineItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 1、reverse 属性用于控制节点排序，为 false 时按正序排列，为 true 时按倒序排列。
 * 2、当任务状态正在发生，还在记录过程中，可用幽灵节点来表示当前的时间节点，当 pending 为真值时展示幽灵节点，如果 pending 是 React 元素可用于定制该节点内容，
 * 同时 pendingDot 将可以用于定制其轴点。
 *
 * @author muyun
 */
@Route("demo/timeline2")
@SuppressWarnings("java:S1199")
public class TimelineView2 extends Div {


    public TimelineView2() {
        Timeline timeline = new Timeline()
                .setItems(getItems())
                .setPending("Recording...");
        //
        Button button = new Button()
                .setText("Toggle Reverse")
                .addClickListener(event -> timeline.setReverse(!timeline.getReverse()));
        //
        add(timeline, button);
        // 容器样式
        getStyle().setMarginTop("50px").setMarginLeft("50px");
    }

    /**
     * @return
     */
    List<TimelineItem> getItems() {
        return List.of(
                new TimelineItem("Create a services site 2015-09-01"),
                new TimelineItem("Solve initial network problems 2015-09-01"),
                new TimelineItem("Technical testing 2015-09-01"),
                new TimelineItem("Network problems being solved 2015-09-01"));
    }


}
