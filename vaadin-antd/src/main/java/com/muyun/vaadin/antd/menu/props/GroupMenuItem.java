package com.muyun.vaadin.antd.menu.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * MenuItemGroupType
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupMenuItem extends MenuItem {

    String type = "group";

    List<MenuItem> children;

    public GroupMenuItem(String key, String label, String icon) {
        this.key = key;
        this.label = label;
        this.icon = icon;
    }

    public GroupMenuItem(String key, String label) {
        this.key = key;
        this.label = label;
    }

    public GroupMenuItem() {
    }

}