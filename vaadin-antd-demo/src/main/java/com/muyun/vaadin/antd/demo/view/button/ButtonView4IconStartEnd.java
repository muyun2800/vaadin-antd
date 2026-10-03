package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonIconPosition;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 通过设置 iconPosition 为 start 或 end 分别设置按钮图标的位置。
 *
 * @author muyun
 */
@Route("demo/button4")
public class ButtonView4IconStartEnd extends Div {

    Button btn1;
    Button btn2;

    public ButtonView4IconStartEnd() {
        Div layout1 = new Div();
        {
            btn1 = new Button("Search")
                    .setType(ButtonType.PRIMARY)
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED));
            //
            btn2 = new Button("Search")
                    .setIcon(Icon.of(IconName.SEARCH_OUTLINED))
                    .setIconPosition(ButtonIconPosition.END);
            //
            layout1.add(btn1, btn2);
        }
        //
        Div layout2 = new Div();
        {
            Button btn3 = new Button()
                    .setText("start")
                    .addClickListener(e -> {
                        btn1.setIconPosition(ButtonIconPosition.START);
                        btn2.setIconPosition(ButtonIconPosition.START);
                    });
            Button btn4 = new Button()
                    .setText("end")
                    .addClickListener(e -> {
                        btn1.setIconPosition(ButtonIconPosition.END);
                        btn2.setIconPosition(ButtonIconPosition.END);
                    });
            //
            layout2.add(btn3, btn4);
        }
        //
        add(layout1, layout2);
    }
}
