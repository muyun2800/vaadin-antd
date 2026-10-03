package com.muyun.vaadin.antd.slider.event;

import com.muyun.vaadin.antd.slider.Slider;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("sliderChange")
@Getter
@ToString
public class SliderChangeEvent extends ComponentEvent<Slider> {


    private Double value;

    public SliderChangeEvent(Slider source, boolean fromClient, @EventData("event.detail.value") Double value) {
        super(source, fromClient);
        this.value = value;


    }
}