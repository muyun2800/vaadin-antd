package com.muyun.vaadin.antd.demo.view.space;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.space.SpaceCompact;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 垂直方向的紧凑布局，目前仅支持 Button 组合。
 *
 * @author muyun
 */
@Route("demo/space7")
public class SpaceView7CompactVertical extends Div {

    public SpaceView7CompactVertical() {
        Space space = new Space();
        {
            // 1
            SpaceCompact spaceCompact1 = new SpaceCompact()
                    .setDirection(Direction.VERTICAL)
                    .add(new Button("Button 11"),
                            new Button("Button 12"),
                            new Button("Button 13"));
            // 2
            SpaceCompact spaceCompact2 = new SpaceCompact()
                    .setDirection(Direction.VERTICAL)
                    .add(
                            //
                            new Button("Button 21", ButtonType.DASHED),
                            //
                            new Button("Button 22", ButtonType.DASHED),
                            //
                            new Button("Button 23", ButtonType.DASHED));
            // 3
            SpaceCompact spaceCompact3 = new SpaceCompact()
                    .setDirection(Direction.VERTICAL)
                    .add(new Button("Button 31", ButtonType.PRIMARY),
                            new Button("Button 32", ButtonType.PRIMARY),
                            new Button("Button 33", ButtonType.PRIMARY));
            //
            space.add(spaceCompact1, spaceCompact2, spaceCompact3);
        }

        add(space);
    }

}
