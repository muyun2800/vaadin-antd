package com.muyun.vaadin.antd.demo.view.collapse;

import com.muyun.vaadin.antd.collapse.Collapse;
import com.muyun.vaadin.antd.collapse.props.CollapseItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/collapse1")
@SuppressWarnings("java:S1199")
@Slf4j
public class CollapseView1 extends Div {

    public CollapseView1() {
        Collapse collapse = new Collapse()
                .setDefaultActiveKey("1")
                .setItems(getCollapseItems())
                .addChangeListener(event -> {
                    log.info("changeEvent: " + event);
                });
        //
        add(collapse);
    }


    /**
     * @return
     */

    List<CollapseItem> getCollapseItems() {
        String text = """
                       <p>
                           A dog is a type of domesticated animal.
                           Known for its loyalty and faithfulness,
                           it can be found as a welcome guest in many households across the world.
                        </p>
                """;
        CollapseItem item1 = new CollapseItem("1", "This is panel header 1", text);
        CollapseItem item2 = new CollapseItem("2", "This is panel header 2", text);
        CollapseItem item3 = new CollapseItem("3", "This is panel header 3", text);
        List<CollapseItem> items = List.of(item1, item2, item3);
        return items;
    }
}
