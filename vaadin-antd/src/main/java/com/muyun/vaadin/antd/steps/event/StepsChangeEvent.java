package com.muyun.vaadin.antd.steps.event;

import com.muyun.vaadin.antd.steps.Steps;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("stepsChange")
@Getter
@ToString
public class StepsChangeEvent extends ComponentEvent<Steps> {

    private Integer current;

    public StepsChangeEvent(Steps source, boolean fromClient,
                            @EventData("event.detail.current") Integer current) {
        super(source, fromClient);
        //
        this.current = current;
    }

}
