package com.muyun.vaadin.antd.demo.view.typography;

import com.muyun.vaadin.antd.typography.Text;
import com.muyun.vaadin.antd.typography.enums.TypographyType;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 内置不同样式的文本以及超链接组件。
 *
 * @author muyun
 */
@Route("demo/typography3")
public class TypographyView3Text extends Div {

    public TypographyView3Text() {
        Text text1 = new Text("Ant Design (default)");
        //
        Text text2 = new Text("Ant Design (secondary)")
                .setType(TypographyType.SECONDARY);
        //
        Text text3 = new Text("Ant Design (success)")
                .setType(TypographyType.SUCCESS);
        //
        Text text4 = new Text("Ant Design (warning)")
                .setType(TypographyType.WARNING);
        //
        Text text5 = new Text("Ant Design (danger)")
                .setType(TypographyType.DANGER);
        //
        Text text6 = new Text("Ant Design (disabled)")
                .setDisabled(true);
        //
        Text text7 = new Text("Ant Design (mark)")
                .setMark(true);
        //
        Text text8 = new Text("Ant Design (code)")
                .setCode(true);
        //
        Text text9 = new Text("Ant Design (keyboard)")
                .setKeyboard(true);
        //
        Text text10 = new Text("Ant Design (underline)")
                .setUnderline(true);
        //
        Text text11 = new Text("Ant Design (delete)")
                .setDeleted(true);
        //
        Text text12 = new Text("Ant Design (strong)")
                .setStrong(true);
        //
        Text text13 = new Text("Ant Design (italic)")
                .setItalic(true);
        //
        add(text1, text2, text3, text4, text5, text6, text7, text8, text9, text10, text11, text12, text13);
    }
}
