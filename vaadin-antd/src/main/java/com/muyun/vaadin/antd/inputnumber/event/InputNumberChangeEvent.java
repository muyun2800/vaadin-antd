package com.muyun.vaadin.antd.inputnumber.event;

import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("inputNumberChange")
@Getter
@ToString
public class InputNumberChangeEvent extends ComponentEvent<InputNumber> {

    private Double value;

    public InputNumberChangeEvent(InputNumber source, boolean fromClient,
                                  @EventData("event.detail.value") double value) {
        super(source, fromClient);
        this.value = value;
    }


}
