package com.muyun.vaadin.antd.demo.view.table;

import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 表格支持树形数据的展示，当数据中有 children 字段时会自动展示为树形表格，如果不需要或配置为其他字段可以用 childrenColumnName 进行配置。
 * <p>
 * 可以通过设置 indentSize 以控制每一层的缩进宽度。
 *
 * @author muyun
 */
@Route("demo/table6")
@Slf4j
public class TableView6Tree extends Div {

    public TableView6Tree() {
        Table table1 = new Table()
                .setColumns(getTableColumns())
                .setDataSource(getDataSource());
        //
        add(table1);
    }

    private static List<TableColumn> getTableColumns() {
        //
        TableColumn column1 = new TableColumn("姓名", "name", "name");
        TableColumn column2 = new TableColumn("年龄", "age", "age");
        TableColumn column3 = new TableColumn("住址", "address", "address");
        List<TableColumn> columns = List.of(column1, column2, column3);
        return columns;
    }

    private static List<User> getDataSource() {
        User user1 = new User("1", "John Brown", 60, "New York No. 1 Lake Park");
        {
            User user11 = new User("11", "John Brown", 42, "New York No. 2 Lake Park");
            User user12 = new User("12", "John Brown jr.", 30, "New York No. 3 Lake Park");
            {
                User user121 = new User("121", "Jimmy Brown", 16, "New York No. 3 Lake Park");
                user12.setChildren(List.of(user121));
            }
            User user13 = new User("13", "Jim Green sr.", 72, "London No. 1 Lake Park");
            {
                User user131 = new User("131", "Jim Green", 42, "London No. 2 Lake Park");
                {
                    User user1311 = new User("1311", "Jim Green jr.", 25, "London No. 3 Lake Park");
                    User user1312 = new User("1312", "Jimmy Green sr.", 18, "London No. 4 Lake Park");
                    user131.setChildren(List.of(user1311, user1312));
                }
                user13.setChildren(List.of(user131));
            }
            //
            user1.setChildren(List.of(user11, user12, user13));
        }

        User user2 = new User("2", "Joe Black", 32, "Sydney No. 1 Lake Park");
        //
        List<User> dataSource = List.of(user1, user2);
        log.info("dataSource = " + dataSource);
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
