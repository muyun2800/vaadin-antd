package com.muyun.vaadin.antd.demo.view.steps;

import com.muyun.vaadin.antd.steps.Steps;
import com.muyun.vaadin.antd.steps.enums.StepsStatus;
import com.muyun.vaadin.antd.steps.props.StepItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 使用 Steps 的 status 属性来指定当前步骤的状态。
 *
 * @author muyun
 */
@Route("demo/steps6")
public class StepsView6Status extends Div {
    String description = "This is a description.";

    public StepsView6Status() {
        Steps steps = new Steps()
                .setCurrent(1)
                .setStatus(StepsStatus.ERROR)
                .setItems(new StepItem("Finished", description),
                        new StepItem("In Progress", description),
                        new StepItem("Waiting", description));
        //
        add(steps);

    }
}
