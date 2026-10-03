package com.muyun.vaadin.antd.timeline.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.timeline.enums.TimelineItemPosition;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TimelineItem {

    public TimelineItem() {
    }

    public TimelineItem(String children) {
        this.children = children;
    }

    public TimelineItem(String children, String label) {
        this.children = children;
        this.label = label;
    }

    /**
     * 指定圆圈颜色 blue、red、green、gray，或自定义的色值
     * 默认值：blue
     **/
    private String color;


    /**
     * 自定义时间轴点
     * 默认值：-
     **/
    private String dot;


    /**
     * 设置标签
     * 默认值：-
     **/
    private String label;


    /**
     * 设置内容
     * 默认值：-
     **/
    private String children;


    /**
     * 自定义节点位置
     * 默认值：-
     **/
    private TimelineItemPosition position;


}