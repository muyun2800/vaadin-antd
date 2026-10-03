package com.muyun.vaadin.antd.demo.view.select;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.select.MultiSelect;
import com.muyun.vaadin.antd.select.enums.SelectMode;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import static com.muyun.vaadin.antd.demo.view.select.SelectViewUtils.getSelectOptions;

/**
 * @author muyun
 */
@Route("demo/select3")
@Slf4j
public class SelectView3Multiple extends Space {

    public SelectView3Multiple() {

        MultiSelect<String> select1 = new MultiSelect<>(String.class)
                .setOptions(getSelectOptions())
                .setReactStyle(ReactStyle.of("width", "400px"))
                .setMode(SelectMode.TAGS)
                .setAllowClear(true)
                .setPlaceholder("请选择")
                .addChangeListener(e -> log.info("Change event: " + e.getValue()))
                .addSearchListener(e -> log.info("Search event: " + e.getSearchText()));
        // 设置默认值
        select1.setValue(List.of("lucy", "Yiminghe"));
        //
        Button button1 = new Button("获取值(返回List)")
                // 如果是多选，要使用 getValueList
                .addClickListener(e -> {
                    // log.info("getValueList: " + select1.getValueList())
                    log.info("getValue: " + select1.getValue());
                    log.info("getValue size: " + select1.getValue().size());
                });
        //
        add(select1, button1);
        // Space容器
        setDirection(Direction.VERTICAL);

    }


}
