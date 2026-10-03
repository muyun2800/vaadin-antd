package com.muyun.vaadin.antd.common.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonObject;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("mouseClick")
@Getter
@ToString
public class MouseClickEvent extends ComponentEvent<Component> {


    private transient MouseEventArgs mouseEventArgs;

    public MouseClickEvent(Component source, boolean fromClient,
                           @EventData("event.detail.mouseEventArgs") JsonObject jsonObject) {
        super(source, fromClient);
        this.mouseEventArgs = MouseEventArgs.of(jsonObject);
    }

}
