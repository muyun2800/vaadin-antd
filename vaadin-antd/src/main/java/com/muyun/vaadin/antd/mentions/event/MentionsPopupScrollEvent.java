package com.muyun.vaadin.antd.mentions.event;

import com.muyun.vaadin.antd.mentions.Mentions;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("mentionsPopupScroll")
@Getter
@ToString
public class MentionsPopupScrollEvent extends ComponentEvent<Mentions> {


    public MentionsPopupScrollEvent(Mentions source, boolean fromClient) {
        super(source, fromClient);
    }


}
