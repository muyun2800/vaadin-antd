package com.muyun.vaadin.antd.pagination.event;

import com.muyun.vaadin.antd.pagination.Pagination;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("paginationChange")
@Getter
@ToString
public class PaginationChangeEvent extends ComponentEvent<Pagination> {

    /**
     * 页号，从1开始
     */
    private int page;

    private int pageSize;

    public PaginationChangeEvent(Pagination source, boolean fromClient,
                                 @EventData("event.detail.page") int page, @EventData("event.detail.pageSize") int pageSize) {
        super(source, fromClient);
        //
        this.page = page;
        this.pageSize = pageSize;

    }

}
