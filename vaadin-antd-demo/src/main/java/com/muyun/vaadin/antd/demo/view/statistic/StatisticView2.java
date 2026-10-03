package com.muyun.vaadin.antd.demo.view.statistic;

import com.muyun.vaadin.antd.grid.Col;
import com.muyun.vaadin.antd.grid.Row;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.statistic.Statistic;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 通过前缀和后缀添加单位。
 *
 * @author muyun
 */
@Route("demo/statistic2")
@SuppressWarnings("java:S1199")
public class StatisticView2 extends Div {

    public StatisticView2() {
        Row row = new Row(List.of(16, 16));
        {
            Col col1 = new Col(12);
            {
                Statistic statistic1 = new Statistic(1128d, "Feedback")
                        .setPrefix(Icon.of("LikeOutlined"));
                col1.add(statistic1);
            }
            //
            Col col2 = new Col(12);
            {
                Statistic statistic = new Statistic(93d, "Unmerged")
                        .setSuffix("/ 100");
                col2.add(statistic);
            }
            //
            row.add(col1, col2);
        }
        //
        add(row);


    }
}
