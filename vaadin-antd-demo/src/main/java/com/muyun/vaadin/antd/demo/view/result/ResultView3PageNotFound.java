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
@Route("demo/result3")
@SuppressWarnings("java:S1199")
public class ResultView3PageNotFound extends Div {


    public ResultView3PageNotFound() {
        Result result = new Result(ResultStatus.ERROR_404)
                .setTitle("404")
                .setSubTitle("Sorry, the page you visited does not exist.")
                .setExtra(getExtraDiv());
        //
        add(result);
    }

    private static Div getExtraDiv() {
        Div extraDiv = new Div();
        {
            Button button1 = new Button("Back Home", ButtonType.PRIMARY);
            extraDiv.add(button1);
        }
        return extraDiv;
    }
}
