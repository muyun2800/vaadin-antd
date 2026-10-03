package com.muyun.vaadin.antd.demo.view.flex;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.css.AlignItems;
import com.muyun.vaadin.antd.common.enums.css.JustifyContent;
import com.muyun.vaadin.antd.flex.Flex;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 设置对齐方式。
 *
 * @author muyun
 */
@Route("demo/flex2")
public class FlexView2Justify extends Div {

    public FlexView2Justify() {
        Flex flex1 = new Flex()
                .setVertical(false)
                .setReactStyle(new ReactStyle()
                        .setWidth("1000px")
                        .setHeight("120px")
                        .setBorderRadius("6px")
                        .setBorder("1px solid #40a9ff"));
        //
        for (int i = 0; i < 4; i++) {
            Button btn = new Button("Primary")
                    .setType(ButtonType.PRIMARY);
            flex1.add(btn);
        }
        //
        Div div2 = new Div();
        div2.setText("justify");
        //
        Flex flex2 = new Flex();
        {
            Button btn1 = new Button("flex-start 2")
                    .addClickListener(e -> flex1.setJustify(JustifyContent.FLEX_START));
            //
            Button btn2 = new Button("center 2")
                    .addClickListener(e -> flex1.setJustify(JustifyContent.CENTER));
            //
            Button btn3 = new Button("flex-end 2")
                    .addClickListener(e -> flex1.setJustify(JustifyContent.FLEX_END));
            //
            Button btn4 = new Button("space-between 2")
                    .addClickListener(e -> flex1.setJustify(JustifyContent.SPACE_BETWEEN));
            //
            Button btn5 = new Button("space-around 2")
                    .addClickListener(e -> flex1.setJustify(JustifyContent.SPACE_AROUND));
            //
            Button btn6 = new Button("space-evenly 2")
                    .addClickListener(e -> flex1.setJustify(JustifyContent.SPACE_EVENLY));
            //
            flex2.add(btn1, btn2, btn3, btn4, btn5, btn6);
        }

        //
        Div div3 = new Div();
        div3.setText("align");
        //
        Flex flex3 = new Flex();
        {
            Button btn1 = new Button("flex-start 3")
                    .addClickListener(e -> flex1.setAlign(AlignItems.FLEX_START));
            //
            Button btn2 = new Button("center 3")
                    .addClickListener(e -> flex1.setAlign(AlignItems.CENTER));
            //
            Button btn3 = new Button("flex-end 3")
                    .addClickListener(e -> flex1.setAlign(AlignItems.FLEX_END));
            //
            flex3.add(btn1, btn2, btn3);
        }
        //
        add(flex1);
        add(div2, flex2);
        add(div3, flex3);
    }
}
