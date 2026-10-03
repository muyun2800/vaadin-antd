package com.muyun.vaadin.antd.demo.view.floatbutton;

import com.muyun.vaadin.antd.button.FloatButton;
import com.muyun.vaadin.antd.button.enums.FloatButtonShape;
import com.muyun.vaadin.antd.button.enums.FloatButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 通过 shape 设置不同的形状。
 *
 * @author muyun
 */
@Route("demo/float-button3")
public class FloatButtonView3Shape extends Div {

    public FloatButtonView3Shape() {
        FloatButton button1 = new FloatButton()
                .setType(FloatButtonType.PRIMARY)
                .setShape(FloatButtonShape.CIRCLE)
                .setReactStyle(ReactStyle.of("inset-inline-end", "94px"))
                .setIcon(IconName.CUSTOMER_SERVICE_OUTLINED);
        //
        FloatButton button2 = new FloatButton()
                .setType(FloatButtonType.PRIMARY)
                .setShape(FloatButtonShape.SQUARE)
                .setReactStyle(ReactStyle.of("inset-inline-end", "24px"))
                .setIcon(IconName.CUSTOMER_SERVICE_OUTLINED);
        //
        add(button1, button2);
    }
}
