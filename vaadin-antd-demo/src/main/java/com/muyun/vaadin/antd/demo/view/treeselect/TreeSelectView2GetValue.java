package com.muyun.vaadin.antd.demo.view.treeselect;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.treeselect.TreeSelect;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.demo.view.treeselect.TreeSelectUtils.getItems;

/**
 * @author muyun
 */
@Route("demo/tree-select2")
@Slf4j
public class TreeSelectView2GetValue extends Space {

    public TreeSelectView2GetValue() {
        TreeSelect<String> treeSelect = new TreeSelect<>(String.class)
                .setPlaceholder("请选择")
                .setReactStyle(ReactStyle.of("width", "500px"))
                .setShowSearch(true)
                .setFilterTreeNode(true)
                .setAllowClear(true)
                .setTreeDefaultExpandAll(true)
                .setTreeLine(true)
                .setTreeIcon(true)
                .setTreeData(getItems())
                .addChangeListener(event -> log.info("changeEvent = " + event))
                .addSelectListener(event -> log.info("SelectEvent = " + event));
        //
        Button button = new Button("getValue", ButtonType.PRIMARY)
                .addClickListener(event -> {
                    log.info("getValue = {}", treeSelect.getValue());
                });

        //
        add(treeSelect, button);
    }


}
