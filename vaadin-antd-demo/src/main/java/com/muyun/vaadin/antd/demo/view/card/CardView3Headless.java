package com.muyun.vaadin.antd.demo.view.card;

import com.muyun.vaadin.antd.card.Card;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 只包含内容区域。
 *
 * @author muyun
 */
@Route("demo/card3")
public class CardView3Headless extends Div {

    public CardView3Headless() {
        Card card1 = new Card()
                .setReactStyle(ReactStyle.of("width", "300px"))
                .add(new Div("Card content 1"),
                        new Div("Card content 2"),
                        new Div("Card content 3"));
        //
        add(card1);
    }
}
