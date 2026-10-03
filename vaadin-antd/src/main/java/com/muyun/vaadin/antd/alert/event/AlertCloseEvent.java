package com.muyun.vaadin.antd.alert.event;

import com.muyun.vaadin.antd.alert.Alert;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("alertClose")
@Getter
@ToString
public class AlertCloseEvent extends ComponentEvent<Alert> {


    public AlertCloseEvent(Alert source, boolean fromClient) {
        super(source, fromClient);
    }


}
