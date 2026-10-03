package com.muyun.vaadin.antd.affix.event;


import com.muyun.vaadin.antd.affix.Affix;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("affixChange")
@Getter
@ToString
public class AffixChangeEvent extends ComponentEvent<Affix> {


    private Boolean affixed;

    public AffixChangeEvent(Affix source, boolean fromClient, @EventData("event.detail.value") Boolean affixed) {
        super(source, fromClient);
        this.affixed = affixed;
    }


}