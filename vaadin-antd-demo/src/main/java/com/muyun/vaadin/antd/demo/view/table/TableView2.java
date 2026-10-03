package com.muyun.vaadin.antd.demo.view.table;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/table2")
public class TableView2 extends Div {

    public TableView2() {
        Table table = new Table()
                .setColumns(getTableColumns())
                .setDataSource(getDataSource());
        //
        add(table);
    }

    private static List<TableColumn> getTableColumns() {
        //
        TableColumn column1 = new TableColumn("姓名", "name", "name")
                .setRender("""
                        (text) => <a>{text}</a>
                        """);
        //
        TableColumn column2 = new TableColumn("年龄2", "age", "age");
        TableColumn column3 = new TableColumn("住址", "address", "address");
        TableColumn column4 = new TableColumn("标签", "tags", "tags")
                .setRender("""
                        (_, { tags }) => (
                        <>
                            {tags.map((tag) => {
                                let color = tag.length > 5 ? 'geekblue' : 'green';
                                if (tag === 'loser') {
                                    color = 'volcano';
                                }
                                return (
                                    <Tag color={color} key={tag}>
                                      {tag.toUpperCase()}
                                    </Tag>
                                );
                            })}
                        </>
                        )
                        """);
        TableColumn column5 = new TableColumn("操作", "action", "action")
                .setRender("""
                        (_, record) => (
                        <Space size="middle">
                        <a>Invite {record.name}</a>
                        <a>Delete</a>
                        </Space>
                        )
                        """);
        return List.of(column1, column2, column3, column4, column5);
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
