package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.input.Input;
import com.vaadin.flow.router.Route;

/**
 * Input 形态变体，可选 outlined filled borderless underlined 四种形态。
 *
 * @author muyun
 */
@Route("demo/input2")
public class InputView2Variant extends Flex {

    public InputView2Variant() {
        Input input1 = new Input()
                .setPlaceholder("Outlined");
        //
        Input input2 = new Input()
                .setPlaceholder("Filled")
                .setVariant(Variant.FILLED);
        //
        Input input3 = new Input()
                .setPlaceholder("Borderless")
                .setVariant(Variant.BORDERLESS);
        //
        Input input4 = new Input()
                .setPlaceholder("Underlined")
                .setVariant(Variant.UNDERLINED);
        //
        add(input1, input2, input3, input4);
        // Flex容器
        setVertical(true);
        setReactStyle(ReactStyle.of("width", "400px"));
    }
}
