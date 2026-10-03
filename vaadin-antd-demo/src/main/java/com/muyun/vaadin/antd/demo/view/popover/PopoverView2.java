package com.muyun.vaadin.antd.demo.view.popover;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.popover.Popover;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;


/**
 * 位置有十二个方向。
 *
 * @author muyun
 */
@SuppressWarnings("java:S1199")
@Route("demo/popover2")
public class PopoverView2 extends Div {
    Popover popover;

    public PopoverView2() {
        Div div1 = createDiv1();
        //
        Div div2 = createDiv2();
        add(div1, div2);
    }

    private Div createDiv1() {
        Div div1 = new Div();
        div1.getStyle().setMargin("400px");
        {
            //
            popover = new Popover()
                    .setTitle("title")
                    .setContent(new Div("hello!"));
            //
            Button button1 = new Button("Target")
                    .setDisabled(true);
            div1.add(popover, button1);
        }
        return div1;
    }

    private Div createDiv2() {
        //
        Div div2 = new Div();
        {
            Button button = new Button("top")
                    .addClickListener(e -> {
                        popover.setPlacement("top");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("left")
                    .addClickListener(e -> {
                        popover.setPlacement("left");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("right")
                    .addClickListener(e -> {
                        popover.setPlacement("right");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("bottom")
                    .addClickListener(e -> {
                        popover.setPlacement("bottom");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("topLeft")
                    .addClickListener(e -> {
                        popover.setPlacement("topLeft");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("topRight")
                    .addClickListener(e -> {
                        popover.setPlacement("topRight");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("bottomLeft")
                    .addClickListener(e -> {
                        popover.setPlacement("bottomLeft");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("bottomRight")
                    .addClickListener(e -> {
                        popover.setPlacement("bottomRight");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("leftTop")
                    .addClickListener(e -> {
                        popover.setPlacement("leftTop");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("leftBottom")
                    .addClickListener(e -> {
                        popover.setPlacement("leftBottom");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("rightTop")
                    .addClickListener(e -> {
                        popover.setPlacement("rightTop");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("rightBottom")
                    .addClickListener(e -> {
                        popover.setPlacement("rightBottom");
                        popover.setOpen(true);
                    });
            div2.add(button);
        }
        return div2;
    }
}
