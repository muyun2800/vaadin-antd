package com.muyun.vaadin.antd.demo.view.steps;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.steps.Steps;
import com.muyun.vaadin.antd.steps.props.StepItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 切换步骤
 *
 * @author muyun
 */
@Route("demo/steps4")
public class StepsView4Switch extends Div {

    public StepsView4Switch() {
        Steps steps = new Steps()
                .setItems(new StepItem("第1步"),
                        new StepItem("第2步"),
                        new StepItem("第3步"));
        //
        Flex flex = new Flex();
        {
            Button button1 = new Button("第1步")
                    .addClickListener(event -> steps.setCurrent(0));
            //
            Button button2 = new Button("第2步")
                    .addClickListener(event -> steps.setCurrent(1));
            //
            Button button3 = new Button("第3步")
                    .addClickListener(event -> steps.setCurrent(2));
            //
            flex.add(button1, button2, button3);
        }
        //
        add(steps, new Divider(), flex);
    }
}
