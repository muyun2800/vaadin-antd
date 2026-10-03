package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.form.Form;
import com.muyun.vaadin.antd.form.FormItem;
import com.muyun.vaadin.antd.input.Input;
import com.muyun.vaadin.antd.input.InputPassword;
import com.muyun.vaadin.antd.input.InputSearch;
import com.muyun.vaadin.antd.input.InputTextArea;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.select.Select;
import com.muyun.vaadin.antd.select.props.SelectOption;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * form的 reset 和 clear
 *
 * @author muyun
 */
@Route("demo/input11")
public class InputView11 extends Div {

    public InputView11() {
        Form form = new Form();
        {
            Input input1 = new Input()
                    .setDefaultValue("Input initial value");
            //
            InputTextArea input2 = new InputTextArea()
                    .setDefaultValue("InputTextArea initial value");
            //
            InputPassword input3 = new InputPassword()
                    .setDefaultValue("InputPassword initial value");
            //
            InputSearch input4 = new InputSearch()
                    .setDefaultValue("InputSearch initial value")
                    .setEnterButton(true);

            //
            InputNumber<Integer> input5 = new InputNumber<>(Integer.class)
                    .setDefaultValue(100);


            // 其它输入框， 比如select checkbox radio
            Select<Integer> select = new Select<>(Integer.class)
                    .setOptions(List.of(SelectOption.of(1, "1级"),
                            SelectOption.of(2, "2级"),
                            SelectOption.of(3, "3级")))
                    .setDefaultValue(2);

            // formItem
            FormItem formItem1 = new FormItem()
                    .setLabel("label")
                    .setName("username")
                    .setHtmlFor("basic_username")
                    .setHasFeedback(true)
                    .add(new Input().setDefaultValue("FormItem initial value"));

            //
            Button resetButton = new Button("重置表单");
            resetButton.addClickListener(e -> {
                form.reset();
            });
            //
            Button clearButton = new Button("清空表单", ButtonType.PRIMARY);
            clearButton.addClickListener(e -> {
                form.clear();
            });

            //
            form.add(input1, input2, input3, input4, input5, formItem1,
                    select,
                    new Divider(),
                    resetButton, clearButton);
        }

        add(form);
        //
        getStyle().setWidth("400px");
    }
}
