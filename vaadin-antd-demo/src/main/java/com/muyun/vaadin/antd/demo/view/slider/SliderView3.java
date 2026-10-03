package com.muyun.vaadin.antd.demo.view.slider;

import com.muyun.vaadin.antd.slider.Slider;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.Map;

/**
 * @author muyun
 */
@Route("demo/slider3")
@SuppressWarnings("java:S1199")
public class SliderView3 extends Div {

    public SliderView3() {

        Map<Number, String> marksMap = Map.of(0, "A",
                20, "B",
                40, "C",
                60, "D",
                80, "E",
                100, "F");

        Slider slider2 = new Slider(30)
                .setMarks(marksMap);
        //
        add(slider2);
    }
}

