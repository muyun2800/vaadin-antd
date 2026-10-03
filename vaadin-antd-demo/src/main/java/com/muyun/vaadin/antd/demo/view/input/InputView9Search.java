package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.input.InputSearch;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 搜索框 loading
 *
 * @author muyun
 */
@Route("demo/input9")
@Slf4j
public class InputView9Search extends Flex {

    public InputView9Search() {
        InputSearch input1 = new InputSearch()
                .setPlaceholder("input search  default")
                .addChangeListener(event -> {
                    log.info("change event:{}", event);
                })
                .addSearchListener(event -> {
                    log.info("search event:{}", event);
                });


        //

        InputSearch input2 = new InputSearch()
                .setPlaceholder("input search text EnterButton")
                .setEnterButton(true);
        //
        InputSearch input3 = new InputSearch()
                .setPlaceholder("input search text EnterButton")
                .setloading(true)
                .setEnterButton(true);
        //
        InputSearch input4 = new InputSearch()
                .setPlaceholder("input search text EnterButton Text")
                .setEnterButton("Search")
                .setSize(SizeType.LARGE);
        //
        add(input1, input2, input3, input4);
        // Flex容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setGap(20);
        setVertical(true);
    }
}
