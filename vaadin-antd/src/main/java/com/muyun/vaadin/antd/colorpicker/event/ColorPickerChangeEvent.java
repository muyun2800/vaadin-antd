package com.muyun.vaadin.antd.colorpicker.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.colorpicker.ColorPicker;
import com.muyun.vaadin.antd.colorpicker.props.Color;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.impl.JreJsonObject;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("colorPickerChange")
@Getter
@ToString
public class ColorPickerChangeEvent extends ComponentEvent<ColorPicker> {


    private transient Color color;
    private transient String css;

    public ColorPickerChangeEvent(ColorPicker source, boolean fromClient,
                                  @EventData("event.detail.rgb") JreJsonObject valuesObject,
                                  @EventData("event.detail.css") String css) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(valuesObject);
        color = JSONUtil.toBean(json, Color.class);
        //
        this.css = css;
    }

}
