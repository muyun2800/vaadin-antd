package com.muyun.vaadin.antd.demo.view.pagination;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.pagination.Pagination;
import com.muyun.vaadin.antd.space.Space;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/pagination3")
public class PaginationView3 extends Space {

    public PaginationView3() {
        // 创建分页组件并设置默认当前页和总条目数
        Pagination pagination1 = new Pagination()
                .setDefaultCurrent(2)
                .setTotal(85)
                .setShowSizeChanger(true)
                .setShowQuickJumper(true)
                .setShowTotal("total => `共${total}项`");

        //
        Pagination pagination2 = new Pagination()
                .setDefaultCurrent(5)
                .setTotal(85)
                .setShowSizeChanger(true)
                .setShowQuickJumper(true)
                .setShowTotal("(total,range) => `第${range[0]}-${range[1]}项 / 共${total}项`");
        // 添加到视图
        add(pagination1, pagination2);
        // 容器样式
        setDirection(Direction.VERTICAL);


    }
}
