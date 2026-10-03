package com.muyun.vaadin.antd.anchor.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnchorItem {

    public AnchorItem() {
    }


    public AnchorItem(String key, String href, String title) {
        this.key = key;
        this.href = href;
        this.title = title;
    }


    /**
     * 唯一标志
     * 默认值：-
     **/
    private String key;


    /**
     * 锚点链接
     * 默认值：-
     **/
    private String href;


    /**
     * 该属性指定在何处显示链接的资源
     * 默认值：-
     **/
    private String target;


    /**
     * 文字内容
     * 默认值：-
     **/
    private String title;


    /**
     * 嵌套的 Anchor Link，注意：水平方向该属性不支持
     * 默认值：-
     **/
    private String children;


    /**
     * 替换浏览器历史记录中的项目 href 而不是推送它
     * 默认值：false
     *
     * @since 5.7.0
     **/
    private Boolean replace;


}