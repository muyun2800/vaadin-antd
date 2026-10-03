package com.muyun.vaadin.antd.transfer.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.transfer.Transfer;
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
@DomEvent("transferSelectChange")
@Getter
@ToString
public class TransferSelectChangeEvent extends ComponentEvent<Transfer> {


    /**
     * 左侧（source）被钩选的keys
     */
    transient List<String> sourceSelectedKeys;


    /**
     * 右侧(target)被钩选的keys
     */
    transient List<String> targetSelectedKeys;


    public TransferSelectChangeEvent(Transfer source, boolean fromClient,
                                     @EventData("event.detail.sourceSelectedKeys") JsonArray sourceSelectedKeysJsonArray,
                                     @EventData("event.detail.targetSelectedKeys") JsonArray targetSelectedKeysJsonArray) {
        super(source, fromClient);
        //
        String sourceSelectedKeysStr = JsonUtil.stringify(sourceSelectedKeysJsonArray);
        this.sourceSelectedKeys = JSONUtil.toList(sourceSelectedKeysStr, String.class);
        //
        String targetSelectedKeysStr = JsonUtil.stringify(targetSelectedKeysJsonArray);
        this.targetSelectedKeys = JSONUtil.toList(targetSelectedKeysStr, String.class);
    }


}
