package com.muyun.vaadin.antd.demo.view.select;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.select.Select;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

import static com.muyun.vaadin.antd.demo.view.select.SelectViewUtils.getSelectOptions;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/select1")
public class SelectView1 extends Space {

    ReactStyle selectStyle = ReactStyle.of("width", "120px");

    public SelectView1() {
        Select<String> select1 = new Select<>(String.class)
                .setOptions(getSelectOptions())
                .setReactStyle(selectStyle)
                .setValue("lucy");

        // disabled
        Select<String> select2 = new Select<>(String.class)
                .setOptions(getSelectOptions())
                .setReactStyle(selectStyle)
                .setDisabled(true);

        // loading
        Select<String> select3 = new Select<>(String.class)
                .setOptions(getSelectOptions())
                .setReactStyle(selectStyle)
                .setLoading(true);
        // allowClear
        Select<String> select4 = new Select<>(String.class)
                .setOptions(getSelectOptions())
                .setReactStyle(selectStyle)
                .setAllowClear(true)
                .setPlaceholder("请选择");
        //
        add(select1, select2, select3, select4);
        //
        setDirection(Direction.VERTICAL);
    }


}
