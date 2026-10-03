package com.muyun.vaadin.antd.demo.view.table;

import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;

import java.util.List;

/**
 * 单元格自动省略 设置 column.ellipsis 可以让单元格内容根据宽度自动省略。
 *
 * @author muyun
 */
@Route("demo/table9")
public class TableView9Ellipsis extends Div {

    public TableView9Ellipsis() {
        Table table = new Table()
                .setColumns(getTableColumns())
                .setDataSource(getDataSource());
        //
        add(table);
    }

    private static List<TableColumn> getTableColumns() {
        //
        TableColumn column1 = new TableColumn("姓名", "name", "name");
        TableColumn column2 = new TableColumn("年龄", "age", "age");
        TableColumn column3 = new TableColumn("住址", "address", "address")
                .setEllipsis(true);
        List<TableColumn> columns = List.of(column1, column2, column3);
        return columns;
    }

    private static List<User> getDataSource() {
        User user1 = new User("1", "胡彦斌", 32,
                "New York No. 1 Lake Park, New York No. 1 Lake Park, New York No. 1 Lake Park, New York No. 1 Lake Park, " +
                "New York No. 1 Lake Park, New York No. 1 Lake Park, New York No. 1 Lake Park");
        User user2 = new User("2", "胡彦祖", 42, "西湖区湖底公园1号");
        List<User> dataSource = List.of(user1, user2);
        return dataSource;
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
