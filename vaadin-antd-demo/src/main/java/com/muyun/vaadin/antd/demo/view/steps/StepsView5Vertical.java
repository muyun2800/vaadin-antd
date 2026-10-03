package com.muyun.vaadin.antd.demo.view.steps;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.steps.Steps;
import com.muyun.vaadin.antd.steps.props.StepItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 简单的竖直方向的步骤条。
 *
 * @author muyun
 */
@Route("demo/steps5")
public class StepsView5Vertical extends Div {
    String description = "This is a description.";

    public StepsView5Vertical() {
        Steps steps = new Steps()
                .setCurrent(1)
                .setDirection(Direction.VERTICAL)
                .setItems(
                        new StepItem("Finished", description),
                        new StepItem("In Progress", description, "Left 00:00:08"),
                        new StepItem("Waiting", description));
        //
        add(steps);
    }
}
