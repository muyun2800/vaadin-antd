package com.muyun.vaadin.antd.card.event;

import com.muyun.vaadin.antd.card.Card;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("cardTabChange")
@Getter
@ToString
public class CardTabChangeEvent extends ComponentEvent<Card> {


    /**
     *
     */
    private String key;

    public CardTabChangeEvent(Card source, boolean fromClient,
                              @EventData("event.detail.key") String key) {
        super(source, fromClient);
        //
        this.key = key;
    }


}
