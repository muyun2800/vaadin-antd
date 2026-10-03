package com.muyun.vaadin.antd.transfer.event;

import com.muyun.vaadin.antd.transfer.Transfer;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("transferSearch")
@Getter
@ToString
public class TransferSearchEvent extends ComponentEvent<Transfer> {


    /**
     * 哪个方向的列表在移动，是 left， 还是 right
     */
    String direction;


    /**
     * 搜索框输入的值
     */
    String value;


    public TransferSearchEvent(Transfer source, boolean fromClient,
                               @EventData("event.detail.direction") String direction,
                               @EventData("event.detail.value") String value) {
        super(source, fromClient);
        //
        this.direction = direction;
        this.value = value;
    }


}
