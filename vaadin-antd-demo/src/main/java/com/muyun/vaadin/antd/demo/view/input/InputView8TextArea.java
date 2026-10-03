package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.input.InputTextArea;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/input8")
public class InputView8TextArea extends Flex {

    public InputView8TextArea() {
        InputTextArea input1 = new InputTextArea()
                .setPlaceholder("TextArea")
                .setRows(4);
        input1.addChangeListener(event -> {
            System.out.println("event:" + event);
            System.out.println("input1.getValue():" + input1.getValue());
        });
        //
        InputTextArea input2 = new InputTextArea()
                .setPlaceholder(" maxLength is 6")
                .setRows(4)
                .setMaxLength(6);
        //
        InputTextArea input3 = new InputTextArea()
                .setPlaceholder(" maxLength is 6")
                .setAutoSize(true);


        //
        add(input1, input2, input3);

        // Flex容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setGap(20);
        setVertical(true);
    }
}
