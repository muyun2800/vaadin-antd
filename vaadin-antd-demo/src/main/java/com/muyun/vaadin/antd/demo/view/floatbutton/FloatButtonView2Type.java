package com.muyun.vaadin.antd.demo.view.floatbutton;

import com.muyun.vaadin.antd.button.FloatButton;
import com.muyun.vaadin.antd.button.enums.FloatButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 通过 type 改变悬浮按钮的类型。
 *
 * @author muyun
 */
@Route("demo/float-button2")
public class FloatButtonView2Type extends Div {

    public FloatButtonView2Type() {
        FloatButton button1 = new FloatButton()
                .setType(FloatButtonType.PRIMARY)
                // 这个比较特殊，只能使用 setReactStyle
                .setReactStyle(ReactStyle.of("inset-inline-end", "24px"))
                .setIcon(IconName.QUESTION_CIRCLE_OUTLINED);
        //
        FloatButton button2 = new FloatButton()
                .setType(FloatButtonType.DEFAULT)
                .setReactStyle(ReactStyle.of("inset-inline-end", "94px"))
                .setIcon(IconName.QUESTION_CIRCLE_OUTLINED);
        //
        add(button1, button2);
    }
}
