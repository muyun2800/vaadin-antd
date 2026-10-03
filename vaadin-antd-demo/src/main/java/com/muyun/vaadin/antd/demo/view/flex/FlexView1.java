package com.muyun.vaadin.antd.demo.view.flex;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.flex.Flex;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/flex1")
public class FlexView1 extends Div {


    public FlexView1() {
        Flex layout1 = new Flex()
                .setGap("middle")
                .setVertical(true);
        // 添加4个子元素，偶数个背景色为蓝色1，奇数个背景色为蓝色2
        for (int i = 0; i < 4; i++) {
            Div div = new Div();
            String backgroundColor = i % 2 == 0 ? "#1677ff" : "#1677ffbf";
            div.getStyle().setBackgroundColor(backgroundColor);
            div.getStyle().setWidth("25%");
            div.getStyle().setHeight("54px");
            layout1.add(div);
        }

        //
        Button btn1 = new Button("水平")
                .addClickListener(e -> layout1.setVertical(false));
        //
        Button btn2 = new Button("垂直")
                .addClickListener(e -> layout1.setVertical(true));
        //
        add(layout1, btn1, btn2);
    }
}
