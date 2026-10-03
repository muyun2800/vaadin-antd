package com.muyun.vaadin.antd.cascader.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.cascader.BaseCascader;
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
@DomEvent("cascaderChange")
@Getter
@ToString
public class CascaderChangeEvent extends ComponentEvent<BaseCascader> {

    private List<String> valueList;

    public CascaderChangeEvent(BaseCascader source, boolean fromClient,
                               @EventData("event.detail.value") JsonArray valueJsonArray) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(valueJsonArray);
        valueList = JSONUtil.toList(json, String.class);
    }

}
