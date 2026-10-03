package com.muyun.vaadin.antd.demo.view.table;

import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;

import java.util.List;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/table1")
public class TableView1 extends Div {

    public TableView1() {
        Table table = new Table()
                .setColumns(getTableColumns())
                .setDataSource(getDataSource());
        //
        add(table);
    }


    private static List<TableColumn> getTableColumns() {
        TableColumn column1 = new TableColumn("姓名", "name", "name");
        TableColumn column2 = new TableColumn("年龄", "age", "age");
        TableColumn column3 = new TableColumn("住址", "address", "address");
        return List.of(column1, column2, column3);
    }

    private static List<User> getDataSource() {
        User user1 = new User("1", "胡彦斌", 32, "西湖区湖底公园1号");
        User user2 = new User("2", "胡彦祖", 42, "西湖区湖底公园1号");
        return List.of(user1, user2);
    }

    @Data
    private static class User {
        private String key;
        private String name;
        private Integer age;
        private String address;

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
