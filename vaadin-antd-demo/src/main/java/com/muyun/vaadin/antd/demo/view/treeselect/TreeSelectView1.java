package com.muyun.vaadin.antd.demo.view.treeselect;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.treeselect.TreeSelect;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.demo.view.treeselect.TreeSelectUtils.getItems;

/**
 * @author muyun
 */
@Route("demo/tree-select1")
@SuppressWarnings("java:S1199")
@Slf4j
public class TreeSelectView1 extends Div {

    public TreeSelectView1() {
        TreeSelect<String> treeSelect = new TreeSelect<>(String.class)
                .setPlaceholder("请选择")
                .setReactStyle(ReactStyle.of("width", "500px"))
                .setShowSearch(true)
                .setFilterTreeNode(true)
                .setAllowClear(true)
                .setTreeDefaultExpandAll(true)
                .setTreeData(getItems())
                .addChangeListener(event -> log.info("changeEvent = " + event))
                .addSelectListener(event -> log.info("SelectEvent = " + event));
        //
        add(treeSelect);
    }


}
