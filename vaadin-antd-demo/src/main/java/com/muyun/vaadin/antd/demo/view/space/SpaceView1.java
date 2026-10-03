package com.muyun.vaadin.antd.demo.view.space;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/space1")
public class SpaceView1 extends Div {

    public SpaceView1() {
        Space space = new Space();
        {
            Button button1 = new Button("Button1");
            Button button2 = new Button("Button2");
            Button button3 = new Button("Button3");
            space.add(button1, button2, button3);
        }
        add(space);

    }
}
