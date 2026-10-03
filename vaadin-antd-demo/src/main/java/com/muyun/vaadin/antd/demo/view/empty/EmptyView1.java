package com.muyun.vaadin.antd.demo.view.empty;

import com.muyun.vaadin.antd.empty.Empty;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/empty1")
@SuppressWarnings("java:S1199")
public class EmptyView1 extends Div {

    public EmptyView1() {
        Empty empty = new Empty();
        //
        add(empty);
    }
}
