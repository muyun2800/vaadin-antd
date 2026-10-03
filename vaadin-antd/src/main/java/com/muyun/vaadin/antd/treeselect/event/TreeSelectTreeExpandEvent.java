package com.muyun.vaadin.antd.treeselect.event;

import com.muyun.vaadin.antd.treeselect.BaseTreeSelect;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeSelectTreeExpand")
@Getter
@ToString
public class TreeSelectTreeExpandEvent extends ComponentEvent<BaseTreeSelect> {


    public TreeSelectTreeExpandEvent(BaseTreeSelect source, boolean fromClient) {
        super(source, fromClient);
    }


}
