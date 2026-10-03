package com.muyun.vaadin.antd.demo.view.divider;

import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.divider.enums.DividerType;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 使用 type="vertical" 设置为行内的垂直分割线。
 *
 * @author muyun
 */
@Route("demo/divider4")
public class DividerView4 extends Div {

    public DividerView4() {
        // h5原生 <a>
        Anchor a1 = new Anchor();
        a1.setText("Text");
        //
        Divider divider1 = new Divider("Text")
                .setType(DividerType.VERTICAL);
        // h5原生 <a>
        Anchor a2 = new Anchor("#", "Link");
        //
        Divider divider2 = new Divider("Text")
                .setType(DividerType.VERTICAL);
        // h5原生 <a>
        Anchor a3 = new Anchor("#", "Link");
        //
        Divider divider3 = new Divider("Text")
                .setType(DividerType.VERTICAL);
        //
        add(a1, divider1, a2, divider2, a3, divider3);
    }
}
