package com.muyun.vaadin.antd.layout.pro;


import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;

/**
 * @author muyun
 **/
//@Tag("antd-pro-global-footer")
@CssImport(value = "./antd/layout/pro/global-footer.css")
public class GlobalFooter extends Div {

    Div linksDiv;


    Div copyrightDiv;


    public GlobalFooter() {
        addClassName("ant-pro-global-footer");

        // 1
        linksDiv = new Div();
        linksDiv.addClassName("ant-pro-global-footer-list");

        // 2
        copyrightDiv = new Div();
        copyrightDiv.addClassName("ant-pro-global-footer-copyright");

        getElement().appendChild(linksDiv.getElement(), copyrightDiv.getElement());

    }


    public GlobalFooter setLinks(FooterLink... links) {
        linksDiv.removeAll();
        for (FooterLink link : links) {
            Anchor anchor = new Anchor();
            if (link.isBlankTarget()) {
                anchor.setTarget("_blank");
            } else {
                anchor.setTarget("_self");
            }
            anchor.setHref(link.getHref());
            anchor.setTitle(link.getTitle());
            anchor.setText(link.getTitle());
            anchor.addClassName("ant-pro-global-footer-list-link");
            linksDiv.add(anchor);
        }
        return this;
    }


    public GlobalFooter setCopyright(Component copyrightComponent) {
        copyrightDiv.removeAll();
        copyrightDiv.add(copyrightComponent);
        return this;
    }

    public GlobalFooter setCopyright(String copyright) {
        copyrightDiv.setText(copyright);
        return this;
    }


}