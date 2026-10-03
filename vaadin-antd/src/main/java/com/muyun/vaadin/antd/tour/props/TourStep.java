package com.muyun.vaadin.antd.tour.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;
import org.apache.commons.lang3.StringUtils;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TourStep {


    /**
     * 获取引导卡片指向的元素，为空时居中于屏幕
     * 默认值：-
     **/
    private String target;


    /**
     * 是否显示箭头，包含是否指向元素中心的配置
     * 默认值：true
     **/
    private Boolean arrow;


    /**
     * 自定义关闭按钮
     * 默认值：true
     *
     * @since 5.9.0
     **/
    private String closeIcon;


    /**
     * 展示的图片或者视频，可以是html片断
     * 默认值：-
     **/
    private String cover;


    /**
     * 标题
     * 默认值：-
     **/
    private String title;


    /**
     * 主要描述部分
     * 默认值：-
     **/
    private String description;


    /**
     * 引导卡片相对于目标元素的位置
     * 默认值：bottom
     **/
    private String placement;


    /**
     * 关闭引导时的回调函数
     * 默认值：-
     **/
    private String onClose;


    /**
     * 是否启用蒙层，也可传入配置改变蒙层样式和填充色，默认跟随 Tour 的 mask 属性
     * 默认值：true
     **/
    private Boolean mask;


    /**
     * 类型，影响底色与文字颜色
     * 默认值：default
     **/
    private String type;


    /**
     * 下一步按钮的属性
     * 默认值：-
     **/
    private String nextButtonProps;


    /**
     * 上一步按钮的属性
     * 默认值：-
     **/
    private String prevButtonProps;


    /**
     * 是否支持当前元素滚动到视窗内，也可传入配置指定滚动视窗的相关参数，默认跟随 Tour 的 scrollIntoViewOptions 属性
     * 默认值：true
     *
     * @since 5.2.0
     **/
    private Boolean scrollIntoViewOptions;


    public TourStep() {
    }

    public TourStep(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public TourStep setCover(String cover) {
        this.cover = StringUtils.trim(cover);
        return this;
    }


}