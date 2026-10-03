package com.muyun.vaadin.antd.modal.event;

import com.muyun.vaadin.antd.modal.Modal;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("modalAfterClose")
@Getter
@ToString
public class ModalAfterCloseEvent extends ComponentEvent<Modal> {


    public ModalAfterCloseEvent(Modal source, boolean fromClient) {
        super(source, fromClient);
    }

}
