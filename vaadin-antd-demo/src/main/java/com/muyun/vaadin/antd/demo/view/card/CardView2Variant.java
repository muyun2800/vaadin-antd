package com.muyun.vaadin.antd.demo.view.card;

import com.muyun.vaadin.antd.card.Card;
import com.muyun.vaadin.antd.card.enums.CardVariant;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 在灰色背景上使用无边框的卡片。
 *
 * @author muyun
 */
@Route("demo/card2")
public class CardView2Variant extends Div {

    public CardView2Variant() {
        Card card1 = new Card()
                .setTitle("Card title")
                .setVariant(CardVariant.BORDERLESS)
                .setReactStyle(ReactStyle.of("width", "300px"))
                .add(new Div("Card content1"),
                        new Div("Card content2"),
                        new Div("Card content3"));
        //
        add(card1);
    }
}
