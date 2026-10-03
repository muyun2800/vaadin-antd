package com.muyun.vaadin.antd.demo.view.grid;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.grid.Col;
import com.muyun.vaadin.antd.grid.Row;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/grid1")
public class GridView1 extends Div {

    private static final String COL = "col";
    private static final String COL_12 = "col-12";
    private static final String COL_8 = "col-8";
    private static final String COL_6 = "col-6";


    public GridView1() {
        Row row1 = getRow1();
        //
        Row row2 = getRow2();
        //
        Row row3 = getRow3();
        //
        Row row4 = getRow4();
        //
        add(row1, row2, row3, row4);
    }


    private static Row getRow1() {
        Row row1 = new Row();
        {
            Col col1 = new Col(24)
                    .add(new Span(COL));
            row1.add(col1);
        }
        return row1;
    }

    private static Row getRow3() {
        Row row3 = new Row();
        {
            Col col1 = new Col(8)
                    .add(new Span(COL_8));
            //
            Col col2 = new Col(8)
                    .add(new Span(COL_8));
            //
            Col col3 = new Col(8)
                    .add(new Span(COL_8));
            //
            row3.add(col1, col2, col3);
        }
        return row3;
    }


    private static Row getRow2() {
        Row row2 = new Row();
        {
            Col col1 = new Col(12)
                    .setReactStyle(new ReactStyle().setBackgroundColor("#108ee9"))
                    .add(new Span(COL_12));
            //
            Col col2 = new Col(12)
                    .setReactStyle(new ReactStyle().setBackgroundColor("yellow"))
                    .add(new Span(COL_12));
            //
            row2.add(col1, col2);
        }
        return row2;
    }

    private static Row getRow4() {
        Row row4 = new Row();
        {
            Col col1 = new Col(6)
                    .add(new Span(COL_6));
            //
            Col col2 = new Col(6)
                    .add(new Span(COL_6));
            //
            Col col3 = new Col(6)
                    .add(new Span(COL_6));
            //
            Col col4 = new Col(6)
                    .add(new Span(COL_6));
            //
            row4.add(col1, col2, col3, col4);
        }
        return row4;
    }
}
