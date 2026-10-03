package com.muyun.vaadin.antd.demo.view.treeselect;

import com.muyun.vaadin.antd.treeselect.props.TreeSelectItem;

import java.util.List;

/**
 * TreeSelectUtils
 *
 * @author muyun
 **/
public class TreeSelectUtils {

    private TreeSelectUtils() {
        // nop
    }


    /**
     * @return
     */
    public static List<TreeSelectItem<String>> getItems() {
        TreeSelectItem<String> item1 = new TreeSelectItem<>("1", "Node 1");
        {
            TreeSelectItem<String> item111 = new TreeSelectItem<>("1-1", "Child Node1");
            TreeSelectItem<String> item112 = new TreeSelectItem<>("1-2", "Child Node2");
            item1.setChildren(List.of(item111, item112));
        }
        TreeSelectItem<String> item2 = new TreeSelectItem<>("2", "Node2");
        return List.of(item1, item2);
    }


    /**
     * @return
     */
    public static List<TreeSelectItem<Long>> getItems2() {
        TreeSelectItem<Long> item1 = new TreeSelectItem<>(1L, "Node 1");
        {
            TreeSelectItem<Long> item111 = new TreeSelectItem<>(11L, "Child Node1");
            TreeSelectItem<Long> item112 = new TreeSelectItem<>(12L, "Child Node2");
            item1.setChildren(List.of(item111, item112));
        }
        TreeSelectItem<Long> item2 = new TreeSelectItem<>(2L, "Node2");
        return List.of(item1, item2);
    }
}