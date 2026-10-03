package com.muyun.vaadin.antd.demo.view.icon;

import com.muyun.vaadin.antd.icon.Icon;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 双色图标可以通过 twoToneColor 属性设置主题色。
 *
 * @author muyun
 */
@Route("demo/icon2")
public class IconView2 extends Div {

    public IconView2() {
        Icon icon1 = Icon.of("SmileTwoTone");
        //
        Icon icon2 = Icon.of("HeartTwoTone")
                         .setTwoToneColor("#eb2f96");
        //
        Icon icon3 = Icon.of("CheckCircleTwoTone")
                         .setTwoToneColor("#52c41a");

        add(icon1, icon2, icon3);
    }


}
