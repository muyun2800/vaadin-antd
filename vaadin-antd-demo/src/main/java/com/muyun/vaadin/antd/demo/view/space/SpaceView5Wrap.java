package com.muyun.vaadin.antd.demo.view.space;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 自动换行。
 *
 * @author muyun
 */
@Route("demo/space5")
public class SpaceView5Wrap extends Div {

    public SpaceView5Wrap() {
        Space space = new Space()
                .setWrap(true);
        for (int i = 1; i < 20; i++) {
            space.add(new Button("Button"));
        }
        add(space);

    }

}
