package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.input.Input;
import com.vaadin.flow.router.Route;

/**
 * 自定义状态。使用 status 为 Input 添加状态，可选 error 或者 warning。
 *
 * @author muyun
 */
@Route("demo/input6")
public class InputView6Status extends Flex {

    public InputView6Status() {
        Input input1 = new Input()
                .setPlaceholder("Error")
                .setStatus(InputStatus.ERROR);
        //
        Input input2 = new Input()
                .setPlaceholder("Warning")
                .setStatus(InputStatus.WARNING);
        //
        Input input3 = new Input()
                .setPlaceholder("Error with prefix")
                .setStatus(InputStatus.ERROR)
                .setPrefix(new Icon("ClockCircleOutlined"));
        //
        Input input4 = new Input()
                .setPlaceholder("Warning with prefix")
                .setStatus(InputStatus.WARNING)
                .setPrefix(new Icon("ClockCircleOutlined"));
        //
        add(input1, input2, input3, input4);
        // Flex容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setGap(12);
        setVertical(true);

    }
}
