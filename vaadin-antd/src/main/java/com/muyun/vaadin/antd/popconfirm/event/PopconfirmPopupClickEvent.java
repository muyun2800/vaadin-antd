package com.muyun.vaadin.antd.popconfirm.event;

import com.muyun.vaadin.antd.popconfirm.Popconfirm;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("popconfirmPopupClick")
@Getter
@ToString
public class PopconfirmPopupClickEvent extends ComponentEvent<Popconfirm> {


    public PopconfirmPopupClickEvent(Popconfirm source, boolean fromClient
    ) {
        super(source, fromClient);
    }


}
