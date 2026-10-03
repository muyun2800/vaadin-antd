package com.muyun.vaadin.antd.demo.view.pagination;

import com.muyun.vaadin.antd.pagination.Pagination;
import com.muyun.vaadin.antd.pagination.enums.PaginationAlign;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/pagination2")
public class PaginationView2Align extends Div {
    public PaginationView2Align() {
        Pagination pagination1 = new Pagination()
                .setDefaultCurrent(1)
                .setTotal(50)
                .setAlign(PaginationAlign.START);
        //
        Pagination pagination2 = new Pagination()
                .setDefaultCurrent(1)
                .setTotal(50)
                .setAlign(PaginationAlign.CENTER);
        //
        Pagination pagination3 = new Pagination()
                .setDefaultCurrent(1)
                .setTotal(50)
                .setAlign(PaginationAlign.END);

        //
        add(pagination1, pagination2, pagination3);
        // 容器样式
        setWidthFull();
    }
}
