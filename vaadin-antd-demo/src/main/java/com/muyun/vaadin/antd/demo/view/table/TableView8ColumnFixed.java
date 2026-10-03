package com.muyun.vaadin.antd.demo.view.table;

import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.muyun.vaadin.antd.table.props.TableScroll;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 固定列 对于列数很多的数据，可以固定前后的列，横向滚动查看其它数据，需要和 scroll.x 配合使用。
 *
 * @author muyun
 */
@Route("demo/table8")
public class TableView8ColumnFixed extends Div {

    public TableView8ColumnFixed() {
        Table table1 = new Table()
                .setColumns(getTableColumns())
                .setDataSource(getDataSource())
                .setPagination(false)
                .setScroll(new TableScroll()
                        .setX("max-content"));
        //
        add(table1);
    }

    private static List<TableColumn> getTableColumns() {
        //
        List<TableColumn> columns = new ArrayList<>();
        TableColumn column1 = new TableColumn("Full Name", "name", "name")
                .setFixed("left")
                .setWidth(100);
        columns.add(column1);
        //
        TableColumn column2 = new TableColumn("Age", "age", "age")
                .setFixed("left")
                .setSorterBoolean(true);
        columns.add(column2);
        //
        for (int i = 0; i < 20; i++) {
            TableColumn column = new TableColumn("Column " + i, "address", Integer.toString(i));
            columns.add(column);
        }
        TableColumn column50 = new TableColumn("Action", "", "operation")
                .setFixed("right")
                .setWidth(100)
                .setRender(" () => <a>action</a>");
        columns.add(column50);
        return columns;
    }

    private static List<User> getDataSource() {
        User user1 = new User("1", "Olivia", 32, "New York Park");
        User user2 = new User("2", "Ethan", 40, "London Park");
        List<User> dataSource = List.of(user1, user2);
        return dataSource;
    }

    @Data
    private static class User {
        String key;
        String name;
        Integer age;
        String address;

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
