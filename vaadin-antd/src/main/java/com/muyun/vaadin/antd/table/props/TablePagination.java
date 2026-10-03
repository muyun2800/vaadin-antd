package com.muyun.vaadin.antd.table.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.pagination.enums.PaginationAlign;
import com.muyun.vaadin.antd.pagination.enums.PaginationSize;
import com.muyun.vaadin.antd.table.enums.TablePaginationPosition;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * TablePaginationP
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TablePagination {


    PaginationAlign align;

    Integer pageSize;


    Integer current;


    Boolean showQuickJumper;

    /**
     * 'default' | 'small'
     */
    PaginationSize size;

    /**
     *
     */
    Boolean responsive;

    Integer totalBoundaryShowSizeChanger;


    Boolean showSizeChanger;

    List<Integer> pageSizeOptions;

    /**
     *
     */
    TablePaginationPosition position;


    public TablePagination() {
    }

    public TablePagination(Integer pageSize) {
        this.pageSize = pageSize;
    }
}