package com.muyun.vaadin.antd.demo.view.flex;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.flex.Flex;
import com.vaadin.flow.router.Route;

/**
 * 自动换行。
 *
 * @author muyun
 */
@Route("demo/flex4")
public class FlexView4Wrap extends Flex {

    public FlexView4Wrap() {
        for (int i = 0; i < 24; i++) {
            Button btn = new Button("Primary")
                    .setType(ButtonType.PRIMARY);
            add(btn);
        }
        // Flex容器
        setWrap(true);
        setReactStyle(ReactStyle.of("width", "100%")
                                .set("height", "120px")
                                .set("borderRadius", "6px")
                                .set("border", "1px solid #40a9ff"));
    }
}
