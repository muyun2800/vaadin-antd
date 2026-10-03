package com.muyun.vaadin.antd.colorpicker.event;

import com.muyun.vaadin.antd.colorpicker.ColorPicker;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("colorPickerFormatChange")
@Getter
@ToString
public class ColorPickerFormatChangeEvent extends ComponentEvent<ColorPicker> {


    public ColorPickerFormatChangeEvent(ColorPicker source, boolean fromClient) {
        super(source, fromClient);
    }


}
