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
@DomEvent("tourChange")
@Getter
@ToString
public class TourChangeEvent extends ComponentEvent<Tour> {

    /**
     * 当前的step索引，索引从 0 开始
     */
    private Integer current;

    public TourChangeEvent(Tour source, boolean fromClient,
                           @EventData("event.detail.current") Integer current) {
        super(source, fromClient);
        this.current = current;
    }


}
