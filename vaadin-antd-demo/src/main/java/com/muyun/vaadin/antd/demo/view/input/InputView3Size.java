package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.input.Input;
import com.vaadin.flow.router.Route;

/**
 * 输入框定义了三种尺寸（大、默认、小），高度分别为 40px、32px 和 24px。
 *
 * @author muyun
 */
@Route("demo/input3")
public class InputView3Size extends Flex {
    public InputView3Size() {
        Input input1 = new Input()
                .setPlaceholder("large size")
                .setSize(SizeType.LARGE);
        Input input2 = new Input()
                .setPlaceholder("default size");
        //
        Input input3 = new Input()
                .setPlaceholder("small size")
                .setSize(SizeType.LARGE);
        //
        add(input1, input2, input3);
        // Flex容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setVertical(true);
        setGap(20);
    }
}
