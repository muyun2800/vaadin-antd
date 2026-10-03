package com.muyun.vaadin.antd.demo.view.avatar;

import com.muyun.vaadin.antd.avatar.Avatar;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

import static com.muyun.vaadin.antd.avatar.enums.AvatarShape.SQUARE;
import static com.muyun.vaadin.antd.icon.enums.IconName.USER_OUTLINED;

/**
 * @author muyun
 */
@Route("demo/avatar1")
@SuppressWarnings("java:S1199")
public class AvatarView1 extends Space {

    public AvatarView1() {
        Space space1 = new Space()
                .setSize(16);
        {
            Avatar avatar1 = new Avatar(Icon.of(USER_OUTLINED), 64);
            //
            Avatar avatar2 = new Avatar(Icon.of(USER_OUTLINED), SizeType.LARGE);
            //
            Avatar avatar3 = new Avatar(Icon.of(USER_OUTLINED));
            //
            Avatar avatar4 = new Avatar(Icon.of(USER_OUTLINED), SizeType.SMALL);
            //
            Avatar avatar5 = new Avatar(Icon.of(USER_OUTLINED), 14);
            //
            space1.add(avatar1, avatar2, avatar3, avatar4, avatar5);
        }
        //
        Space space2 = new Space()
                .setSize(16);
        {
            Avatar avatar1 = new Avatar(Icon.of(USER_OUTLINED), 64)
                    .setShape(SQUARE);
            //
            Avatar avatar2 = new Avatar(Icon.of(USER_OUTLINED), SizeType.LARGE)
                    .setShape(SQUARE);
            //
            Avatar avatar3 = new Avatar(Icon.of(USER_OUTLINED))
                    .setShape(SQUARE);
            //
            Avatar avatar4 = new Avatar(Icon.of(USER_OUTLINED), SizeType.SMALL)
                    .setShape(SQUARE);
            //
            Avatar avatar5 = new Avatar(Icon.of(USER_OUTLINED), 14)
                    .setShape(SQUARE);
            //
            space2.add(avatar1, avatar2, avatar3, avatar4, avatar5);
        }
        //
        add(space1, space2);
        // Space容器
        setDirection(Direction.VERTICAL)
                .setSize(16);

    }
}
