package com.muyun.vaadin.antd.demo.view.checkbox;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.checkbox.CheckboxGroup;
import com.muyun.vaadin.antd.checkbox.props.CheckboxOption;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/checkbox2")
@Slf4j
public class CheckboxView2Group extends Div {

    public CheckboxView2Group() {

        CheckboxGroup<Integer> checkboxGroup1 = new CheckboxGroup<>(Integer.class)
                .setOptions(getCheckboxOptions())
                .addChangeListener(event -> {
                    log.info("event = " + event.getCheckedList());
                });
        checkboxGroup1.setValue(List.of(2, 3));
        //
        Button button1 = new Button("获取值")
                .addClickListener(e -> {
                    log.info("checkboxGroup1: " + checkboxGroup1.getValue());
                    checkboxGroup1.setLayout(Layout.VERTICAL);
                });
        //
        add(checkboxGroup1, button1);

    }

    private static List<CheckboxOption<Integer>> getCheckboxOptions() {
        // @formatter:off
        List<CheckboxOption<Integer>> options1 = List.of(
                CheckboxOption.of(1, "Option A"),
                CheckboxOption.of(2, "Option B"),
                CheckboxOption.of(3, "Option C"));
        // @formatter:on
        return options1;
    }
}
