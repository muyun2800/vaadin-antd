package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonColor;
import com.muyun.vaadin.antd.button.enums.ButtonVariant;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.flex.enums.FlexGap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 同时设置 color 和 variant 属性，可以衍生出更多的变体按钮。
 *
 * @author muyun
 */
@Route("demo/button2")
public class ButtonView2Color extends Div {

    private static final String SOLID = "Solid";
    private static final String OUTLINED = "Outlined";
    private static final String DASHED = "Dashed";
    private static final String FILLED = "Filled";
    private static final String TEXT = "Text";
    private static final String LINK = "Link";

    public ButtonView2Color() {
        //  color: default
        Flex flex1 = createFlex1();
        // color: primary
        Flex flex2 = createFlex2();
        // color: danger
        Flex flex3 = createFlex3();
        // color: pink
        Flex flex4 = createFlex4();
        // color:
        Flex flex5 = createFlex5();
        // color: cyan
        Flex flex6 = createFlex6();
        //
        add(flex1, flex2, flex3, flex4, flex5, flex6);
    }

    private Flex createFlex1() {
        Flex flex1 = new Flex().setGap(FlexGap.MIDDLE);
        flex1.setReactStyle(ReactStyle.of("marginBottom", "16px"));
        {
            Button btn1 = new Button()
                    .setColor(ButtonColor.DEFAULT)
                    .setVariant(ButtonVariant.SOLID)
                    .setText(SOLID);
            //
            Button btn2 = new Button()
                    .setColor(ButtonColor.DEFAULT)
                    .setVariant(ButtonVariant.OUTLINED)
                    .setText(OUTLINED);
            //
            Button btn3 = new Button()
                    .setColor(ButtonColor.DEFAULT)
                    .setVariant(ButtonVariant.DASHED)
                    .setText(DASHED);
            //
            Button btn4 = new Button();
            btn4.setColor(ButtonColor.DEFAULT);
            btn4.setVariant(ButtonVariant.FILLED);
            btn4.setText(FILLED);
            //
            Button btn5 = new Button()
                    .setColor(ButtonColor.DEFAULT)
                    .setVariant(ButtonVariant.TEXT)
                    .setText(TEXT);
            //
            Button btn6 = new Button()
                    .setColor(ButtonColor.DEFAULT)
                    .setVariant(ButtonVariant.LINK)
                    .setText(LINK);
            //
            flex1.add(btn1, btn2, btn3, btn4, btn5, btn6);
        }
        return flex1;
    }


    private Flex createFlex2() {
        Flex flex2 = new Flex().setGap(FlexGap.MIDDLE);
        flex2.setReactStyle(ReactStyle.of("marginBottom", "16px"));
        {
            Button btn1 = new Button()
                    .setColor(ButtonColor.PRIMARY)
                    .setVariant(ButtonVariant.SOLID)
                    .setText(SOLID);
            //
            Button btn2 = new Button()
                    .setColor(ButtonColor.PRIMARY)
                    .setVariant(ButtonVariant.OUTLINED)
                    .setText(OUTLINED);
            //
            //
            Button btn3 = new Button()
                    .setColor(ButtonColor.PRIMARY)
                    .setVariant(ButtonVariant.DASHED)
                    .setText(DASHED);
            //
            Button btn4 = new Button()
                    .setColor(ButtonColor.PRIMARY)
                    .setVariant(ButtonVariant.FILLED)
                    .setText(FILLED);
            //
            Button btn5 = new Button()
                    .setColor(ButtonColor.PRIMARY)
                    .setVariant(ButtonVariant.TEXT)
                    .setText(TEXT);
            //
            Button btn6 = new Button()
                    .setColor(ButtonColor.PRIMARY)
                    .setVariant(ButtonVariant.LINK)
                    .setText(LINK);
            //
            flex2.add(btn1, btn2, btn3, btn4, btn5, btn6);
        }
        return flex2;
    }


