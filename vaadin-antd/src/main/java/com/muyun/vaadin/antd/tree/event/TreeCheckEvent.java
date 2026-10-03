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
@DomEvent("treeCheck")
@Getter
@ToString
public class TreeCheckEvent extends ComponentEvent<Tree> {

    private List<String> checkedKeys;


    public TreeCheckEvent(Tree source, boolean fromClient,
                          @EventData("event.detail.checkedKeys") JsonArray checkedKeysJsonArray
    ) {
        super(source, fromClient);
        //
        String checkedKeysStr = JsonUtil.stringify(checkedKeysJsonArray);
        this.checkedKeys = JSONUtil.toList(checkedKeysStr, String.class);
    }


}
