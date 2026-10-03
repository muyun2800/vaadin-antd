package com.muyun.vaadin.antd.demo.view.spin;

import com.muyun.vaadin.antd.spin.Spin;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/spin1")
public class SpinView1 extends Div {

    public SpinView1() {
        Spin spin1 = new Spin();
        //
        add(spin1);
    }
}
