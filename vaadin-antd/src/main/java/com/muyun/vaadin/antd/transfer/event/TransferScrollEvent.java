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
@DomEvent("transferScroll")
@Getter
@ToString
public class TransferScrollEvent extends ComponentEvent<Transfer> {


    /**
     * 哪个方向的列表在移动，是 left， 还是 right
     */
    String direction;


    public TransferScrollEvent(Transfer source, boolean fromClient,
                               @EventData("event.detail.direction") String direction) {
        super(source, fromClient);
        this.direction = direction;
    }

}
