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
@DomEvent("inputSearch")
@Getter
@ToString
public class InputSearchEvent extends ComponentEvent<Component> {

    private String value;

    public InputSearchEvent(Component source, boolean fromClient,
                            @EventData("event.detail.value") String value) {
        super(source, fromClient);
        this.value = value;
    }


}
