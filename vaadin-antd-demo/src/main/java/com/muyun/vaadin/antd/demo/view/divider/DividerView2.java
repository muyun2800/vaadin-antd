package com.muyun.vaadin.antd.demo.view.divider;

import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.divider.enums.DividerOrientation;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;

/**
 * 分割线中带有文字，可以用 orientation 指定文字位置。
 *
 * @author muyun
 */
@Route("demo/divider2")
public class DividerView2 extends Div {
    String paragraphText =
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nonne merninisti licere mihi ista"
            + "    probare, quae sunt a te dicta? Refert tamen, quo modo.)";

    public DividerView2() {
        // 原生的html <p>
        Paragraph p1 = new Paragraph(paragraphText);
        Divider divider1 = new Divider("Text");
        // 原生的html <p>
        Paragraph p2 = new Paragraph(paragraphText);
        //
        Divider divider2 = new Divider("Left Text")
                .setOrientation(DividerOrientation.LEFT);
        // 原生的html <p>
        Paragraph p3 = new Paragraph(paragraphText);
        //
        Divider divider3 = new Divider("Right Text")
                .setOrientation(DividerOrientation.RIGHT);
        // 原生的html <p>
        Paragraph p4 = new Paragraph(paragraphText);
        //
        Divider divider4 = new Divider("Left Text with 0 orientationMargin")
                .setOrientation(DividerOrientation.LEFT)
                .setOrientationMargin("0px");
        // 原生的html <p>
        Paragraph p5 = new Paragraph(paragraphText);
        //
        Divider divider5 = new Divider(" Right Text with 50px orientationMargin")
                .setOrientation(DividerOrientation.RIGHT)
                .setOrientationMargin("50px");
        //
        add(p1, divider1, p2, divider2, p3, divider3, p4, divider4, p5, divider5);
    }
}
