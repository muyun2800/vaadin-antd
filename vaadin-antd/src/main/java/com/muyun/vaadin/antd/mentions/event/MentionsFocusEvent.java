package com.muyun.vaadin.antd.mentions.event;

import com.muyun.vaadin.antd.mentions.Mentions;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("mentionsFocus")
@Getter
@ToString
public class MentionsFocusEvent extends ComponentEvent<Mentions> {


    public MentionsFocusEvent(Mentions source, boolean fromClient) {
        super(source, fromClient);
    }


}
