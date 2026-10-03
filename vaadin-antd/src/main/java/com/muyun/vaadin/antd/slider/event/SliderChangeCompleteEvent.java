package com.muyun.vaadin.antd.slider.event;

import com.muyun.vaadin.antd.slider.Slider;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("sliderChangeComplete")
@Getter
@ToString
public class SliderChangeCompleteEvent extends ComponentEvent<Slider> {


    public SliderChangeCompleteEvent(Slider source, boolean fromClient) {
        super(source, fromClient);
    }


}
