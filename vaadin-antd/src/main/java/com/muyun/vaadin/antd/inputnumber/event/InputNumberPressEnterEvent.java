package com.muyun.vaadin.antd.inputnumber.event;

import com.muyun.vaadin.antd.common.event.KeyboardEventArgs;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonObject;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("inputNumberPressEnter")
@Getter
@ToString
public class InputNumberPressEnterEvent extends ComponentEvent<InputNumber> {


    private transient KeyboardEventArgs keyboardEventArgs;

    public InputNumberPressEnterEvent(InputNumber source, boolean fromClient,
                                      @EventData("event.detail.keyboardEventArgs") JsonObject jsonObject) {
        super(source, fromClient);
        this.keyboardEventArgs = KeyboardEventArgs.of(jsonObject);
    }
}
