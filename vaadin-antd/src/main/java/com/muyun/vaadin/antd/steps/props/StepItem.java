package com.muyun.vaadin.antd.steps.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.steps.enums.StepsStatus;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * StepItem
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StepItem {

    String title;

    /**
     * 子标题
     */
    String subTitle;

    /**
     * 步骤的详情描述，可选
     */
    String description;

    /**
     * icon 步骤图标的类型，可选
     */
    String icon;

    /**
     * 指定状态。当不配置该属性时，会使用 Steps 的 current 来自动指定状态。可选：wait process finish error 默认值为 wait
     */
    StepsStatus status;

    /**
     * 禁用点击
     */
    boolean disabled;

    /**
     *
     */
    public StepItem() {
    }

    /**
     * @param title
     */
    public StepItem(String title) {
        this.title = title;
    }

    /**
     * @param title
     * @param description
     */
    public StepItem(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public StepItem(String title, String description, String subTitle) {
        this.title = title;
        this.description = description;
        this.subTitle = subTitle;
    }
}