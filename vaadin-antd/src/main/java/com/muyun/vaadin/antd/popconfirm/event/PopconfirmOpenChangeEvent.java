package com.muyun.vaadin.antd.popconfirm.event;

import com.muyun.vaadin.antd.popconfirm.Popconfirm;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("popconfirmOpenChange")
@Getter
@ToString
public class PopconfirmOpenChangeEvent extends ComponentEvent<Popconfirm> {


    Boolean open;

    public PopconfirmOpenChangeEvent(Popconfirm source, boolean fromClient,
                                     @EventData("event.detail.open") Boolean open
    ) {
        super(source, fromClient);
        this.open = open;
    }


}
