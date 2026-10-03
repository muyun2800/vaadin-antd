package com.muyun.vaadin.antd.avatar.event;

import com.muyun.vaadin.antd.avatar.Avatar;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("avatarError")
@Getter
@ToString
public class AvatarErrorEvent extends ComponentEvent<Avatar> {


    public AvatarErrorEvent(Avatar source, boolean fromClient) {
        super(source, fromClient);
    }


}
