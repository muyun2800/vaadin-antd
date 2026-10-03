package com.muyun.vaadin.antd.demo.view.slider;

import com.muyun.vaadin.antd.slider.Slider;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/slider1")
@SuppressWarnings("java:S1199")
public class SliderView1 extends Div {

    public SliderView1() {
        Slider slider1 = new Slider(30);
        slider1.addChangeListener(event -> {
            System.out.println("slider1 change: " + event.getValue());
        });
        //
        add(slider1);
    }
}
