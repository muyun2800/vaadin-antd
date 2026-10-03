package com.muyun.vaadin.antd.input.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("inputPressEnter")
@Getter
@ToString
public class InputPressEnterEvent extends ComponentEvent<Component> {


    public InputPressEnterEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }


}
