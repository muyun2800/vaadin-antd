package com.muyun.vaadin.antd.demo.view.steps;

import com.muyun.vaadin.antd.steps.Steps;
import com.muyun.vaadin.antd.steps.props.StepItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 通过设置 items 的 icon 属性，可以启用自定义图标。
 *
 * @author muyun
 */
@Route("demo/steps3")
public class StepsView3Icon extends Div {

    public StepsView3Icon() {
        Steps steps = new Steps()
                .setCurrent(1)
                .setItems(getItems());
        //
        add(steps);
    }

    private static List<StepItem> getItems() {
        StepItem stepItem1 = new StepItem("Login", "xx")
                .setIcon("UserOutlined");
        //
        StepItem stepItem2 = new StepItem("Verification", "ee")
                .setIcon("LoadingOutlined");
        //
        StepItem stepItem3 = new StepItem("Waiting", "finish")
                .setIcon("SmileOutlined");
        //
        return List.of(stepItem1, stepItem2, stepItem3);
    }
}
