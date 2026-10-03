package com.muyun.vaadin.antd.demo.view.tree;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.tree.Tree;
import com.muyun.vaadin.antd.tree.props.TreeNode;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/tree1")
@SuppressWarnings("java:S1199")
@Slf4j
public class TreeView1 extends Div {

    public TreeView1() {
        Tree<String> tree = new Tree<>(String.class)
                .setTreeData(createTreeData())
                .setCheckable(true)
                .addSelectListener(event -> log.info("SelectEvent:" + event))
                .addCheckListener(event -> log.info("CheckEvent:" + event));
        //
        Button button = new Button("获取值")
                .addClickListener(e -> {
                    log.info("value:" + tree.getSelectedKeys());
                    log.info("value:" + tree.getCheckedKeys());
                });

        //
        add(tree, button);


        // 容器样式
        getStyle().setMarginTop("50px").setMarginLeft("50px");
    }


    /**
     * @return
     */
    List<TreeNode<String>> createTreeData() {
        TreeNode<String> treeNode1 = new TreeNode<>("1", "parent 1");
        {
            TreeNode<String> treeNode11 = new TreeNode<>("1-1", "parent 1-1");
            {
                TreeNode<String> treeNode111 = new TreeNode<>("1-1-1", "leaf 1-1-1");
                TreeNode<String> treeNode112 = new TreeNode<>("1-1-2", "leaf 1-1-2");
                treeNode11.setChildren(List.of(treeNode111, treeNode112));
            }
            TreeNode<String> treeNode12 = new TreeNode<>("1-2", "parent 1-2");
            treeNode1.setChildren(List.of(treeNode11, treeNode12));
            {
                TreeNode<String> treeNode121 = new TreeNode<>("1-2-1", "leaf 1-2-1");
                treeNode12.setChildren(List.of(treeNode121));
            }
        }
        return List.of(treeNode1);
    }


}
