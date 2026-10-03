package com.muyun.vaadin.antd.demo.view.image;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.image.Image;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 大图使用 placeholder 渐进加载。
 *
 * @author muyun
 */
@Route("demo/image3")
@SuppressWarnings("java:S1199")
public class ImageView3Placeholder extends Div {

    public ImageView3Placeholder() {
        Image image = new Image()
                .setWidth(200)
                .setSrc("https://zos.alipayobjects.com/rmsportal/jkjgkEfvpUPVyRjUImniVslZfWPnJuuZ.png?0");
        //
        {
            Image placeholder = new Image()
                    .setPreview(false)
                    .setSrc("https://zos.alipayobjects.com/rmsportal/jkjgkEfvpUPVyRjUImniVslZfWPnJuuZ.png?x-oss-process=image/blur,r_50,s_50/quality,q_1/resize,m_mfit,h_200,w_200")
                    .setWidth(200);
            image.setPlaceholder(placeholder);
        }
        //
        Button button = new Button("Reload", ButtonType.PRIMARY)
                .addClickListener(e -> {
                    long random = System.currentTimeMillis();
                    image.setSrc("https://zos.alipayobjects.com/rmsportal/jkjgkEfvpUPVyRjUImniVslZfWPnJuuZ.png?" + random);
                });
        //
        add(image, button);
    }

}
