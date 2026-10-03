package com.muyun.vaadin.antd.treeselect.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.treeselect.BaseTreeSelect;
import com.muyun.vaadin.antd.treeselect.props.TreeSelectItem;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonObject;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeSelectSelect")
@Getter
@ToString
public class TreeSelectSelectEvent extends ComponentEvent<BaseTreeSelect> {


    private String value;

    private transient TreeSelectItem item;

    public TreeSelectSelectEvent(BaseTreeSelect source, boolean fromClient,
                                 @EventData("event.detail.value") String value,
                                 @EventData("event.detail.item") JsonObject itemJsonObject) {
        super(source, fromClient);
        this.value = value;
        //
        String json = JsonUtil.stringify(itemJsonObject);
        this.item = JSONUtil.toBean(json, TreeSelectItem.class);
    }


}
