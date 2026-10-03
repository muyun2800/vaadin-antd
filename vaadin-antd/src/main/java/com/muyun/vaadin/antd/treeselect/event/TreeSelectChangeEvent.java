package com.muyun.vaadin.antd.treeselect.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.treeselect.BaseTreeSelect;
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
@DomEvent("treeSelectChange")
@Getter
@ToString
public class TreeSelectChangeEvent extends ComponentEvent<BaseTreeSelect> {

    private String value;

    private List<String> labelList;

    public TreeSelectChangeEvent(BaseTreeSelect source, boolean fromClient,
                                 @EventData("event.detail.value") String value,
                                 @EventData("event.detail.labelList") JsonArray labelListJsonArray) {
        super(source, fromClient);
        this.value = value;
        //
        String json = JsonUtil.stringify(labelListJsonArray);
        labelList = JSONUtil.toList(json, String.class);
    }


}
