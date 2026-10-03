package com.muyun.vaadin.antd.demo.view.grid;

import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.divider.enums.DividerOrientation;
import com.muyun.vaadin.antd.grid.Col;
import com.muyun.vaadin.antd.grid.Row;
import com.muyun.vaadin.antd.grid.props.RowGutter;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 区块间隔
 *
 * @author muyun
 */
@Route("demo/grid2")
public class GridView2Gutter extends Div {

    public GridView2Gutter() {
        Divider divider1 = new Divider("Horizontal")
                .setOrientation(DividerOrientation.LEFT);
        //
        Row row1 = getRow1();
        //
        Divider divider2 = new Divider("Responsive")
                .setOrientation(DividerOrientation.LEFT);
        //
        Row row2 = getRow2();
        //
        add(divider1, row1, divider2, row2);

    }


    /**
     * @return
     */
    private Row getRow1() {
        Row row1 = new Row(List.of(16, 16));
        {
            Col col1 = new Col(6)
                    .add(createDiv());
            //
            Col col2 = new Col(6)
                    .add(createDiv());
            //
            Col col3 = new Col(6)
                    .add(createDiv());
            //
            Col col4 = new Col(6)
                    .add(createDiv());
            //
            row1.add(col1, col2, col3, col4);
            //
            // 另外一组。用来演示垂直间间距
            //
            Col col11 = new Col(6)
                    .add(createDiv());
            //
            Col col12 = new Col(6)
                    .add(createDiv());
            //
            Col col13 = new Col(6)
                    .add(createDiv());
            //
            Col col14 = new Col(6)
                    .add(createDiv());
            //
            row1.add(col11, col12, col13, col14);
        }
        return row1;
    }


    /**
     * @return
     */
    private Row getRow2() {
        Row row2 = new Row(List.of(16, 16))
                .setGutter(new RowGutter(8, 16, 24, 32));
        {
            Col col1 = new Col(6)
                    .add(createDiv());
            //
            Col col2 = new Col(6)
                    .add(createDiv());
            //
            Col col3 = new Col(6)
                    .add(createDiv());
            //
            Col col4 = new Col(6)
                    .add(createDiv());
            //
            row2.add(col1, col2, col3, col4);
        }
        return row2;
    }


    /**
     * @return
     */
    private Div createDiv() {
        Div div = new Div("col-6");
        div.getStyle()
           .set("background", "#0092ff")
           .set("padding", "8px 0");
        return div;
    }
}
