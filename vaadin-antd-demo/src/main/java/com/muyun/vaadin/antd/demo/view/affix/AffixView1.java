package com.muyun.vaadin.antd.demo.view.affix;

import com.muyun.vaadin.antd.affix.Affix;
import com.muyun.vaadin.antd.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/affix1")
@SuppressWarnings("java:S1199")
public class AffixView1 extends Div {
    public AffixView1() {
        Affix affix1 = new Affix();
        {
            Button button1 = new Button("Affix top")
                    .addClickListener(event -> affix1.setOffsetTop(5));
            affix1.add(button1);
        }
        //
        Div div1 = new Div();
        div1.setHeight("1000px");
        div1.getStyle().setBackground("cyan");
        //
        Affix affix2 = new Affix();
        {
            Button button2 = new Button("Affix bottom")
                    .addClickListener(event -> affix2.setOffsetBottom(110));
            affix2.add(button2);
        }
        //
        Div div2 = new Div();
        div2.setHeight("1000px");
        div2.getStyle().setBackground("cyan");
        //
        add(affix1, div1, affix2, div2);
    }
}
