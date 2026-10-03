package com.muyun.vaadin.antd.demo.view.table;

import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;

import java.util.List;

/**
 * 设置字段的默认排序方式，
 *
 * @author muyun
 */
@Route("demo/table4")
public class TableView4Sorter extends Div {

    public static final String ADDRESS = "address";

    public TableView4Sorter() {
        Table table = new Table()
                .setColumns(getTableColumns())
                .setDataSource(getDataSource());
        //
        add(table);
    }


    private static List<User> getDataSource() {
        User user1 = new User("1", "John Brown", 32, "New York No. 1 Lake Park");
        User user2 = new User("2", "Jim Green", 42, "London No. 1 Lake Park");
        User user3 = new User("3", "Joe Black", 32, "Sydney No. 1 Lake Park");
        List<User> dataSource = List.of(user1, user2, user3);
        return dataSource;
    }

    private static List<TableColumn> getTableColumns() {
        TableColumn column1 = new TableColumn("姓名", "name", "name")
                .setSortFieldsAndSortType("name", "asc");
        TableColumn column2 = new TableColumn("年龄2", "age", "age")
                .setSortFieldsAndSortType("age", "desc");
        TableColumn column3 = new TableColumn("住址", ADDRESS, ADDRESS)
                .setSortFieldsAndSortType(ADDRESS, "asc");
        List<TableColumn> columns = List.of(column1, column2, column3);
        return columns;
    }

    @Data
    private static class User {
        String key;
        String name;
        Integer age;
        String address;

        List<String> tags;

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
