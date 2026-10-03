package com.muyun.vaadin.antd.demo.view.mentions;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.mentions.Mentions;
import com.muyun.vaadin.antd.mentions.props.MentionsOption;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/mentions1")
@SuppressWarnings("java:S1199")
@Slf4j
public class MentionsView1 extends Div {

    public MentionsView1() {
        Mentions<String> mentions = new Mentions<String>()
                .setOptions(getOptions())
                .setValue("@afc163")
                .addChangeListener(event -> {
                    log.info("value changed, new Value:" + event.getText());
                })
                .addSelectListener(event -> {
                    log.info("select event:" + event);
                });
        //
        Button button = new Button("获取值")
                .addClickListener(e -> {
                    log.info("value:" + mentions.getValue());
                });

        //
        add(mentions, button);
    }

    /**
     * @return
     */
    List<MentionsOption<String>> getOptions() {
        List<MentionsOption<String>> options = List.of(
                MentionsOption.of("afc163", "afc163"),
                MentionsOption.of("zombie", "僵尸"),
                MentionsOption.of("yesmeck", "yesmeck"));
        return options;
    }
}
