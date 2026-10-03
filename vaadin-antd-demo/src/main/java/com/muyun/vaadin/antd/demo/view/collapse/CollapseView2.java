package com.muyun.vaadin.antd.demo.view.collapse;

import com.muyun.vaadin.antd.collapse.Collapse;
import com.muyun.vaadin.antd.collapse.props.CollapseItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 手风琴模式，始终只有一个面板处在激活状态。 .setAccordion(true);
 *
 * @author muyun
 */
@Route("demo/collapse2")
@SuppressWarnings("java:S1199")
public class CollapseView2 extends Div {

    public CollapseView2() {
        Collapse collapse = new Collapse()
                .setAccordion(true)
                .setItems(getCollapseItems());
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
