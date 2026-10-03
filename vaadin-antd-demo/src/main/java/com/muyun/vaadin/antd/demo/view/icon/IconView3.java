package com.muyun.vaadin.antd.demo.view.icon;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.icon.FullScreenIcon;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/icon3")
public class IconView3 extends Div {

    public IconView3() {
        FullScreenIcon icon = new FullScreenIcon()
                .setReactStyle(ReactStyle.of("color", "red")
                                         .setFontSize("50px")
                );
        add(icon);
    }


}
