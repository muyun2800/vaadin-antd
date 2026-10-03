package com.muyun.vaadin.antd.checkbox.event;

import com.muyun.vaadin.antd.checkbox.Checkbox;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("checkboxChange")
@Getter
@ToString
public class CheckboxChangeEvent extends ComponentEvent<Checkbox> {

    private Boolean checked;

    public CheckboxChangeEvent(Checkbox source, boolean fromClient, @EventData("event.detail.checked") Boolean checked) {
        super(source, fromClient);
        this.checked = checked;

    }

    public Boolean getChecked() {
        return checked;
    }

}
