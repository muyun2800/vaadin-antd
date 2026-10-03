package com.muyun.vaadin.antd.demo.view.select;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.select.Select;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.demo.view.select.SelectViewUtils.getSelectOptions;

/**
 * 展开后可对选项进行搜索, 比如输入 j, 它会过滤出jack
 *
 * @author muyun
 */
@Route("demo/select4")
@Slf4j
public class SelectView4Search extends Space {

    public SelectView4Search() {
        Select<String> select1 = new Select<>(String.class)
                .setOptions(getSelectOptions())
                .setReactStyle(ReactStyle.of("width", "200px"))
                .setPlaceholder("请选择")
                .setShowSearch(true)
                .setOptionLabelProp("label")
                .addSearchListener(e -> log.info("搜索的文本是: " + e.getSearchText()));
        //
        add(select1);
        // Space容器
        setDirection(Direction.VERTICAL);

    }


}