    private Flex createFlex3() {
        Flex flex3 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button()
                    .setColor(ButtonColor.DANGER)
                    .setVariant(ButtonVariant.SOLID)
                    .setText(SOLID);
            //
            Button btn2 = new Button()
                    .setColor(ButtonColor.DANGER)
                    .setVariant(ButtonVariant.OUTLINED)
                    .setText(OUTLINED);
            //
            //
            Button btn3 = new Button()
                    .setColor(ButtonColor.DANGER)
                    .setVariant(ButtonVariant.DASHED)
                    .setText(DASHED);
            //
            Button btn4 = new Button()
                    .setColor(ButtonColor.DANGER)
                    .setVariant(ButtonVariant.FILLED)
                    .setText(FILLED);
            //
            Button btn5 = new Button()
                    .setColor(ButtonColor.DANGER)
                    .setVariant(ButtonVariant.TEXT)
                    .setText(TEXT);
            //
            Button btn6 = new Button()
                    .setColor(ButtonColor.DANGER)
                    .setVariant(ButtonVariant.LINK)
                    .setText(LINK);
            //
            flex3.add(btn1, btn2, btn3, btn4, btn5, btn6);
        }
        return flex3;
    }


    private Flex createFlex4() {
        Flex flex4 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button()
                    .setColor(ButtonColor.PINK)
                    .setVariant(ButtonVariant.SOLID)
                    .setText(SOLID);
            //
            Button btn2 = new Button()
                    .setColor(ButtonColor.PINK)
                    .setVariant(ButtonVariant.OUTLINED)
                    .setText(OUTLINED);
            //
            //
            Button btn3 = new Button()
                    .setColor(ButtonColor.PINK)
                    .setVariant(ButtonVariant.DASHED)
                    .setText(DASHED);
            //
            Button btn4 = new Button()
                    .setColor(ButtonColor.PINK)
                    .setVariant(ButtonVariant.FILLED)
                    .setText(FILLED);
            //
            Button btn5 = new Button()
                    .setColor(ButtonColor.PINK)
                    .setVariant(ButtonVariant.TEXT)
                    .setText(TEXT);
            //
            Button btn6 = new Button()
                    .setColor(ButtonColor.PINK)
                    .setVariant(ButtonVariant.LINK)
                    .setText(LINK);
            //
            flex4.add(btn1, btn2, btn3, btn4, btn5, btn6);
        }
        return flex4;
    }


    private Flex createFlex5() {
        Flex flex5 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button()
                    .setColor(ButtonColor.PURPLE)
                    .setVariant(ButtonVariant.SOLID)
                    .setText(SOLID);
            //
            Button btn2 = new Button()
                    .setColor(ButtonColor.PURPLE)
                    .setVariant(ButtonVariant.OUTLINED)
                    .setText(OUTLINED);
            //
            //
            Button btn3 = new Button()
                    .setColor(ButtonColor.PURPLE)
                    .setVariant(ButtonVariant.DASHED)
                    .setText(DASHED);
            //
            Button btn4 = new Button()
                    .setColor(ButtonColor.PURPLE)
                    .setVariant(ButtonVariant.FILLED)
                    .setText(FILLED);
            //
            Button btn5 = new Button()
                    .setColor(ButtonColor.PURPLE)
                    .setVariant(ButtonVariant.TEXT)
                    .setText(TEXT);
            //
            Button btn6 = new Button()
                    .setColor(ButtonColor.PURPLE)
                    .setVariant(ButtonVariant.LINK)
                    .setText(LINK);
            //
            flex5.add(btn1, btn2, btn3, btn4, btn5, btn6);
        }
        return flex5;
    }

    private Flex createFlex6() {
        Flex flex6 = new Flex().setGap(FlexGap.MIDDLE);
        {
            Button btn1 = new Button()
                    .setColor(ButtonColor.CYAN)
                    .setVariant(ButtonVariant.SOLID)
                    .setText(SOLID);
            //
            Button btn2 = new Button()
                    .setColor(ButtonColor.CYAN)
                    .setVariant(ButtonVariant.OUTLINED)
                    .setText(OUTLINED);
            //
            //
            Button btn3 = new Button()
                    .setColor(ButtonColor.CYAN)
                    .setVariant(ButtonVariant.DASHED)
                    .setText(DASHED);
            //
            Button btn4 = new Button()
                    .setColor(ButtonColor.CYAN)
                    .setVariant(ButtonVariant.FILLED)
                    .setText(FILLED);
            //
            Button btn5 = new Button()
                    .setColor(ButtonColor.CYAN)
                    .setVariant(ButtonVariant.TEXT)
                    .setText(TEXT);
            //
            Button btn6 = new Button()
                    .setColor(ButtonColor.CYAN)
                    .setVariant(ButtonVariant.LINK)
                    .setText(LINK);
            //
            flex6.add(btn1, btn2, btn3, btn4, btn5, btn6);
        }
        return flex6;
    }
}
