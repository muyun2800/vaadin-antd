package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonShape;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 可以通过 icon属性添加图标。
 *
 * @author muyun
 */
@Route("demo/button3")
public class ButtonView3Icon extends Div {

    public ButtonView3Icon() {
        Flex flex1 = new Flex().setGap("middle");
        {
            Button btn1 = new Button()
                    .setType(ButtonType.PRIMARY)
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED))
                    .setShape(ButtonShape.CIRCLE);
            //
            Button btn2 = new Button()
                    .setType(ButtonType.PRIMARY)
                    .setText("A")
                    .setShape(ButtonShape.CIRCLE);
            //
            Button btn3 = new Button("Search3")
                    .setType(ButtonType.PRIMARY)
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED));
            //
            Button btn4 = new Button()
                    .setShape(ButtonShape.CIRCLE)
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED));
            //
            Button btn5 = new Button("Search5")
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED));
            //
            flex1.add(btn1, btn2, btn3, btn4, btn5);
        }

        Flex flex2 = new Flex().setGap("middle");
        {
            Button btn1 = new Button()
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED))
                    .setShape(ButtonShape.CIRCLE);
            //
            Button btn2 = new Button()
                    .setText("Search2");
            //
            Button btn3 = new Button()
                    .setShape(ButtonShape.CIRCLE)
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED))
                    .setType(ButtonType.DASHED);
            //
            Button btn4 = new Button()
                    .setText("Search4")
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED))
                    .setType(ButtonType.DASHED);
            //
            Button btn5 = new Button()
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED))
                    .setHref("https://www.baidu.com")
                    .setTarget("_blank")
                    .setType(ButtonType.DASHED);
            //
            flex2.add(btn1, btn2, btn3, btn4, btn5);
        }
        //
        add(flex1, flex2);

    }
}
