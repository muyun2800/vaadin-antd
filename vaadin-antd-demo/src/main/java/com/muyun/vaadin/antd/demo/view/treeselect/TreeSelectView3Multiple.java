package com.muyun.vaadin.antd.demo.view.treeselect;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.treeselect.MultiTreeSelect;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import static com.muyun.vaadin.antd.demo.view.treeselect.TreeSelectUtils.getItems2;

/**
 * @author muyun
 */
@Route("demo/tree-select3")
@Slf4j
public class TreeSelectView3Multiple extends Space {

    public TreeSelectView3Multiple() {


        MultiTreeSelect<Long> treeSelect = new MultiTreeSelect<>(Long.class)
                .setPlaceholder("请选择")
                .setReactStyle(ReactStyle.of("width", "500px"))
                .setShowSearch(true)
                .setFilterTreeNode(true)
                .setAllowClear(true)
                .setTreeDefaultExpandAll(true)
                // 多选
                .setTreeLine(true)
                .setTreeIcon(true)
                .setTreeData(getItems2())
                .addChangeListener(event -> log.info("changeEvent = " + event))
                .addSelectListener(event -> log.info("SelectEvent = " + event));
        //
        Button button = new Button("getValue", ButtonType.PRIMARY)
                .addClickListener(event -> {
                    List<Long> values = treeSelect.getValue();
                    log.info("getValue = {}", values);
                });
        //
        add(treeSelect, button);


    }


}
