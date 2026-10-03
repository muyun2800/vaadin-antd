package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.flex.enums.FlexGap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 添加 disabled 属性即可让按钮处于不可用状态，同时按钮样式也会改变。
 *
 * @author muyun
 */
@Route("demo/button7")
public class ButtonView7Disabled extends Div {

    public ButtonView7Disabled() {
        Flex flex1 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Primary")
                    .setType(ButtonType.PRIMARY);
            //
            Button btn2 = new Button("Primary(disabled)")
                    .setType(ButtonType.PRIMARY)
                    .setDisabled(true);
            //
            flex1.add(btn1, btn2);
        }
        //
        Flex flex2 = new Flex().setGap("middle");
        {
            Button btn1 = new Button("Default");
            //
            Button btn2 = new Button("Default(disabled)");
            btn2.setDisabled(true);
            //
            flex2.add(btn1, btn2);
        }
        //
        Flex flex3 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Dashed")
                    .setType(ButtonType.DASHED);
            //
            Button btn2 = new Button("Dashed(disabled)")
                    .setType(ButtonType.DASHED)
                    .setDisabled(true);
            //
            flex3.add(btn1, btn2);
        }
        //
        Flex flex4 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Text")
                    .setType(ButtonType.TEXT);
            //
            Button btn2 = new Button("Text(disabled)")
                    .setType(ButtonType.TEXT)
                    .setDisabled(true);
            //
            flex4.add(btn1, btn2);
        }
        //
        Flex flex5 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Link")
                    .setType(ButtonType.LINK);
            //
            Button btn2 = new Button("Link(disabled)")
                    .setType(ButtonType.LINK)
                    .setDisabled(true);
            //
            flex5.add(btn1, btn2);
        }
        //
        Flex flex6 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Href Primary")
                    .setType(ButtonType.PRIMARY)
                    .setHref("https://ant.design/index-cn");
            //
            Button btn2 = new Button("Href Primary(disabled)")
                    .setType(ButtonType.PRIMARY)
                    .setHref("https://ant.design/index-cn")
                    .setDisabled(true);
            //
            flex6.add(btn1, btn2);
        }
        //
        Flex flex7 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Danger Default")
                    .setDanger(true);
            //
            Button btn2 = new Button("Danger Default(disabled)")
                    .setDanger(true)
                    .setDisabled(true);
            //
            flex7.add(btn1, btn2);
        }
        //
        Flex flex8 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Danger Text(disabled)")
                    .setType(ButtonType.TEXT)
                    .setDanger(true);
            //
            Button btn2 = new Button("Danger Text(disabled)")
                    .setType(ButtonType.TEXT)
                    .setDanger(true)
                    .setDisabled(true);
            //
            flex8.add(btn1, btn2);
        }
        //
        Flex flex9 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Danger Link")
                    .setType(ButtonType.LINK)
                    .setDanger(true);
            //
            Button btn2 = new Button("Danger Link(disabled)")
                    .setType(ButtonType.LINK)
                    .setDanger(true)
                    .setDisabled(true);
            //
            flex9.add(btn1, btn2);
        }
        //
        Flex flex10 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button("Ghost")
                    .setGhost(true);
            //
            Button btn2 = new Button("Ghost(disabled)")
                    .setGhost(true)
                    .setDisabled(true);
            //
            flex10.add(btn1, btn2);
        }
        //
        add(flex1, flex2, flex3, flex4, flex5, flex6, flex7, flex8, flex9, flex10);


    }
}
