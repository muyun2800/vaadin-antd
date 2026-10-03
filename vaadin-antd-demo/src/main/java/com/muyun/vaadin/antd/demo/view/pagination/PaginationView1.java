package com.muyun.vaadin.antd.demo.view.pagination;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.pagination.Pagination;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/pagination1")
public class PaginationView1 extends Space {

    public PaginationView1() {
        // 创建分页组件并设置默认当前页和总条目数
        Pagination pagination = new Pagination()
                .setDefaultCurrent(1)
                .setTotal(50);
        // 添加到视图
        add(pagination);
        // Space容器
        setDirection(Direction.VERTICAL);
    }
}
