package com.muyun.vaadin.antd.dropdown.props;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.common.enums.ThemeType;
import com.muyun.vaadin.antd.dropdown.event.DropdownMenuClickEvent;
import com.muyun.vaadin.antd.menu.props.MenuItem;
import com.vaadin.flow.component.ComponentEventListener;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Collection;

/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MenuProps {


    /**
     *
     */
    Collection<MenuItem> items;


    /**
     *
     */
    ThemeType theme;


    /**
     *
     */
    Integer inlineIndent;


    public MenuProps(Collection<MenuItem> items) {
        this.items = items;
    }

    public MenuProps() {
    }


    @JsonIgnore
    ComponentEventListener<DropdownMenuClickEvent> menuClickListener = null;

    public MenuProps addClickListener(ComponentEventListener<DropdownMenuClickEvent> listener) {
        this.menuClickListener = listener;
        return this;
    }

}