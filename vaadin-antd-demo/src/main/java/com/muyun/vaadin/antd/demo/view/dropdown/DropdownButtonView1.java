package com.muyun.vaadin.antd.demo.view.dropdown;

import com.muyun.vaadin.antd.dropdown.DropdownButton;
import com.muyun.vaadin.antd.dropdown.event.DropdownButtonClickEvent;
import com.muyun.vaadin.antd.dropdown.props.MenuProps;
import com.muyun.vaadin.antd.menu.props.MenuItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import static com.muyun.vaadin.antd.icon.enums.IconName.USER_OUTLINED;

/**
 * @author muyun
 */
@Route("demo/dropdown-button1")
@Slf4j
public class DropdownButtonView1 extends Div {

    public DropdownButtonView1() {
        DropdownButton dropdownButton1 = new DropdownButton("Dropdown1")
                .setMenu(createMenu())
                .addClickListener(this::handleButtonClick);
        //
        DropdownButton dropdownButton2 = new DropdownButton("Dropdown2")
                .setMenu(createMenu())
                .setPlacement("bottom")
                .setIcon(USER_OUTLINED)
                .addClickListener(this::handleButtonClick);
        //
        DropdownButton dropdownButton3 = new DropdownButton("Dropdown3")
                .setMenu(createMenu())
                .setDisabled(true);
        //
        DropdownButton dropdownButton4 = new DropdownButton("Dropdown3")
                .setMenu(createMenu())
                .setDanger(true);
        //
        add(dropdownButton1, dropdownButton2, dropdownButton3, dropdownButton4);
    }


    /**
     * @return
     */
    MenuProps createMenu() {
        MenuItem menuItem1 = new MenuItem("1", "1st menu item");
        MenuItem menuItem2 = new MenuItem("2", "2nd menu item (disabled)")
                .setDisabled(true);
        MenuItem menuItem3 = new MenuItem("3", "3rd menu item (disabled)")
                .setDisabled(true);
        MenuItem menuItem4 = new MenuItem("4", "a danger item")
                .setDanger(true);
        //
        List<MenuItem> items = List.of(menuItem1, menuItem2, menuItem3, menuItem4);
        return new MenuProps(items);
    }


    void handleButtonClick(DropdownButtonClickEvent event) {
        log.info("event = " + event);
    }

}
