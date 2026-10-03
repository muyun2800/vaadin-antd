package com.muyun.vaadin.antd.configprovider;

import com.muyun.vaadin.antd.configprovider.props.ThemeConfig;
import com.muyun.vaadin.antd.select.props.SelectOption;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.internal.JsonUtils;
import elemental.json.JsonObject;

import java.util.List;

/**
 * @author muyun
 **/
@JsModule("./antd/common/store/config-provider.js")
public class ConfigProvider {

    private ConfigProvider() {
        // nop
    }


    /**
     * @param localeName
     */
    public static void setLocale(String localeName) {
        UI.getCurrent().getElement().executeJs("window.vaadin.antd.configprovider.setLocaleName($0)", localeName);
    }


    /**
     * @param theme
     */
    public static void setTheme(ThemeConfig theme) {
        // 先转为 JsonValue才能作为参数传递给JS
        JsonObject jsonObject = JsonUtils.beanToJson(theme);

        UI.getCurrent().getElement().executeJs("window.vaadin.antd.configprovider.setTheme($0)", jsonObject);
    }


    /**
     * @return
     */
    public static List<SelectOption<String>> getPrimaryColorOptions() {
        return List.of(SelectOption.of("#1890ff", "拂晓蓝（默认）"),
                SelectOption.of("#f5222d", "薄暮（红色系）"),
                SelectOption.of("#fa541c", "火山（橙红系）"),
                SelectOption.of("#faad14", "日暮（橙黄系）"),
                SelectOption.of("#a0d911", "青柠（黄绿系）"),
                SelectOption.of("#52c41a", "极光绿（绿色系）"),
                SelectOption.of("#13c2c2", "科技蓝（青蓝系））"),
                SelectOption.of("#2f54eb", "极客蓝（深蓝/紫蓝系）"),
                SelectOption.of("#722ed1", "酱紫（紫色系）")
        );
    }


}