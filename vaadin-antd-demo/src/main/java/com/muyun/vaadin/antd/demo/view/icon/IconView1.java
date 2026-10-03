package com.muyun.vaadin.antd.demo.view.icon;

import com.muyun.vaadin.antd.icon.Icon;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 不同主题的 Icon 组件名为图标名加主题做为后缀，也可以通过设置 spin 属性来实现动画旋转效果。
 *
 * @author muyun
 */
@Route("demo/icon1")
public class IconView1 extends Div {

    public IconView1() {
        Icon icon1 = Icon.of("HomeOutlined");
        //
        Icon icon2 = Icon.of("SettingFilled");
        //
        Icon icon3 = Icon.of("SmileOutlined");
        //
        Icon icon4 = Icon.of("SyncOutlined")
                         .setSpin(true);
        //
        Icon icon5 = Icon.of("SmileOutlined")
                         .setRotate(180);
        //
        Icon icon6 = Icon.of("LoadingOutlined");
        //
        add(icon1, icon2, icon3, icon4, icon5, icon6);

    }
}
