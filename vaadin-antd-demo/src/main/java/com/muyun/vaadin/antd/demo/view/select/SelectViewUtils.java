package com.muyun.vaadin.antd.demo.view.select;

import com.muyun.vaadin.antd.select.props.SelectOption;

import java.util.List;

/**
 * SelectViewUtils
 *
 * @author muyun
 **/
public class SelectViewUtils {

    /**
     * @return
     */
    public static List<SelectOption<String>> getSelectOptions() {
        //@formatter:off
        List<SelectOption<String>> options1 = List.of(
                SelectOption.of("jack", "jack"),
                SelectOption.of("lucy", "lucy"),
                SelectOption.of("Yiminghe", "Yiminghe"));
        //@formatter:on
        return options1;
    }


}