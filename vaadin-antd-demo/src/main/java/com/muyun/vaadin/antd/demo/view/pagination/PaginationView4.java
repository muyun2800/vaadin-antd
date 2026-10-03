package com.muyun.vaadin.antd.demo.view.pagination;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.pagination.Pagination;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/pagination4")
@Slf4j
public class PaginationView4 extends Space {

    public PaginationView4() {
        Pagination pagination = new Pagination()
                .setDefaultCurrent(1)
                .setTotal(50)
                .addChangeListener(event -> log.info("当前页：" + event.getPage() + ", 页码:" + event.getPageSize()));

        // 添加到视图
        add(pagination);
        // Space容器
        setDirection(Direction.VERTICAL);
    }
}
