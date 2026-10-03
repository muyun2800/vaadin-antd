package com.muyun.vaadin.antd.demo.view.table;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.muyun.vaadin.antd.table.props.TableRowSelection;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 可以通过 rowSelection.type 属性指定选择类型，默认为 checkbox。
 *
 * @author muyun
 */
@Route("demo/table3")
public class TableView3RowSelection extends Div {

    public TableView3RowSelection() {
        Table table = new Table()
                .setColumns(getTableColumns())
                .setDataSource(getDataSource());
        //
        Flex flex = new Flex();
        {
            Button button1 = new Button("checkbox")
                    .addClickListener(e -> {
                        TableRowSelection rowSelection = new TableRowSelection().setType("checkbox");
                        table.setRowSelection(rowSelection);
                    });
            Button button2 = new Button("radio")
                    .addClickListener(e -> {
                        TableRowSelection rowSelection = new TableRowSelection().setType("radio");
                        table.setRowSelection(rowSelection);
                    });
            //
            flex.add(button1, button2);
        }
        add(table, flex);
    }

    private static List<TableColumn> getTableColumns() {
        //
        TableColumn column1 = new TableColumn("姓名", "name", "name")
                .setRender("""
                        (text) => <a>{text}</a>
                        """);

        TableColumn column2 = new TableColumn("年龄2", "age", "age");
        TableColumn column3 = new TableColumn("住址", "address", "address");
        TableColumn column4 = new TableColumn("标签", "tags", "tags");
        return List.of(column1, column2, column3, column4);
    }

    private static List<User> getDataSource() {
        User user1 = new User("1", "John Brown", 32, "New York No. 1 Lake Park")
                .setTags(List.of("nice", "developer"));
        User user2 = new User("2", "Jim Green", 42, "London No. 1 Lake Park")
                .setTags(List.of("loser"));
        User user3 = new User("3", "Joe Black", 32, "Sydney No. 1 Lake Park")
                .setTags(List.of("cool", "teacher"));
        return List.of(user1, user2, user3);
    }

    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Accessors(chain = true)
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
