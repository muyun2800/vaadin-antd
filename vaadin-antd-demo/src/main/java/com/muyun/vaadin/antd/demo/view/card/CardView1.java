package com.muyun.vaadin.antd.demo.view.card;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.card.Card;
import com.muyun.vaadin.antd.card.enums.CardSize;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.demo.util.StyleUtils;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 包含标题、内容、操作区域。 包含标题、内容、操作区域。
 *
 * @author muyun
 */
@Route("demo/card1")
@Slf4j
public class CardView1 extends Space {

    public CardView1() {
        Card card1 = new Card()
                .setTitle("Default size card")
                .setExtra(new Anchor("https://www.baidu.com", "More"))
                .setReactStyle(ReactStyle.of("width", "300px"))
                .add(new Div("Card content1"),
                        new Div("Card content2"),
                        new Div("Card content3"))
                .addTabChangeListener(event -> {
                    log.info("Tab Change Event: {}", event);
                });
        //
        Card card2 = new Card()
                .setSize(CardSize.SMALL)
                .setTitle("Small size card")
                .setReactStyle(ReactStyle.of("width", "300px"))
                .add(new Div("Card content4"),
                        new Div("Card content5"),
                        new Div("Card content6"));
        // 无title
        Card card3 = new Card()
                .setTitle(false)
                .setReactStyle(ReactStyle.of("width", "300px"))
                .add(new Div("Card content4"),
                        new Div("Card content5"),
                        new Div("Card content6"));
        //
        Button button = new Button("获取当前活动的Tab")
                .addClickListener(event -> {
                    log.info("ActiveTabKey：{}", card1.getActiveTabKey());
                });


        //
        add(card1, card2, card3, button);
        // Space容器配置
        StyleUtils.setViewStyle(this);
    }
}
