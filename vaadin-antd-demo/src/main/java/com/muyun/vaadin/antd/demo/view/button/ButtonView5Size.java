package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonSize;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 按钮有大、中、小三种尺寸。
 * 通过设置 size 为 large small 分别把按钮设为大、小尺寸。若不设置 size，则尺寸默认为中。
 *
 * @author muyun
 */
@Route("demo/button5")
public class ButtonView5Size extends Div {

    public ButtonView5Size() {
        Button btn1 = new Button("Large")
                .setSize(ButtonSize.LARGE);
        //
        Button btn2 = new Button("Middle")
                .setSize(ButtonSize.MIDDLE);
        //
        Button btn3 = new Button("Small")
                .setSize(ButtonSize.SMALL);
        //
        add(btn1, btn2, btn3);
        // 容器样式
        getStyle().set("display", "flex").set("gap", "20px");

    }
}
