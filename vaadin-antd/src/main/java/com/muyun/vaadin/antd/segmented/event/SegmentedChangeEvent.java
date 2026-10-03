package com.muyun.vaadin.antd.segmented.event;

import com.muyun.vaadin.antd.segmented.Segmented;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("segmentedChange")
@Getter
@ToString
public class SegmentedChangeEvent extends ComponentEvent<Segmented> {


    private String value;

    public SegmentedChangeEvent(Segmented source, boolean fromClient,
                                @EventData("event.detail.value") String value) {
        super(source, fromClient);
        this.value = value;
    }


}
