package com.muyun.vaadin.antd.demo.view.colorpicker;

import com.muyun.vaadin.antd.colorpicker.ColorPicker;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 渲染触发器的默认文本, showText 为 true 时生效。
 *
 * @author muyun
 */
@Route("demo/colorpicker2")
@SuppressWarnings("java:S1199")
public class ColorPickerView2 extends Div {

    public ColorPickerView2() {
        ColorPicker colorPicker = new ColorPicker()
                .setDefaultValue("#1677ff")
                .setShowText(true)
                .setAllowClear(true);
        //
        add(colorPicker);
    }
}
