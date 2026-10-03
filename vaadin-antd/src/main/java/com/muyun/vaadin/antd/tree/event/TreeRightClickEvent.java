package com.muyun.vaadin.antd.tree.event;

import com.muyun.vaadin.antd.tree.Tree;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeRightClick")
@Getter
@ToString
public class TreeRightClickEvent extends ComponentEvent<Tree> {


    public TreeRightClickEvent(Tree source, boolean fromClient) {
        super(source, fromClient);
    }


}
