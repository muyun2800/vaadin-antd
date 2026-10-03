package com.muyun.vaadin.antd.demo.view.radio;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.radio.RadioGroup;
import com.muyun.vaadin.antd.radio.enums.RadioGroupOptionType;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

import static com.muyun.vaadin.antd.demo.view.radio.RadioViewUtils.getRadioOptions;

/**
 * 用于设置 Radio options 类型。
 *
 * @author muyun
 */
@Route("demo/radio2")
public class RadioView2OptionType extends Space {

    public RadioView2OptionType() {
        RadioGroup<Integer> radioGroup = new RadioGroup<>(Integer.class)
                .setOptions(getRadioOptions())
                .setOptionType(RadioGroupOptionType.BUTTON);
        radioGroup.setValue(2);
        //
        add(radioGroup);
        // Space容器
        setDirection(Direction.VERTICAL);

    }


}
