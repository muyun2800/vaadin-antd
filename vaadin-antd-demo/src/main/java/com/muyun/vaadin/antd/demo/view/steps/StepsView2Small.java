package com.muyun.vaadin.antd.demo.view.steps;

import com.muyun.vaadin.antd.steps.Steps;
import com.muyun.vaadin.antd.steps.enums.StepsSize;
import com.muyun.vaadin.antd.steps.props.StepItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 迷你版的步骤条，通过设置 size="small" 启用.
 *
 * @author muyun
 */
@Route("demo/steps2")
public class StepsView2Small extends Div {

    public StepsView2Small() {
        Steps steps = new Steps()
                .setCurrent(1)
                .setSize(StepsSize.SMALL)
                .setItems(new StepItem("Finished"),
                        new StepItem("In Progress"),
                        new StepItem("Waiting"));
        //
        add(steps);
    }
}
