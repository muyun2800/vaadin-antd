package com.muyun.vaadin.antd.demo.view.steps;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.steps.Steps;
import com.muyun.vaadin.antd.steps.props.StepItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 简单的步骤条。
 *
 * @author muyun
 */
@Route("demo/steps1")
@Slf4j
public class StepsView1 extends Div {
    String description = "This is a description.";

    public StepsView1() {
        Steps steps = new Steps()
                .setCurrent(0)
                .setItems(new StepItem("Finished", description),
                        new StepItem("In Progress", description, "Left 00:00:08"),
                        new StepItem("Waiting", description))
                .addChangeListener(event -> {
                    log.info("Steps Change Event：{}", event);
                });


        Button button = new Button("获取当前步骤")
                .addClickListener(event -> {
                    log.info("当前步骤是：{}", steps.getCurrent());
                });

        //
        add(steps, button);

    }
}
