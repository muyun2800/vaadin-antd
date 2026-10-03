package com.muyun.vaadin.antd.table.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TableRowSelection {

    public TableRowSelection() {
    }


    /**
     * 多选/单选
     * 默认值：checkbox
     **/
    private String type;


    /**
     * 设置单元格属性，用法与 Column 的 onCell 相同
     * 默认值：-
     *
     * @since 5.5.0
     **/
    private String onCell;


    /**
     * 选中项发生变化时的回调
     * 默认值：-
     *
     * @since info.type: 4.21.0
     **/
    private String onChange;


    /**
     * 设置选择列的对齐方式
     * 默认值：left
     *
     * @since 5.25.0
     **/
    private String align;


    /**
     * checkable 状态下节点选择完全受控（父子数据选中状态不再关联）
     * 默认值：true
     *
     * @since 4.4.0
     **/
    private Boolean checkStrictly;


    /**
     * 自定义列表选择框标题
     * 默认值：-
     **/
    private String columnTitle;


    /**
     * 自定义列表选择框宽度
     * 默认值：32px
     **/
    private Double columnWidth;


    /**
     * 把选择框列固定在左边
     * 默认值：-
     **/
    private Boolean fixed;


    /**
     * 选择框的默认属性配置
     * 默认值：-
     **/
    private String getCheckboxProps;


    /**
     * 隐藏全选勾选框与自定义选择项
     * 默认值：false
     *
     * @since 4.3.0
     **/
    private Boolean hideSelectAll;


    /**
     * 当数据被删除时仍然保留选项的 key
     * 默认值：-
     *
     * @since 4.4.0
     **/
    private Boolean preserveSelectedRowKeys;


    /**
     * 渲染勾选框，用法与 Column 的 render 相同
     * 默认值：-
     *
     * @since 4.1.0
     **/
    private String renderCell;


    /**
     * 指定选中项的 key 数组，需要和 onChange 进行配合
     * 默认值：[]
     **/
    private Integer selectedRowKeys;


    /**
     * 默认选中项的 key 数组
     * 默认值：[]
     **/
    private Integer defaultSelectedRowKeys;


    /**
     * 自定义选择项 配置项, 设为 true 时使用默认选择项
     * 默认值：true
     **/
    private Boolean selections;


    /**
     * 用户手动选择/取消选择某行的回调
     * 默认值：-
     **/
    private String onSelect;


    /**
     * 用户手动选择/取消选择所有行的回调
     * 默认值：-
     **/
    private String onSelectAll;


    /**
     * 用户手动选择反选的回调
     * 默认值：-
     **/
    private String onSelectInvert;


    /**
     * 用户清空选择的回调
     * 默认值：-
     **/
    private String onSelectNone;


    /**
     * 用户使用键盘 shift 选择多行的回调
     * 默认值：-
     **/
    private String onSelectMultiple;


}