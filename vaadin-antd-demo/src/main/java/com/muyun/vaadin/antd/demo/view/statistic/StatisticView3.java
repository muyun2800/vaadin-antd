package com.muyun.vaadin.antd.demo.view.statistic;

import com.muyun.vaadin.antd.card.Card;
import com.muyun.vaadin.antd.card.enums.CardVariant;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.grid.Col;
import com.muyun.vaadin.antd.grid.Row;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.statistic.Statistic;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/statistic3")
@SuppressWarnings("java:S1199")
public class StatisticView3 extends Div {

    public StatisticView3() {
        Row row = new Row(List.of(16, 16));
        {
            Col col1 = new Col(12);
            {
                Card card = new Card()
                        .setVariant(CardVariant.BORDERLESS)
                        .add(getStatistic1());
                col1.add(card);
            }
            Col col2 = new Col(12);
            {
                Card card = new Card()
                        .setVariant(CardVariant.BORDERLESS)
                        .add(getStatistic2());
                col2.add(card);
            }
            row.add(col1, col2);
        }
        //
        add(row);
        // 容器样式
        getStyle().setWidth("800px")
                  .setHeight("1000px")
                  .setPadding("20px")
                  .setBackgroundColor("#f0f2f5");

    }

    private static Statistic getStatistic2() {
        Statistic statistic1 = new Statistic(9.3, "Idle");
        statistic1.setPrecision(2);
        statistic1.setReactStyle(ReactStyle.of("color", "#cf1322"));
        statistic1.setPrefix(new Icon("ArrowDownOutlined"));
        statistic1.setSuffix("%");
        return statistic1;
    }

    private static Statistic getStatistic1() {
        Statistic statistic1 = new Statistic(11.28, "Active")
                .setPrecision(2)
                .setPrefix(new Icon("ArrowUpOutlined"))
                .setSuffix("%")
                .setReactStyle(ReactStyle.of("color", "#3f8600"));
        return statistic1;
    }
}
