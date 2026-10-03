package com.muyun.vaadin.antd.demo.view.watermark;

import com.muyun.vaadin.antd.watermark.Watermark;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 通过 content 设置 字符串数组 指定多行文字水印内容。
 *
 * @author muyun
 */
@Route("demo/watermark2")
@SuppressWarnings("java:S1199")
public class WatermarkView2Mutiline extends Div {

    public WatermarkView2Mutiline() {
        Watermark watermark = new Watermark()
                .setContent("Ant Design", "Happy Working");
        {
            Div div = new Div();
            div.setHeight("800px");
            watermark.add(div);
        }
        add(watermark);

    }
}
