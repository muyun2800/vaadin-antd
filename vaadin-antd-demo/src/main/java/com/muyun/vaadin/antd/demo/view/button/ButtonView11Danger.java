package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 在 4.0 之后，危险成为一种按钮属性而不是按钮类型。
 *
 * @author muyun
 */
@Route("demo/button11")
public class ButtonView11Danger extends Div {

    public ButtonView11Danger() {
        Button btn1 = new Button("Primary")
                .setType(ButtonType.PRIMARY)
                .setDanger(true);
        //
        Button btn2 = new Button("Default")
                .setDanger(true);
        //
        Button btn3 = new Button("Dashed")
                .setType(ButtonType.DASHED)
                .setDanger(true);
        //
        Button btn4 = new Button("Text")
                .setType(ButtonType.TEXT)
                .setDanger(true);
        //
        Button btn5 = new Button("Link")
                .setType(ButtonType.LINK)
                .setDanger(true);
        //
        add(btn1, btn2, btn3, btn4, btn5);

    }
}
