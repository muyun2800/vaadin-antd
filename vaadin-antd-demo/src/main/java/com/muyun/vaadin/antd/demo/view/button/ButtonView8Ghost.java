package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 幽灵按钮将按钮的内容反色，背景变为透明，常用在有色背景上。
 *
 * @author muyun
 */
@Route("demo/button8")
public class ButtonView8Ghost extends Space {

    public ButtonView8Ghost() {
        Button btn1 = new Button("Primary")
                .setType(ButtonType.PRIMARY)
                .setGhost(true);
        //
        Button btn2 = new Button("ghost")
                .setGhost(true);
        //
        Button btn3 = new Button("Dashed")
                .setText("dashed")
                .setGhost(true);
        //
        Button btn4 = new Button("Danger")
                .setText("primary")
                .setDanger(true)
                .setGhost(true);
        //
        add(btn1, btn2, btn3, btn4);
        // 容器演示
        setReactStyle(new ReactStyle().setBackgroundColor("rgb(190, 200, 200)"));

    }
}
