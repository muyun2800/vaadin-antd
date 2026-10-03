package com.muyun.vaadin.antd.radio.event;


import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonValue;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("radioChange")
@Getter
@ToString
public class RadioChangeEvent extends ComponentEvent<Component> {

    private Boolean checked;

    private JsonValue value;

    public RadioChangeEvent(Component source, boolean fromClient, @EventData("event.detail.checked") Boolean checked,
                            @EventData("event.detail.value") JsonValue value) {
        super(source, fromClient);
        this.checked = checked;
        this.value = value;
    }


}
