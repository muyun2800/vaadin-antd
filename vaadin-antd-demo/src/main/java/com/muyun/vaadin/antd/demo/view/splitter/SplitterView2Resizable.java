package com.muyun.vaadin.antd.demo.view.splitter;


import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.splitter.Splitter;
import com.muyun.vaadin.antd.splitter.props.SplitterPanel;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 当 Panel 之间任意一方禁用 resizable，则其拖拽将被禁用。
 *
 * @author muyun
 */
@Route("demo/splitter2")
@SuppressWarnings("java:S1199")
public class SplitterView2Resizable extends Div {

    public SplitterView2Resizable() {
        Splitter splitter = new Splitter();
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
        Button button1 = new Button("禁用panel调整")
                .addClickListener(e -> splitter.setResizable(false));
        Button button2 = new Button("启用panel调整")
                .addClickListener(e -> splitter.setResizable(true));
        //
        add(splitter, button1, button2);

    }

    private SplitterPanel getSplitterPanel2() {
        SplitterPanel panel2 = new SplitterPanel();
        {
            Div div2 = new Div("Second!");
            panel2.add(div2);
        }
        return panel2;
    }


    private SplitterPanel getSplitterPanel1() {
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
}
