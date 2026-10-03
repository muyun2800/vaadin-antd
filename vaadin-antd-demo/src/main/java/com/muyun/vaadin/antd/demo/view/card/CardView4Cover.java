package com.muyun.vaadin.antd.demo.view.card;

import com.muyun.vaadin.antd.card.Card;
import com.muyun.vaadin.antd.card.CardMeta;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.image.Image;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * cover。可以利用 Card.Meta 支持更灵活的内容。
 *
 * @author muyun
 */
@Route("demo/card4")
public class CardView4Cover extends Div {

    public CardView4Cover() {
        Card card1 = new Card()
                .setReactStyle(ReactStyle.of("width", "240px"))
                .setHoverable(true)
                .setCover(new Image("https://os.alipayobjects.com/rmsportal/QBnOOoLaAfKPirc.png", "example")
                        .setReactStyle(ReactStyle.of("width", "100%")))
                .add(new CardMeta()
                        .setTitle("Card title")
                        .setDescription("This is the description"));
        //
        add(card1);
    }
}
