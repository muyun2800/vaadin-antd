package com.muyun.vaadin.antd.demo.view.badge;

import com.muyun.vaadin.antd.avatar.Avatar;
import com.muyun.vaadin.antd.avatar.enums.AvatarShape;
import com.muyun.vaadin.antd.badge.Badge;
import com.muyun.vaadin.antd.demo.util.StyleUtils;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

import static com.muyun.vaadin.antd.common.enums.SizeType.LARGE;

/**
 * 简单的徽章展示，当 count 为 0 时，默认不显示，但是可以使用 showZero 修改为显示。
 *
 * @author muyun
 */
@Route("demo/badge1")
@SuppressWarnings("java:S1199")
public class BadgeView1 extends Space {

    public BadgeView1() {
        Badge badge1 = new Badge()
                .setCount(5)
                .add(createAvatar1());
        //
        Badge badge2 = new Badge()
                .setCount(0)
                .setShowZero(true)
                .add(createAvatar2());
        //
        add(badge1, badge2);
        // Space容器
        StyleUtils.setViewStyle(this);
    }


    Avatar createAvatar1() {
        Avatar avatar1 = new Avatar()
                .setShape(AvatarShape.SQUARE)
                .setSize(LARGE);
        return avatar1;
    }

    Avatar createAvatar2() {
        return new Avatar()
                .setShape(AvatarShape.CIRCLE)
                .setSize(LARGE);

    }
}
