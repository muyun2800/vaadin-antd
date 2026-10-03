package com.muyun.vaadin.antd.demo.view.space;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.space.SpaceCompact;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * Button 组件紧凑排列的示例。
 *
 * @author muyun
 */
@Route("demo/space6")
public class SpaceView6Compact extends Div {

    public SpaceView6Compact() {
        // 1
        SpaceCompact spaceCompact1 = new SpaceCompact()
                .setBlock(true)
                .add(new Button("Button 11"),
                        new Button("Button 12"),
                        new Button("Button 13"));
        // 2
        SpaceCompact spaceCompact2 = new SpaceCompact()
                .setBlock(true)
                .add(new Button("Button 21", ButtonType.DASHED),
                        new Button("Button 22", ButtonType.DASHED),
                        new Button("Button 23", ButtonType.DASHED));

        // 3
        SpaceCompact spaceCompact3 = new SpaceCompact()
                .setBlock(true)
                .add(new Button("Button 31", ButtonType.PRIMARY),
                        new Button("Button 32", ButtonType.PRIMARY),
                        new Button("Button 33", ButtonType.PRIMARY));
        //
        add(spaceCompact1, new Divider(), spaceCompact2, new Divider(), spaceCompact3);
    }

}
