package com.muyun.vaadin.antd.demo.view.result;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.muyun.vaadin.antd.result.Result;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 自定义 icon。
 *
 * @author muyun
 */
@Route("demo/result4")
@SuppressWarnings("java:S1199")
public class ResultView4Icon extends Div {

    public ResultView4Icon() {
        Result result = new Result()
                .setTitle("Great, we have done all the operations!")
                .setIcon(Icon.of(IconName.SMILE_OUTLINED))
                .setExtra(getExtraDiv());
        //
        add(result);
    }

    private static Div getExtraDiv() {
        Div extraDiv = new Div();
        {
            Button button1 = new Button("Next", ButtonType.PRIMARY);
            extraDiv.add(button1);
        }
        return extraDiv;
    }
}
