package com.muyun.vaadin.antd.demo.view.statistic;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.grid.Col;
import com.muyun.vaadin.antd.grid.Row;
import com.muyun.vaadin.antd.statistic.Statistic;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 简单的展示。
 *
 * @author muyun
 */
@Route("demo/statistic1")
@SuppressWarnings("java:S1199")
public class StatisticView1 extends Div {

    public StatisticView1() {
        Row row = new Row(List.of(16, 16));
        {
            Col col1 = new Col(12)
                    .add(new Statistic(112893d, "Active Users"));
            //
            Col col2 = new Col(12);
            {
                Statistic statistic = new Statistic(112893d, "Account Balance (CNY)")
                        .setPrecision(2);
                //
                Button button1 = new Button("Recharge", ButtonType.PRIMARY)
                        .setReactStyle(ReactStyle.of("marginTop", "16px"));
                col2.add(statistic, button1);
            }
            //
            Col col3 = new Col(12);
            {
                Statistic statistic = new Statistic(112893d, "Active Users")
                        .setLoading(true);
                col3.add(statistic);
            }
            //
            row.add(col1, col2, col3);
        }
        //
        add(row);
    }
}
