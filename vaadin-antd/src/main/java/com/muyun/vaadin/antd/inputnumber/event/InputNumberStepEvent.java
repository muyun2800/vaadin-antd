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
@DomEvent("inputNumberStep")
@Getter
@ToString
public class InputNumberStepEvent extends ComponentEvent<InputNumber> {

    Double value;

    Double offset;

    String type;


    public InputNumberStepEvent(InputNumber source, boolean fromClient,
                                @EventData("event.detail.value") Double value,
                                @EventData("event.detail.offset") Double offset,
                                @EventData("event.detail.type") String type) {
        super(source, fromClient);
        this.value = value;
        this.offset = offset;
        this.type = type;
    }


}
