package com.muyun.vaadin.antd.switche.event;

import com.muyun.vaadin.antd.switche.Switch;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("switchChange")
@Getter
@ToString
public class SwitchChangeEvent extends ComponentEvent<Switch> {

    private Boolean checked;

    public SwitchChangeEvent(Switch source, boolean fromClient, @EventData("event.detail.checked") Boolean checked) {
        super(source, fromClient);
        this.checked = checked;

    }

    public Boolean getChecked() {
        return checked;
    }

}
