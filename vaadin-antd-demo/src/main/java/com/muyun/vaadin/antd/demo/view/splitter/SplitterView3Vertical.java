package com.muyun.vaadin.antd.demo.view.splitter;


import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.muyun.vaadin.antd.splitter.Splitter;
import com.muyun.vaadin.antd.splitter.props.SplitterPanel;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 使用垂直布局。
 *
 * @author muyun
 */
@Route("demo/splitter3")
@SuppressWarnings("java:S1199")
public class SplitterView3Vertical extends Div {

    public SplitterView3Vertical() {
        Splitter splitter = new Splitter();
        splitter.setLayout(Layout.VERTICAL);
        splitter.setReactStyle(ReactStyle.of("height", "200px")
                                         .set("box-shadow", "0 0 10px rgba(0, 0, 0, 0.1)"));
        {
            // pannel 1
            SplitterPanel panel1 = getSplitterPanel1();
            // pannel 2
            SplitterPanel panel2 = getSplitterPanel2();
            //
            splitter.setPanelList(panel1, panel2);
        }
        //
        add(splitter);
    }


    private static SplitterPanel getSplitterPanel1() {
        SplitterPanel panel1 = new SplitterPanel()
                .setDefaultSize("40%")
                .setMin("20%")
                .setMax("70%");
        {
            Div div1 = new Div("First!");
            panel1.add(div1);
        }
        return panel1;
    }

    private static SplitterPanel getSplitterPanel2() {
        SplitterPanel panel2 = new SplitterPanel();
        {
            Div div2 = new Div("Second!");
            panel2.add(div2);
        }
        return panel2;
    }
}
