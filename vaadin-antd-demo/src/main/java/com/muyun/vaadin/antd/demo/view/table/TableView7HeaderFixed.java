package com.muyun.vaadin.antd.demo.view.table;

import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.muyun.vaadin.antd.table.props.TablePagination;
import com.muyun.vaadin.antd.table.props.TableScroll;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * 固定表头.
 * 方便一页内展示大量数据。
 * 需要指定 column 的 width 属性，否则列头和内容可能不对齐。
 *
 * @author muyun
 */
@Route("demo/table7")
@Slf4j
public class TableView7HeaderFixed extends Div {

    public TableView7HeaderFixed() {
        Table table1 = new Table()
                .setColumns(getTableColumns())
                .setDataSource(getDataSource())
                .setPagination(new TablePagination(50))
                .setScroll(new TableScroll(55 * 5) {
                })
                .addChangeListener(event -> log.info("event:" + event));

        //
        add(table1);
    }

    private static List<TableColumn> getTableColumns() {
        //
        TableColumn column1 = new TableColumn("Name", "name", "name");
        column1.setWidth(150);
        TableColumn column2 = new TableColumn("Age", "age", "age");
        column2.setWidth(150);
        TableColumn column3 = new TableColumn("Address", "address", "address");
        List<TableColumn> columns = List.of(column1, column2, column3);
        return columns;
    }

    private static List<User> getDataSource() {
        List<User> dataSource = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            User user = new User("" + i, "John Brown " + i, 32, "New York No. 1 Lake Park");
            dataSource.add(user);
        }
        return dataSource;
    }

    @Data
    private static class User {
        String key;
        String name;
        Integer age;
        String address;

        List<User> children;

        public User(String key, String name, Integer age, String address) {
            this.key = key;
            this.name = name;
            this.age = age;
            this.address = address;
        }

        public User() {
        }
    }

}
