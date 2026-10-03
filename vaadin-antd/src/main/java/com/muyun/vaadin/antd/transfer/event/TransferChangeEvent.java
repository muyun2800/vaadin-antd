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
@DomEvent("transferChange")
@Getter
@ToString
public class TransferChangeEvent extends ComponentEvent<Transfer> {


    /**
     * 目标keys（右侧的所有keys）
     */
    private List<String> targetKeys;

    /**
     * 往哪个方向移动
     * 'left' , 'right';
     */
    private String direction;

    /**
     * 移动的keys(仅限于移动的key)
     */
    private List<String> moveKeys;


    public TransferChangeEvent(Transfer source, boolean fromClient,
                               @EventData("event.detail.targetKeys") JsonArray targetKeysJsonArray,
                               @EventData("event.detail.direction") String direction,
                               @EventData("event.detail.moveKeys") JsonArray moveKeysJsonArray) {
        super(source, fromClient);
        //
        String targetKeysStr = JsonUtil.stringify(targetKeysJsonArray);
        this.targetKeys = JSONUtil.toList(targetKeysStr, String.class);
        //
        this.direction = direction;
        //
        String moveKeysStr = JsonUtil.stringify(moveKeysJsonArray);
        this.moveKeys = JSONUtil.toList(moveKeysStr, String.class);
    }


}
