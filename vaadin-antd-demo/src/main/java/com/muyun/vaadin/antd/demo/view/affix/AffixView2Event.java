package com.muyun.vaadin.antd.demo.view.affix;

import com.muyun.vaadin.antd.affix.Affix;
import com.muyun.vaadin.antd.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 可以获得是否固定的状态。
 *
 * @author muyun
 */
@Route("demo/affix2")
@SuppressWarnings("java:S1199")
@Slf4j
public class AffixView2Event extends Div {


    public AffixView2Event() {
        Affix affix1 = new Affix()
                .addChangeListener(event -> log.info("event = " + event));
        {
            Button button1 = new Button("5px to affix top")
                    .addClickListener(event -> affix1.setOffsetTop(5));
            affix1.add(button1);
        }
        //
        Div div1 = new Div();
        div1.setHeight("1000px");
        div1.getStyle().setBackground("cyan");
        //
        add(affix1, div1);
    }
}
