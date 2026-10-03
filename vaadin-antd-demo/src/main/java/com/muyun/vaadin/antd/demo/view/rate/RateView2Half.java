package com.muyun.vaadin.antd.demo.view.rate;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.rate.Rate;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 支持选中半星。
 *
 * @author muyun
 */
@Route("demo/rate2")
public class RateView2Half extends Space {

    public RateView2Half() {
        Rate rate1 = new Rate()
                .setAllowHalf(true)
                .setDefaultValue(2.5);
        //
        add(rate1);
        // Space容器
        setDirection(Direction.VERTICAL);

    }
}
