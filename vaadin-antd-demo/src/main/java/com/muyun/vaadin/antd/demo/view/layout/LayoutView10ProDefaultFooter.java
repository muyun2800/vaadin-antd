package com.muyun.vaadin.antd.demo.view.layout;

import com.muyun.vaadin.antd.layout.pro.DefaultFooter;
import com.muyun.vaadin.antd.layout.pro.FooterLink;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/layout10")
public class LayoutView10ProDefaultFooter extends Div {

    public LayoutView10ProDefaultFooter() {
        DefaultFooter defaultFooter = new DefaultFooter()
                .setLinks(new FooterLink().setTitle("Ant Design Pro")
                                          .setHref("https://pro.ant.design")
                                          .setBlankTarget(true),
                        new FooterLink().setTitle("Ant Design")
                                        .setHref("https://ant.design")
                                        .setBlankTarget(true)
                )
                .setCopyright("2000-2026 xxx公司");
        //
        add(defaultFooter);
        // 容器样式
        setHeightFull();
    }


}
