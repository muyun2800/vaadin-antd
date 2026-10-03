package com.muyun.vaadin.antd.tree.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.tree.Tree;
import com.muyun.vaadin.antd.tree.props.StrictlyCheckedKeys;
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
@DomEvent("treeCheck")
@Getter
@ToString
public class TreeStrictlyCheckEvent extends ComponentEvent<Tree> {

    private StrictlyCheckedKeys strictlyCheckedKeys;


    public TreeStrictlyCheckEvent(Tree source, boolean fromClient,
                                  @EventData("event.detail.checkedKeys") JsonObject checkedKeysJsonObject) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(checkedKeysJsonObject);
        this.strictlyCheckedKeys = JSONUtil.toBean(json, StrictlyCheckedKeys.class);
    }


}
