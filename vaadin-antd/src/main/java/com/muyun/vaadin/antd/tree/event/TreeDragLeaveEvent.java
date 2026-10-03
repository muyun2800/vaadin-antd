package com.muyun.vaadin.antd.tree.event;

import com.muyun.vaadin.antd.tree.Tree;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeDragLeave")
@Getter
@ToString
public class TreeDragLeaveEvent extends ComponentEvent<Tree> {


    public TreeDragLeaveEvent(Tree source, boolean fromClient) {
        super(source, fromClient);
    }


}
