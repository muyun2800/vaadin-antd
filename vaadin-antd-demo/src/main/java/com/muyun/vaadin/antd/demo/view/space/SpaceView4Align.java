package com.muyun.vaadin.antd.demo.view.space;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.space.enums.SpaceAlign;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/space4")
@StyleSheet("/styles/space4.css")
public class SpaceView4Align extends Div {

    public static final String CLASS_NAME_1 = "space-align-block";

    public static final String CLASS_NAME_2 = "mock-block";

    public SpaceView4Align() {
        Div root = new Div();
        root.addClassName("space-align-container");
        // 1
        {
            Div div = new Div();
            div.addClassName(CLASS_NAME_1);
            div.add(getSpace1());
            root.add(div);
        }
        // 2
        {
            Div div = new Div();
            div.addClassName(CLASS_NAME_1);
            div.add(getSpace2());
            root.add(div);
        }
        // 3
        {
            Div div = new Div();
            div.addClassName(CLASS_NAME_1);
            div.add(getSpace3());
            root.add(div);
        }
        // 4
        {
            Div div = new Div();
            div.addClassName(CLASS_NAME_1);
            div.add(getSpace4());
            root.add(div);
        }
        //
        add(root);
    }

    private Space getSpace4() {
        Space space = new Space();
        space.setAlign(SpaceAlign.BASELINE);
        {
            Span span1 = new Span("center 4");
            ///
            Button primary = new Button("Primary 4")
                    .setType(ButtonType.PRIMARY);
            //
            Span span2 = new Span("Block 4");
            span2.setClassName(CLASS_NAME_2);
            //
            space.add(span1, primary, span2);
        }
        return space;
    }

    private Space getSpace3() {
        Space space = new Space();
        space.setAlign(SpaceAlign.END);
        {
            Span span1 = new Span("end");
            ///
            Button primary = new Button("Primary 3")
                    .setType(ButtonType.PRIMARY);
            //
            Span span2 = new Span("Block 3");
            span2.setClassName(CLASS_NAME_2);
            //
            space.add(span1, primary, span2);
        }
        return space;
    }


    private Space getSpace2() {
        Space space = new Space();
        space.setAlign(SpaceAlign.START);
        {
            Span span1 = new Span("start");
            ///
            Button primary = new Button("Primary 2")
                    .setType(ButtonType.PRIMARY);
            //
            Span span2 = new Span("Block 2");
            span2.setClassName(CLASS_NAME_2);
            //
            space.add(span1, primary, span2);
        }
        return space;
    }

    private Space getSpace1() {
        Space space = new Space();
        space.setAlign(SpaceAlign.CENTER);
        {
            Span span1 = new Span("center 1");
            ///
            Button primary = new Button("Primary 1")
                    .setType(ButtonType.PRIMARY);
            //
            Span span2 = new Span("Block 1");
            span2.setClassName(CLASS_NAME_2);
            //
            space.add(span1, primary, span2);
        }
        return space;
    }

}
