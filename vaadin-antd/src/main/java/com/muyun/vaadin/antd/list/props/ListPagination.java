package com.muyun.vaadin.antd.list.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.pagination.enums.PaginationAlign;
import com.muyun.vaadin.antd.pagination.enums.PaginationPosition;
import com.muyun.vaadin.antd.pagination.enums.PaginationSize;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListPagination {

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
    PaginationPosition position;


    public ListPagination() {
    }

    public ListPagination(Integer pageSize) {
        this.pageSize = pageSize;
    }
}