package com.muyun.vaadin.antd.treeselect.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;


/**
 * TransferItem
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TreeSelectItem<T> {
    T value;

    String title;


    List<TreeSelectItem<T>> children;


    public TreeSelectItem(T value, String title) {
        this.value = value;
        this.title = title;
    }

    public TreeSelectItem() {
    }


    @SafeVarargs
    public final TreeSelectItem<T> setChildren(TreeSelectItem<T>... children) {
        this.children = List.of(children);
        return this;
    }

    public TreeSelectItem<T> setChildren(List<TreeSelectItem<T>> children) {
        this.children = children;
        return this;
    }


}


