package com.muyun.vaadin.antd.demo.view.rate;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.rate.Rate;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 可以将星星替换为其他字符，比如字母，数字，字体图标甚至中文。
 *
 * @author muyun
 */
@Route("demo/rate3")
public class RateView3Character extends Space {

    public RateView3Character() {
        Rate rate1 = new Rate()
                .setAllowHalf(true)
                .setCharacter("A")
                .setDefaultValue(2);
        //
        Rate rate2 = new Rate()
                .setAllowHalf(true)
                .setCharacter(new Icon("HeartOutlined"))
                .setDefaultValue(4);
        //
        add(rate1, rate2);
        // Space容器
        setDirection(Direction.VERTICAL);
    }
}
