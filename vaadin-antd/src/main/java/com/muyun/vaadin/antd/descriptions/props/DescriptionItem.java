package com.muyun.vaadin.antd.descriptions.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * DescriptionItem
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescriptionItem {

    /**
     * 内容的描述	ReactNode	-
     */
    private String label;


    /**
     * 可以带html标签
     */
    private String children;


    private String key;


    /**
     * 包含列的数量（filled 铺满当前行剩余部分）	number| filled | Screens, 默认值为1
     */
    private String span;


    public DescriptionItem(String label, String children) {
        this.label = label;
        this.children = children;
    }


    public DescriptionItem(String label, String children, String key) {
        this.label = label;
        this.children = children;
        this.key = key;
    }

    public DescriptionItem() {
    }
}



