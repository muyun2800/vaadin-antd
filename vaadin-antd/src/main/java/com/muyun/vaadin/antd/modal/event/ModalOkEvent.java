package com.muyun.vaadin.antd.modal.event;

import com.muyun.vaadin.antd.modal.Modal;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("modalOk")
@Getter
@ToString
public class ModalOkEvent extends ComponentEvent<Modal> {


    public ModalOkEvent(Modal source, boolean fromClient) {
        super(source, fromClient);
    }

}
