package com.muyun.vaadin.antd.demo.view.divider;

import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.divider.enums.DividerType;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;

/**
 * 默认为水平分割线
 *
 * @author muyun
 */
@Route("demo/divider1")
public class DividerView1 extends Div {
    String paragraphText =
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nonne merninisti licere mihi ista"
            + "    probare, quae sunt a te dicta? Refert tamen, quo modo.)";

    public DividerView1() {
        // 原生的html <p>
        Paragraph p1 = new Paragraph(paragraphText);
        //
        Divider divider1 = new Divider();
        // 原生的html <p>
        Paragraph p2 = new Paragraph(paragraphText);
        //
        Divider divider2 = new Divider()
                .setType(DividerType.HORIZONTAL);
        // 原生的html <p>
        Paragraph p3 = new Paragraph(paragraphText);
        //
        add(p1, divider1, p2, divider2, p3);
    }
}
