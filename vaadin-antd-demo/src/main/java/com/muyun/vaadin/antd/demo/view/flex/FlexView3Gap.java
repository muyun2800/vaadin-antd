package com.muyun.vaadin.antd.demo.view.flex;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.flex.Flex;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 使用 gap 设置元素之间的间距，预设了 small、middle、large 三种尺寸，也可以自定义间距。
 *
 * @author muyun
 */
@Route("demo/flex3")
public class FlexView3Gap extends Div {


    public FlexView3Gap() {
        Flex flex1 = new Flex()
                .setVertical(false)
                .setReactStyle(ReactStyle.of("width", "1000px")
                                         .set("height", "120px")
                                         .set("border-radius", "6px")
                                         .set("border", "1px solid #40a9ff"));
        // flex子项
        {
            for (int i = 0; i < 4; i++) {
                Button btn = new Button("Primary")
                        .setType(ButtonType.PRIMARY);
                flex1.add(btn);
            }
        }
        //
        Flex flex2 = new Flex();
        {
            Button btn1 = new Button("small")
                    .addClickListener(e -> flex1.setGap("small"));
            //
            Button btn2 = new Button("middle")
                    .addClickListener(e -> flex1.setGap("middle"));
            //
            Button btn3 = new Button("large")
                    .addClickListener(e -> flex1.setGap("large"));
            //
            Button btn4 = new Button("customize(20)")
                    .addClickListener(e -> flex1.setGap(20));
            //
            Button btn5 = new Button("customize(50)")
                    .addClickListener(e -> flex1.setGap(50));
            //
            flex2.add(btn1, btn2, btn3, btn4, btn5);
        }
        //
        add(flex1, flex2);
    }
}
