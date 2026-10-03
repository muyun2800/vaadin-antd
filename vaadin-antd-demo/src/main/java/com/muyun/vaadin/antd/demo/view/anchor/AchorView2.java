package com.muyun.vaadin.antd.demo.view.anchor;

import com.muyun.vaadin.antd.anchor.Anchor;
import com.muyun.vaadin.antd.anchor.props.AnchorItem;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.router.Route;

/**
 * 横向 Anchor。
 *
 * @author muyun
 */
@Route("demo/anchor2")
@SuppressWarnings("java:S1199")
public class AchorView2 extends Div {
    public AchorView2() {
        Div div1 = new Div();
        div1.getStyle().set("padding", "20px");
        {
            Anchor anchor = new Anchor()
                    .setDirection(Direction.HORIZONTAL)
                    .setItems(new AnchorItem("part-1", "demo/anchor2/#part-1", "Part 1"),
                            new AnchorItem("part-2", "demo/anchor2/#part-2", "Part 2"),
                            new AnchorItem("part-3", "demo/anchor2/#part-3", "Part 3"));
            div1.add(anchor);
        }
        //
        Div div2 = new Div();
        {
            Div div21 = new Div();
            div21.setId("part-1");
            setDivStyle(div21.getStyle());
            //
            Div div22 = new Div();
            div22.setId("part-2");
            setDivStyle(div22.getStyle());
            //
            Div div23 = new Div();
            div23.setId("part-3");
            setDivStyle(div23.getStyle());
            //
            div2.add(div21, div22, div23);
        }
        //
        add(div1, div2);
    }

    private void setDivStyle(Style style) {
        style.set("width", "100vw").set("height", "100vh").set("text-align", "center").set("background", "rgba(0,255,0,0.02)");
    }

}
