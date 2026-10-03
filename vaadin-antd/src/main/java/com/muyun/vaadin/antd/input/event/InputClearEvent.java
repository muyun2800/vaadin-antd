package com.muyun.vaadin.antd.input.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("inputClear")
@Getter
@ToString
public class InputClearEvent extends ComponentEvent<Component> {


    public InputClearEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }


}
