package com.muyun.vaadin.antd.demo.view.cascader;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.cascader.MultiCascader;
import com.muyun.vaadin.antd.cascader.props.CascaderOption;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/cascader2")
@SuppressWarnings("java:S1199")
@Slf4j
public class CascaderView2Multi extends Div {

    public CascaderView2Multi() {
        MultiCascader<String> cascader = new MultiCascader<>(String.class)
                .setOptions(getCascaderOptions())
                .setPlaceholder("Please select")
                .setShowSearch(true)
                .addChangeListener(event -> log.info("ChangeEvent:" + event))
                .addSearchListener(event -> log.info("SearchEvent:" + event));
        //
        Button button = new Button("获取值")
                .addClickListener(e -> {
                    List<List<String>> values = cascader.getValue();
                    log.info("cascader getValue(): {}", values);
                });
        add(cascader, button);
    }


    /**
     * @return
     */
    private static List<CascaderOption<String>> getCascaderOptions() {
        CascaderOption<String> option1 = CascaderOption.of("zhejiang", "Zhejiang");
        {
            CascaderOption<String> option11 = CascaderOption.of("hangzhou", "Hangzhou");
            {
                CascaderOption<String> option111 = CascaderOption.of("xihu", "Xihu");
                option11.setChildren(List.of(option111));
            }
            option1.setChildren(List.of(option11));
        }
        CascaderOption<String> option2 = CascaderOption.of("jiangsu", "Jiangsu");
        {
            CascaderOption<String> option21 = CascaderOption.of("nanjing", "Nanjing");
            {
                CascaderOption<String> option211 = CascaderOption.of("zhonghuamen", "Zhong Hua Men");
                option21.setChildren(List.of(option211));
            }
            option2.setChildren(List.of(option21));
        }
        return List.of(option1, option2);
    }
}
