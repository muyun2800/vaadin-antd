package com.muyun.vaadin.antd.demo.view.radio;

import com.muyun.vaadin.antd.radio.props.RadioOption;

import java.util.List;

/**
 * RadioViewUtils
 *
 * @author muyun
 **/
public class RadioViewUtils {


    public static List<RadioOption<Integer>> getRadioOptions() {
        List<RadioOption<Integer>> options = List.of(
                RadioOption.of(1, "Option A"),
                RadioOption.of(2, "Option B"),
                RadioOption.of(3, "Option C"));
        return options;
    }


}