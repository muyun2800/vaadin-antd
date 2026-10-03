package com.muyun.vaadin.antd.demo.view.image;

import com.muyun.vaadin.antd.image.Image;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 单击图像可以放大显示。
 *
 * @author muyun
 */
@Route("demo/image1")
@SuppressWarnings("java:S1199")
public class ImageView1 extends Div {

    public ImageView1() {
        Image image = new Image()
                .setWidth(200)
                .setSrc("https://zos.alipayobjects.com/rmsportal/jkjgkEfvpUPVyRjUImniVslZfWPnJuuZ.png")
                .setPreview(false)
                .addClickListener(event -> {
                    System.out.println("event = " + event);
                });
        //
        add(image);
    }
}
