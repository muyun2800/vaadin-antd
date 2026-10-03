package com.muyun.vaadin.antd.demo.view.card;

import com.muyun.vaadin.antd.card.Card;
import com.muyun.vaadin.antd.card.CardGrid;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 一种常见的卡片内容区隔模式。
 *
 * @author muyun
 */
@Route("demo/card5")
public class CardView5Grid extends Div {

    public CardView5Grid() {
        Card card1 = new Card()
                .setTitle("Card Title");

        // 添加 CardGrid
        {
            CardGrid cardGrid1 = createCardGrid();
            CardGrid cardGrid2 = createCardGrid()
                    .setHoverable(false);
            CardGrid cardGrid3 = createCardGrid();
            CardGrid cardGrid4 = createCardGrid();
            CardGrid cardGrid5 = createCardGrid();
            CardGrid cardGrid6 = createCardGrid();
            CardGrid cardGrid7 = createCardGrid();
            //
            card1.add(cardGrid1, cardGrid2, cardGrid3, cardGrid4, cardGrid5, cardGrid6, cardGrid7);
        }
        //
        add(card1);
    }

    /**
     * @return
     */
    private CardGrid createCardGrid() {
        CardGrid cardGrid1 = new CardGrid()
                .setReactStyle(ReactStyle.of("width", "25%")
                                         .set("text-align", "center"))
                .add(new Div("Content"));
        return cardGrid1;
    }
}
