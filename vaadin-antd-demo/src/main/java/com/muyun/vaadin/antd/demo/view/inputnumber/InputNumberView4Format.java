package com.muyun.vaadin.antd.demo.view.inputnumber;

import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.math.BigDecimal;

/**
 * todo 实现格式化
 * 通过 formatter 格式化数字，以展示具有具体含义的数据，往往需要配合 parser 一起使用。
 *
 * @author muyun
 */
@Route("demo/input-number4")
public class InputNumberView4Format extends Div {


    public InputNumberView4Format() {
        // 数字格式化，带千分为
        InputNumber<BigDecimal> input1 = new InputNumber<>(BigDecimal.class)
                .setDefaultValue(new BigDecimal("11222.33"));
        input1.setFormatterScript(InputNumber.DEFAULT_FORMATTER_SCRIPT_1);
        input1.setParserScript(InputNumber.DEFAULT_PARSER_SCRIPT_1);

        // 货币 格式化
        InputNumber<BigDecimal> input2 = new InputNumber<>(BigDecimal.class)
                .setDefaultValue(new BigDecimal("11222.33"));
        input2.setFormatterScript("""
                (value) => {
                    return new Intl.NumberFormat("zh-CN", { style: "currency", currency: "CNY" }).format(value);
                }
                """);
        input2.setParserScript("""
                (value) => {
                    const newValue = value.replace(
                        new RegExp(`¥\\\\s?|(,*)`, 'g'),
                        '',
                    )
                    return newValue;
                }
                """);
        //
        add(input1, new Divider(), input2);


    }
}
