package com.muyun.vaadin.antd.demo.view.autocomplete;

import cn.hutool.core.util.StrUtil;
import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.muyun.vaadin.antd.autocomplete.event.AutoCompleteSearchEvent;
import com.muyun.vaadin.antd.autocomplete.event.AutoCompleteSelectEvent;
import com.muyun.vaadin.antd.autocomplete.props.AutoCompleteOption;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/auto-complete1")
@SuppressWarnings("java:S1199")
@Slf4j
public class AutoCompleteView1 extends Div {
    AutoComplete<String> autoComplete;

    public AutoCompleteView1() {

        autoComplete = new AutoComplete<String>()
                .setPlaceholder("input here")
                .setOptions(getCompleteOptions())
                .setReactStyle(ReactStyle.of("width", "200px"))
                .addSelectListener(this::handleSelectEvent)
                .addSearchListener(this::handleSearchEvent);
        add(autoComplete);
    }


    private void handleSelectEvent(AutoCompleteSelectEvent event) {
        log.info("selectEvent:" + event);
    }

    /**
     * @param event
     */
    private void handleSearchEvent(AutoCompleteSearchEvent event) {
        log.info("searchEvent:" + event);
        String searchText = event.getValue();
        List<AutoCompleteOption<String>> newOption =
                getCompleteOptions().stream()
                                    .filter(option -> StrUtil.containsIgnoreCase(option.getLabel(), searchText))
                                    .toList();
        autoComplete.setOptions(newOption);
    }

    /**
     * @return
     */
    List<AutoCompleteOption<String>> getCompleteOptions() {
        List<AutoCompleteOption<String>> options = List.of(
                AutoCompleteOption.of("Bei Jing", "Bei Jing"),
                AutoCompleteOption.of("He Bei", "He Bei"),
                AutoCompleteOption.of("Hu Bei", "Hu Bei")
        );
        return options;
    }
}
