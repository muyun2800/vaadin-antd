package com.muyun.vaadin.antd.demo.view.anchor;

import com.muyun.vaadin.antd.anchor.Anchor;
import com.muyun.vaadin.antd.anchor.props.AnchorItem;
import com.muyun.vaadin.antd.grid.Col;
import com.muyun.vaadin.antd.grid.Row;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/anchor1")
@SuppressWarnings("java:S1199")
public class AchorView1 extends Div {

    public AchorView1() {
        Row row = new Row();
        {
            Col col1 = new Col(16);
            {
                Div div1 = new Div();
                div1.setId("part-1");
                setDivStyle(div1.getStyle());

                //
                Div div2 = new Div();
                div2.setId("part-2");
                setDivStyle(div2.getStyle());
                //
                Div div3 = new Div();
                div3.setId("part-3");
                setDivStyle(div3.getStyle());
                //
                col1.add(div1, div2, div3);
            }
            //
            Col col2 = new Col(8);
            {
                Anchor anchor = new Anchor()
                        .setItems(new AnchorItem("part-1", "demo/anchor1/#part-1", "Part 1"),
                                new AnchorItem("part-2", "demo/anchor1/#part-2", "Part 2"),
                                new AnchorItem("part-3", "demo/anchor1/#part-3", "Part 3"));
                col2.add(anchor);
            }
            row.add(col1, col2);
        }
        //
        add(row);
    }


    private void setDivStyle(Style style) {
        style.set("height", "100vh")
             .set("background", "rgba(255,0,0,0.02)");
    }
}
