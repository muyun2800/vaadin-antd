package com.muyun.vaadin.antd.demo.view.watermark;

import com.muyun.vaadin.antd.watermark.Watermark;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/watermark1")
@SuppressWarnings("java:S1199")
public class WatermarkView1 extends Div {

    public WatermarkView1() {
        Watermark watermark = new Watermark()
                .setContent("Ant Design");
        // 子项
        {
            Div div = new Div();
            div.setHeight("800px");
            watermark.add(div);
        }
        add(watermark);

    }
}
