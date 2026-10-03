package com.muyun.vaadin.antd.demo.view.tooltip;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.TooltipPlacement;
import com.muyun.vaadin.antd.tooltip.Tooltip;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/tooltip2")
@SuppressWarnings("java:S1199")
public class TooltipView2 extends Div {

    public TooltipView2() {
        Tooltip tooltip = new Tooltip()
                .setTitle("prompt text")
                .setPlacement(TooltipPlacement.RIGHT_BOTTOM);
        {
            Button button1 = new Button("Tooltip will show on mouse enter.");
            button1.setReactStyle(ReactStyle.of("height", "80px"));
            tooltip.add(button1);
            //
        }
        //
        add(tooltip);
        // 容器样式
        getStyle().setMarginLeft("200px").setMarginTop("200px");
    }
}
