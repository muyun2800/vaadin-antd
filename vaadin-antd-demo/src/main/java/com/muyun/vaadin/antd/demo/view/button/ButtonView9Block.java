package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * block 属性将使按钮适合其父宽度。 todo 要跟antd的一起使用才行
 *
 * @author muyun
 */
@Route("demo/button9")
public class ButtonView9Block extends Div {

    public ButtonView9Block() {
        Button btn1 = new Button("Primary")
                .setType(ButtonType.PRIMARY)
                .setBlock(true);
        //
        Button btn2 = new Button("Default")
                .setBlock(true);
        //
        Button btn3 = new Button("Dashed")
                .setText("dashed")
                .setBlock(true);
        //
        Button btn4 = new Button("disabled")
                .setDisabled(true)
                .setBlock(true);
        //
        Button btn5 = new Button("Text")
                .setType(ButtonType.TEXT)
                .setBlock(true);
        //
        Button btn6 = new Button("Link")
                .setType(ButtonType.LINK)
                .setBlock(true);
        //
        add(btn1, btn2, btn3, btn4, btn5, btn6);
        // div容器
        setWidth("100%");
    }


}
