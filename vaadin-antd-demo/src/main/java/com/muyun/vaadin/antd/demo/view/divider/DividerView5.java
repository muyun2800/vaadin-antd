package com.muyun.vaadin.antd.demo.view.divider;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.divider.enums.DividerVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;

/**
 * 分隔线默认为 solid（实线）变体。您可以将其更改为 dashed（虚线）或 dotted（点线）。
 *
 * @author muyun
 */
@Route("demo/divider5")
public class DividerView5 extends Div {

    String paragraphText =
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nonne merninisti licere mihi ista"
            + "    probare, quae sunt a te dicta? Refert tamen, quo modo.)";

    ReactStyle dividerStyle = ReactStyle.of("border-color", "#7cb305");

    public DividerView5() {
        // 原生的html <p>
        Paragraph p1 = new Paragraph(paragraphText);
        //
        Divider divider1 = new Divider("Solid");
        //
        divider1.setReactStyle(dividerStyle);
        // 原生的html <p>
        Paragraph p2 = new Paragraph(paragraphText);
        //
        Divider divider2 = new Divider("Dotted")
                .setVariant(DividerVariant.DASHED)
                .setReactStyle(dividerStyle);
        // 原生的html <p>
        Paragraph p3 = new Paragraph(paragraphText);
        //
        Divider divider3 = new Divider("Dashed")
                .setVariant(DividerVariant.DASHED)
                .setReactStyle(dividerStyle);
        //
        add(p1, divider1, p2, divider2, p3, divider3);
    }
}
