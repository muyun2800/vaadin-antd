package com.muyun.vaadin.antd.modal.event;

import com.muyun.vaadin.antd.modal.Modal;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("modalCancel")
@Getter
@ToString
public class ModalCancelEvent extends ComponentEvent<Modal> {

    public ModalCancelEvent(Modal source, boolean fromClient) {
        super(source, fromClient);

    }

}
