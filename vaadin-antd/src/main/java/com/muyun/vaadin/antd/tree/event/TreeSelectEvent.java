package com.muyun.vaadin.antd.tree.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.tree.Tree;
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
@DomEvent("treeSelect")
@Getter
@ToString
public class TreeSelectEvent extends ComponentEvent<Tree> {


    private List<String> selectedKeys;

    public TreeSelectEvent(Tree source, boolean fromClient,
                           @EventData("event.detail.selectedKeys") JsonArray value) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(value);
        this.selectedKeys = JSONUtil.toList(json, String.class);
    }


}
