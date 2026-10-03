package com.muyun.vaadin.antd.tree.event;

import com.muyun.vaadin.antd.tree.Tree;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeDragEnter")
@Getter
@ToString
public class TreeDragEnterEvent extends ComponentEvent<Tree> {


    public TreeDragEnterEvent(Tree source, boolean fromClient) {
        super(source, fromClient);
    }


}
