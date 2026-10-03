package com.muyun.vaadin.antd.tour.event;

import com.muyun.vaadin.antd.tour.Tour;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("tourClose")
@Getter
@ToString
public class TourCloseEvent extends ComponentEvent<Tour> {


    private Integer current;

    public TourCloseEvent(Tour source, boolean fromClient,
                          @EventData("event.detail.current") Integer current) {
        super(source, fromClient);
        this.current = current;
    }


}
