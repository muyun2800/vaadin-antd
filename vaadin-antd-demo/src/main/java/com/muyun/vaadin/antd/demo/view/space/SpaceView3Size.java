package com.muyun.vaadin.antd.demo.view.space;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.space.enums.SpaceSize;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 设置对齐模式
 *
 * @author muyun
 */
@Route("demo/space3")
public class SpaceView3Size extends Div {
    Space space;

    public SpaceView3Size() {
        space = new Space();
        {
            Button button1 = new Button("Button1");
            Button button2 = new Button("Button2");
            Button button3 = new Button("Button3");
            space.add(button1, button2, button3);
        }
        //
        Flex flex = getFlex();
        //
        add(space, new Divider(), flex);
    }

    private Flex getFlex() {
        Flex flex = new Flex();
        {
            Button button1 = new Button("small")
                    .addClickListener(e -> space.setSize(SpaceSize.SMALL));
            Button button2 = new Button("middle")
                    .addClickListener(e -> space.setSize(SpaceSize.MIDDLE));
            Button button3 = new Button("large")
                    .addClickListener(e -> space.setSize(SpaceSize.LARGE));
            Button button4 = new Button("自定义 50")
                    .addClickListener(e -> space.setSize(50));
            //
            flex.add(button1, button2, button3, button4);
        }
        return flex;
    }


}
