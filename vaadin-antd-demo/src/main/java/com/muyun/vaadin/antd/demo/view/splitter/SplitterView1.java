package com.muyun.vaadin.antd.demo.view.splitter;


import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.splitter.Splitter;
import com.muyun.vaadin.antd.splitter.props.SplitterPanel;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/splitter1")
@SuppressWarnings("java:S1199")
public class SplitterView1 extends Div {


    public SplitterView1() {
        Splitter splitter = new Splitter()
                .setReactStyle(ReactStyle.of("height", "200px")
                                         .set("box-shadow", "0 0 10px rgba(0, 0, 0, 0.1)"))
                // 事件
                .addResizeStartListener(event -> System.out.println("resize start: " + event.getSizes()))
                // 在start和end事件之间，这个会被触发多次
                .addResizeListener(event -> System.out.println("resize: " + event.getSizes()))
                .addResizeEndListener(event -> System.out.println("resize end: " + event.getSizes()));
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
