package com.muyun.vaadin.antd.demo.view.table;

import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.enums.TableSize;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;

import java.util.List;

/**
 * 两种紧凑型的列表，小型列表只用于对话框内。
 *
 * @author muyun
 */
@Route("demo/table5")
public class TableView5Size extends Div {

    public TableView5Size() {
        Table table1 = new Table()
                .setSize(TableSize.MIDDLE)
                .setColumns(getTableColumns())
                .setDataSource(getDataSource());
        //
        Table table2 = new Table()
                .setSize(TableSize.SMALL)
                .setColumns(getTableColumns())
                .setDataSource(getDataSource());
        //
        add(table1, table2);
    }


    private static List<TableColumn> getTableColumns() {
        TableColumn column1 = new TableColumn("姓名", "name", "name");
        TableColumn column2 = new TableColumn("年龄", "age", "age");
        TableColumn column3 = new TableColumn("住址", "address", "address");
        return List.of(column1, column2, column3);
    }

    private static List<User> getDataSource() {
        User user1 = new User("1", "John Brown", 32, "New York No. 1 Lake Park");
        User user2 = new User("2", "Jim Green", 42, "London No. 1 Lake Park");
        User user3 = new User("3", "Joe Black", 32, "Sydney No. 1 Lake Park");
        List<User> dataSource = List.of(user1, user2, user3);
        return dataSource;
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
