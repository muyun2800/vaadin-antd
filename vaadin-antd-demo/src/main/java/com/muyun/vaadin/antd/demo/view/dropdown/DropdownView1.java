package com.muyun.vaadin.antd.demo.view.dropdown;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.dropdown.Dropdown;
import com.muyun.vaadin.antd.dropdown.props.MenuProps;
import com.muyun.vaadin.antd.menu.props.MenuItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/dropdown1")
@Slf4j
public class DropdownView1 extends Div {

    public DropdownView1() {

        Div container = new Div();
        container.getStyle().setWidth("200px");
        {
            Dropdown dropdown = new Dropdown()
                    .setMenu(createMenuProps())
                    .addOpenChangeListener(e -> log.info("openChange:" + e))
                    .add(new Button("click me").setBlock(true));
            //
            container.add(dropdown);
        }

        add(container);


        // 容器样式
        getStyle().setMarginLeft("200px").setMarginTop("200px");
    }

    /**
     * @return
     */
    MenuProps createMenuProps() {
        MenuItem menuItem1 = new MenuItem("1", "1st menu item");
        MenuItem menuItem2 = new MenuItem("2", "2nd menu item (disabled)")
                .setDisabled(true);
        MenuItem menuItem3 = new MenuItem("3", "3rd menu item (disabled)")
                .setDisabled(true);
        MenuItem menuItem4 = new MenuItem("4", "a danger item")
                .setDanger(true);
        //
        List<MenuItem> items = List.of(menuItem1, menuItem2, menuItem3, menuItem4);
        MenuProps menuProps = new MenuProps(items);
        //
        menuProps.addClickListener(key -> {
            log.info("key = " + key);
        });


        return menuProps;
    }

}
