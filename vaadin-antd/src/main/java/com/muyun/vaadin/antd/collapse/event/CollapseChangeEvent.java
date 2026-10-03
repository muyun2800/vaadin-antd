package com.muyun.vaadin.antd.collapse.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.collapse.Collapse;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonArray;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 *
 */
@DomEvent("collapseChange")
@Getter
@ToString
public class CollapseChangeEvent extends ComponentEvent<Collapse> {


    /**
     * 展开的条目的 key 列表
     */
    private List<String> keyList;

    public CollapseChangeEvent(Collapse source, boolean fromClient,
                               @EventData("event.detail.keyList") JsonArray value) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(value);
        keyList = JSONUtil.toList(json, String.class);
    }


}
