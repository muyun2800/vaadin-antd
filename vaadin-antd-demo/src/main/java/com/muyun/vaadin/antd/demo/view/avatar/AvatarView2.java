package com.muyun.vaadin.antd.demo.view.avatar;

import com.muyun.vaadin.antd.avatar.Avatar;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/avatar2")
@SuppressWarnings("java:S1199")
public class AvatarView2 extends Space {


    public AvatarView2() {
        Avatar avatar1 = new Avatar(Icon.of("UserOutlined"));
        //
        Avatar avatar2 = new Avatar()
                .setText("U");
        //
        Avatar avatar3 = new Avatar()
                .setText("USER")
                .setSize(40);
        //
        Avatar avatar4 = new Avatar()
                .setSrc("https://zos.alipayobjects.com/rmsportal/ODTLcjxAfvqbxHnVXCYX.png");
        //
        Avatar avatar5 = new Avatar()
                .setText("U")
                .setReactStyle(ReactStyle.of("background-color", "#fde3cf")
                                         .set("color", "#f56a00"));
        //
        Avatar avatar6 = new Avatar(Icon.of("UserOutlined"))
                .setReactStyle(ReactStyle.of("background-color", "#87d068"));
        //
        add(avatar1, avatar2, avatar3, avatar4, avatar5, avatar6);
        // 容器配置
        setSize(16);

    }
}
