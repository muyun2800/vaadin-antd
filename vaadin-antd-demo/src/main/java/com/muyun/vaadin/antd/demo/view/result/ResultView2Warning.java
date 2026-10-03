package com.muyun.vaadin.antd.demo.view.result;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.result.Result;
import com.muyun.vaadin.antd.result.enums.ResultStatus;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/result2")
@SuppressWarnings("java:S1199")
public class ResultView2Warning extends Div {
    public ResultView2Warning() {
        Result result = new Result(ResultStatus.WARNING)
                .setTitle("Successfully Purchased Cloud Server ECS!")
                .setSubTitle("Order number: 2017182818828182881 Cloud server " +
                             "configuration takes 1-5 minutes, please wait.")
                .setExtra(getExtraDiv());
        //
        add(result);

    }

    private static Div getExtraDiv() {
        Div extraDiv = new Div();
        {
            Button button1 = new Button("Go Console", ButtonType.PRIMARY);
            Button button2 = new Button("Buy Again");
            extraDiv.add(button1, button2);
        }
        return extraDiv;
    }
}
