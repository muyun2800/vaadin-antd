package com.muyun.vaadin.antd.demo.view.watermark;

import com.muyun.vaadin.antd.watermark.Watermark;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 通过 image 指定图片地址。为保证图片高清且不被拉伸，请设置 width 和 height, 并上传至少两倍的宽高的 logo 图片地址。
 *
 * @author muyun
 */
@Route("demo/watermark3")
@SuppressWarnings("java:S1199")
public class WatermarkView3Image extends Div {

    public WatermarkView3Image() {
        Watermark watermark = new Watermark()
                .setHeight(30)
                .setWidth(130)
                .setImage("https://mdn.alipayobjects.com/huamei_7uahnr/afts/img/A*lkAoRbywo0oAAAAAAAAAAAAADrJ8AQ/original");
        {
            Div div = new Div();
            div.setHeight("800px");
            watermark.add(div);
        }
        //
        add(watermark);

    }
}
