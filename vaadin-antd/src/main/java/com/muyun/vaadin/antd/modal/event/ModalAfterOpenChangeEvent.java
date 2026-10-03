package com.muyun.vaadin.antd.modal.event;

import com.muyun.vaadin.antd.modal.Modal;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("modalAfterOpenChange")
@Getter
@ToString
public class ModalAfterOpenChangeEvent extends ComponentEvent<Modal> {

    private boolean open;

    public ModalAfterOpenChangeEvent(Modal source, boolean fromClient,
                                     @EventData("event.detail.open") boolean open
    ) {
        super(source, fromClient);
        this.open = open;
    }

}
