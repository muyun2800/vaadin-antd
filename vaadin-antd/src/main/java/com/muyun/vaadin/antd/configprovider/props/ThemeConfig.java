package com.muyun.vaadin.antd.configprovider.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * ThemeConfig
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ThemeConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    DesignToken token;


    /**
     * 用于修改 Seed Token 到 Map Token 的算法。
     * <p>
     * 默认算法 theme.defaultAlgorithm
     * 暗色算法 theme.darkAlgorithm
     * 紧凑算法 theme.compactAlgorithm
     */
    List<String> algorithm;


    /**
     * 用于修改各个组件的 Component Token 以及覆盖该组件消费的 Alias Token。
     */
    ComponentsConfig components;


    /**
     * 是否继承外层 `ConfigProvider` 中配置的主题。
     */
    Boolean inherit;


}