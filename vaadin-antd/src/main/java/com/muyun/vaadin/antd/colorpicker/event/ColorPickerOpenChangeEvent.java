package com.muyun.vaadin.antd.colorpicker.event;

import com.muyun.vaadin.antd.colorpicker.ColorPicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("colorPickerOpenChange")
@Getter
@ToString
public class ColorPickerOpenChangeEvent extends ComponentEvent<ColorPicker> {


    public ColorPickerOpenChangeEvent(ColorPicker source, boolean fromClient) {
        super(source, fromClient);
    }


}
