package com.muyun.vaadin.antd.colorpicker.event;

import com.muyun.vaadin.antd.colorpicker.ColorPicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("colorPickerClear")
@Getter
@ToString
public class ColorPickerClearEvent extends ComponentEvent<ColorPicker> {


    public ColorPickerClearEvent(ColorPicker source, boolean fromClient) {
        super(source, fromClient);
    }


}
