package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.input.Input;
import com.muyun.vaadin.antd.input.props.CountConfig;
import com.vaadin.flow.router.Route;

/**
 * 前置/后置标签。 用于配置一些固定组合。
 *
 * @author muyun
 */
@Route("demo/input4")
public class InputView4AddonBefore extends Flex {
    public InputView4AddonBefore() {
        Input input1 = new Input()
                .setPlaceholder("mysite")
                .setAddonBefore("http://")
                .setAddonAfter(".com");
        //
        Input input2 = new Input()
                .setPlaceholder("mysite2")
                .setAddonAfter(Icon.of("SettingOutlined"));
        //
        Input input3 = new Input()
                .setPlaceholder("mysite3")
                .setPrefix("http://")
                .setSuffix(".com");
        //
        Input input4 = new Input()
                .setPlaceholder("mysite4")
                .setPrefix(new Icon("ClockCircleOutlined"))
                .setSuffix(new Icon("LoadingOutlined"));
//
        // suffix, allowClear, count 共用 suffix容器
        Input input5 = new Input()
                .setSuffix(new Icon("SettingOutlined"))
                .setAllowClear(true)
                .setCount(new CountConfig().setMax(10).setShow(true))
                .setValue("abc 123");


        //
        add(input1, input2, input3, input4, input5);
        // Flex容器
        setReactStyle(ReactStyle.of("width", "400px"));
        setGap(20);
        setVertical(true);
    }
}
