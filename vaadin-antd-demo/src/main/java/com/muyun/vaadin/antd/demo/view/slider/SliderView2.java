package com.muyun.vaadin.antd.demo.view.slider;

import com.muyun.vaadin.antd.slider.Slider;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/slider2")
@SuppressWarnings("java:S1199")
public class SliderView2 extends Div {

    public SliderView2() {
        Slider slider2 = new Slider(30)
                .setMin(10)
                .setMax(50);
        //
        add(slider2);
    }
}
