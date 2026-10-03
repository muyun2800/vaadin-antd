package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 移除两个汉字之间的空格
 * 我们默认在两个汉字之间添加空格，可以通过设置 autoInsertSpace 为 false 关闭。
 *
 * @author muyun
 */
@Route("demo/button10")
public class ButtonView10AutoInsertSpace extends Div {

    public ButtonView10AutoInsertSpace() {
        Button btn1 = new Button("确定")
                .setType(ButtonType.PRIMARY)
                .setAutoInsertSpace(false);
        //
        Button btn2 = new Button("确定")
                .setType(ButtonType.PRIMARY)
                .setAutoInsertSpace(true);
        //
        add(btn1, btn2);
    }
}
