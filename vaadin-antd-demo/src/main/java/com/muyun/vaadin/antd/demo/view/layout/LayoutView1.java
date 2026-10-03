package com.muyun.vaadin.antd.demo.view.layout;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.css.Overflow;
import com.muyun.vaadin.antd.layout.*;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import static com.muyun.vaadin.antd.common.enums.css.TextAlign.CENTER;

/**
 * @author muyun
 */
@Route("demo/layout1")
public class LayoutView1 extends Div {

    public static final String PX_120 = "120px";


    ReactStyle layoutStyle = new ReactStyle()
            .setBorderRadius("8px")
            .setOverflow(Overflow.HIDDEN)
            .setWidth("calc(90% - 8px)")
            .setMaxWidth("calc(90% - 8px)")
            .set("paddingInline", "48px");

    ReactStyle headerStyle = new ReactStyle()
            .setTextAlign(CENTER)
            .setColor("#fff")
            .setHeight("64px")
            .set("paddingInline", "48px")
            .setLineHeight("64px")
            .setBackgroundColor("#4096ff");

    ReactStyle contentStyle = new ReactStyle()
            .setTextAlign(CENTER)
            .setMinHeight(PX_120)
            .setLineHeight(PX_120)
            .setColor("#fff")
            .setBackgroundColor("#0958d9");

    ReactStyle footerStyle = new ReactStyle()
            .setTextAlign(CENTER)
            .setColor("#fff")
            .setBackgroundColor("#4096ff");

    ReactStyle siderStyle = new ReactStyle()
            .setTextAlign(CENTER)
            .setLineHeight(PX_120)
            .setWidth("25%")
            .setColor("#fff")
            .setBackgroundColor("#1677ff");

    public LayoutView1() {
        Layout layout1 = createLayout1();
        Layout layout2 = createLayout2();
        Layout layout3 = createLayout3();
        Layout layout4 = createLayout4();
        //
        add(layout1, layout2, layout3, layout4);
    }


    private Div ceateDiv(String text) {
        Div div = new Div();
        div.setText(text);
        div.getStyle().set("color", "white");
        return div;
    }

    private Layout createLayout1() {
        Layout layout = new Layout()
                .setReactStyle(layoutStyle);
        {
            LayoutHeader header = new LayoutHeader()
                    .setReactStyle(headerStyle);
            header.add(ceateDiv("Header 1"));
            //
            LayoutContent content = new LayoutContent()
                    .setReactStyle(contentStyle);
            content.add(ceateDiv("Content 1"));
            //
            LayoutFooter footer = new LayoutFooter()
                    .setReactStyle(footerStyle);
            footer.add(ceateDiv("Footer 1"));

            //
            layout.add(header, content, footer);
        }
        return layout;
    }

    /**
     * @return
     */
    private Layout createLayout2() {
        Layout layout = new Layout()
                .setReactStyle(layoutStyle);
        {
            LayoutHeader header = new LayoutHeader()
                    .setReactStyle(headerStyle);
            header.add(ceateDiv("Header 2"));
            //
            Layout layout2 = new Layout();
            {
                LayoutSider sider = new LayoutSider()
                        .setReactStyle(siderStyle);
                sider.add(ceateDiv("Sider 2"));

                //
                LayoutContent content = new LayoutContent()
                        .setReactStyle(contentStyle);
                content.add(ceateDiv("Content 2"));
                //
                layout2.add(sider, content);
            }
            //
            LayoutFooter footer = new LayoutFooter()
                    .setReactStyle(footerStyle);
            footer.add(ceateDiv("Footer 2"));
            //
            layout.add(header, layout2, footer);
        }
        return layout;
    }

    /**
     * @return
     */
    private Layout createLayout3() {
        Layout layout = new Layout()
                .setReactStyle(layoutStyle);
        {
            LayoutHeader header = new LayoutHeader()
                    .setReactStyle(headerStyle);

            header.add(ceateDiv("Header 3"));
            //
            Layout layout2 = new Layout();
            {
                LayoutContent content = new LayoutContent()
                        .setReactStyle(contentStyle);
                content.add(ceateDiv("Content 3"));
                //
                LayoutSider sider = new LayoutSider()
                        .setReactStyle(siderStyle);
                sider.add(ceateDiv("Sider 3"));
                //
                layout2.add(content, sider);
            }
            //
            LayoutFooter footer = new LayoutFooter()
                    .setReactStyle(footerStyle);
            footer.add(ceateDiv("Footer 3"));
            //
            layout.add(header, layout2, footer);
        }
        return layout;
    }

    /**
     * @return
     */
    private Layout createLayout4() {
        Layout layout = new Layout()
                .setReactStyle(layoutStyle);
        {
            //
            LayoutSider sider = new LayoutSider()
                    .setReactStyle(siderStyle);
            sider.add(ceateDiv("Sider 5"));
            //
            Layout layout2 = new Layout();
            {
                LayoutHeader header = new LayoutHeader()
                        .setReactStyle(headerStyle);
                header.add(ceateDiv("Header 4"));
                //
                LayoutContent content = new LayoutContent()
                        .setReactStyle(contentStyle);
                content.add(ceateDiv("Content"));
                //
                LayoutFooter footer = new LayoutFooter()
                        .setReactStyle(footerStyle);
                footer.add(ceateDiv("Footer 4"));
                //
                layout2.add(header, content, footer);
            }
            //
            layout.add(sider, layout2);
        }
        return layout;
    }

}
