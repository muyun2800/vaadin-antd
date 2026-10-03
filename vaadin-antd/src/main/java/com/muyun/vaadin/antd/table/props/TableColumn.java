package com.muyun.vaadin.antd.table.props;

import cn.hutool.core.text.CharSequenceUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.table.enums.TableColumnAlign;
import com.muyun.vaadin.antd.table.enums.TableColumnFilterMode;
import com.muyun.vaadin.antd.table.enums.TableColumnSortOrder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * Column
 *
 * @author muyun
 **/
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@Accessors(chain = true)
public class TableColumn {

    public static final String SORTER_DESC = "desc";

    public static final String SORTER_ASC = "asc";

    /**
     * 升序排序的函数模板
     */
    private static final String SORT_FUNCTION_TEMPLATE = """
            (a, b) => a.{} - b.{}
            """;


    /**
     * 列头显示文字
     */
    private String title;

    /**
     * 列的 key，会作为 React 的 key
     */
    private String key;

    /**
     * 列数据在数据项中对应的路径，支持通过数组查询嵌套路径
     */
    private String dataIndex;

    /**
     * 设置列的对齐方式
     * 默认值： left
     */
    private TableColumnAlign align;

    /**
     * 列的样式类名
     */
    private String className;

    /**
     * 列的列宽
     */
    private Integer colSpan;

    /**
     * 默认筛选值
     */
    private List<String> defaultFilteredValue;

    /**
     * 点击重置按钮的时候，是否恢复默认筛选值
     */
    private Boolean filterResetToDefaultFilteredValue;

    /**
     * 列的排序顺序
     */
    private TableColumnSortOrder defaultSortOrder;

    /**
     * 列是否支持超出隐藏
     */
    private Boolean ellipsis;

    /**
     * 标识数据是否经过过滤，筛选图标会高亮
     */
    private Boolean filterDropdown;

    /**
     * 筛选的受控属性，外界可用此控制列的筛选状态，值为已筛选的
     */
    private List<String> filteredValue;

    /**
     * 自定义 filter 图标。
     */
    private Boolean filterIcon;

    /**
     * 是否在筛选菜单关闭时触发筛选
     */
    private Boolean filterOnClose;

    /**
     * 是否多选
     */
    private Boolean filterMultiple;

    /**
     * 指定筛选菜单的用户界面
     */
    private TableColumnFilterMode filterMode;

    /**
     * 筛选菜单项是否可搜索 boolean | function(input, record):boolean
     */
    private Boolean filterSearch;

    /**
     * 表头的筛选菜单项
     */
    private List<Object> filters;

    /**
     * 自定义下拉属性，在 <5.22.0 之前可用 filterDropdownOpen 和 onFilterDropdownOpenChange
     */
    private String filterDropdownProps;

    /**
     * 列是否固定，可选 true (等效于 left) left right
     */
    private String fixed;

    /**
     * 生成复杂数据的渲染函数，参数分别为当前单元格值，当前行数据，行索引
     */
    private String render;

    /**
     * 响应式 breakpoint 配置列表。未设置则始终可见。 Breakpoint[] - 4.2.0
     */
    private String responsive;

    /**
     * 设置列范围 row | rowgroup
     */
    private String rowScope;

    /**
     * 自定义单元格渲染时机 (record, prevRecord) => boolean 默认值： -
     */
    private String shouldCellUpdate;

    /**
     * 支持的排序方式，覆盖 Table 中 sortDirections， 取值为 ascend descend
     */
    private String showSorterTooltip;

    /**
     * 支持的排序方式，覆盖 Table 中 sortDirections， 取值为 ascend descend Array [ascend, descend]
     */
    private String sortDirections;

    /**
     * 排序函数，本地排序使用一个函数(参考 Array.sort 的 compareFunction)。需要服务端排序可设为 true（单列排序） 或 { multiple: number }（多列排序） function |
     * boolean | { compare: function, multiple: number }
     */
    private Object sorter;

    /**
     * todo 待实现 这个和 defaultSortOrder的区别
     * 排序的受控属性，外界可用此控制列的排序，可设置为 ascend descend null
     */
    private String sortOrder;

    /**
     * 自定义 sort 图标 (props: { sortOrder }) => ReactNode - 5.6.0
     */
    private String sortIcon;

    /**
     * 列宽度（指定了也不生效？） string | number -
     */
    private Number width;

    /**
     * 最小列宽度，只在 tableLayout="auto" 时有效 number - 5.21.0
     */
    private Number minWidth;

    /**
     * 隐藏列
     */
    private Boolean hidden;

    /**
     * 设置单元格属性 function(record, rowIndex) -
     */
    private String onCell;

    /**
     * 本地模式下，确定筛选的运行函数 function -
     */
    private String onFilter;

    /**
     * 设置头部单元格属性 function(column) -
     */
    private String onHeaderCell;

    /**
     * @param title
     * @param dataIndex
     * @param key
     */
    public TableColumn(String title, String dataIndex, String key) {
        this.title = title;
        this.key = key;
        this.dataIndex = dataIndex;
    }

    /**
     *
     */
    public TableColumn() {
    }


    /**
     * @param sortType asc | desc
     */
    public TableColumn setSortFieldsAndSortType(String fieldName, String sortType) {
        this.sorter = CharSequenceUtil.format(SORT_FUNCTION_TEMPLATE, fieldName, fieldName);
        if (CharSequenceUtil.equals(sortType, SORTER_ASC)) {
            this.setDefaultSortOrder(TableColumnSortOrder.ASCEND);
        } else if (CharSequenceUtil.equals(sortType, SORTER_DESC)) {
            this.setDefaultSortOrder(TableColumnSortOrder.DESCEND);
        }
        return this;
    }


    public TableColumn setSorterBoolean(Boolean hasSorter) {
        this.sorter = hasSorter;
        return this;
    }


}