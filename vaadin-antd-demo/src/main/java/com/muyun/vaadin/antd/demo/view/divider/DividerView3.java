package com.muyun.vaadin.antd.demo.view.divider;

import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.divider.enums.DividerOrientation;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;

/**
 * 使用 plain 可以设置为更轻量的分割文字样式。
 *
 * @author muyun
 */
@Route("demo/divider3")
public class DividerView3 extends Div {

    String paragraphText =
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nonne merninisti licere mihi ista"
            + "    probare, quae sunt a te dicta? Refert tamen, quo modo.)";

    public DividerView3() {
        // 原生的html <p>
        Paragraph p1 = new Paragraph(paragraphText);
        //
        Divider divider1 = new Divider("Text")
                .setPlain(true);
        // 原生的html <p>
        Paragraph p2 = new Paragraph(paragraphText);
        //
        Divider divider2 = new Divider("Left Text")
                .setOrientation(DividerOrientation.LEFT)
                .setPlain(true);
        // 原生的html <p>
        Paragraph p3 = new Paragraph(paragraphText);
        //
        Divider divider3 = new Divider("Right Text")
                .setOrientation(DividerOrientation.RIGHT)
                .setPlain(true);

        //
        add(p1, divider1, p2, divider2, p3, divider3);
    }
}
