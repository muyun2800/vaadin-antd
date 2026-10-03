package com.muyun.vaadin.antd.input.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("inputChange")
@Getter
@ToString
public class InputChangeEvent extends ComponentEvent<Component> {

    private String value;

    public InputChangeEvent(Component source, boolean fromClient,
                            @EventData("event.detail.value") String value) {
        super(source, fromClient);
        this.value = value;
    }


}
