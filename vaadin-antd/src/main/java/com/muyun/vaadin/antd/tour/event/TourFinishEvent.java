package com.muyun.vaadin.antd.tour.event;

import com.muyun.vaadin.antd.tour.Tour;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("tourFinish")
@Getter
@ToString
public class TourFinishEvent extends ComponentEvent<Tour> {


    public TourFinishEvent(Tour source, boolean fromClient) {
        super(source, fromClient);
    }


}
