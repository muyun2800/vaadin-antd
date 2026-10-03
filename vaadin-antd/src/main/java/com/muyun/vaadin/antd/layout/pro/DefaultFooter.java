package com.muyun.vaadin.antd.layout.pro;

import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.muyun.vaadin.antd.layout.LayoutFooter;
import com.vaadin.flow.component.html.Div;

/**
 * DefaultFooter
 *
 * @author muyun
 **/

public class DefaultFooter extends LayoutFooter {


    GlobalFooter globalFooter;

    public DefaultFooter() {

        globalFooter = new GlobalFooter();

        add(globalFooter);
    }

    public DefaultFooter setLinks(FooterLink... links) {
        globalFooter.setLinks(links);
        return this;
    }


    public DefaultFooter setCopyright(String copyrightText) {
        Div copyrightDiv = new Div();
        Icon icon = Icon.of(IconName.COPYRIGHT_OUTLINED);
        copyrightDiv.add(icon);
        copyrightDiv.add(copyrightText);
        //
        globalFooter.setCopyright(copyrightDiv);
        return this;
    }


}