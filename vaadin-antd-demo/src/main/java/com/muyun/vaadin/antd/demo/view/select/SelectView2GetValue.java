package com.muyun.vaadin.antd.demo.view.select;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.select.Select;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.demo.view.select.SelectViewUtils.getSelectOptions;

/**
 * @author muyun
 */
@Route("demo/select2")
@Slf4j
public class SelectView2GetValue extends Space {

    public SelectView2GetValue() {
        Select<String> select1 = new Select<>(String.class)
                .setOptions(getSelectOptions())
                .setReactStyle(ReactStyle.of("width", "120px"))
                .setPlaceholder("请选择");
        //
        Button button1 = new Button("获取值")
                .addClickListener(e -> log.info("getValue: " + select1.getValue()));
        //
        add(select1, button1);
        // Space容器
        setDirection(Direction.VERTICAL);
    }


}
