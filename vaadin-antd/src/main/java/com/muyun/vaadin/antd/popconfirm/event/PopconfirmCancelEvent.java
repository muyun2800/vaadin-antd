package com.muyun.vaadin.antd.popconfirm.event;

import com.muyun.vaadin.antd.popconfirm.Popconfirm;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("popconfirmConfirm")
@Getter
@ToString
public class PopconfirmCancelEvent extends ComponentEvent<Popconfirm> {

    public PopconfirmCancelEvent(Popconfirm source, boolean fromClient) {
        super(source, fromClient);
    }

}
