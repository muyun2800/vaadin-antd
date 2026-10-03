package com.muyun.vaadin.antd.demo.view.badge;

import com.muyun.vaadin.antd.avatar.Avatar;
import com.muyun.vaadin.antd.badge.Badge;
import com.muyun.vaadin.antd.demo.util.StyleUtils;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 超过 overflowCount 的会显示为 ${overflowCount}+，默认的 overflowCount 为 99。
 *
 * @author muyun
 */
@Route("demo/badge2")
@SuppressWarnings("java:S1199")
public class BadgeView2 extends Space {

    public BadgeView2() {
        Badge badge1 = new Badge()
                .setCount(99)
                .add(new Avatar());
        //
        Badge badge2 = new Badge()
                .setCount(100)
                .add(new Avatar());
        //
        Badge badge3 = new Badge()
                .setCount(99)
                .setOverflowCount(10)
                .add(new Avatar());
        //
        Badge badge4 = new Badge()
                .setCount(1000)
                .setOverflowCount(999)
                .add(new Avatar());
        //
        add(badge1, badge2, badge3, badge4);
        // Space容器
        StyleUtils.setViewStyle(this);
    }
}
