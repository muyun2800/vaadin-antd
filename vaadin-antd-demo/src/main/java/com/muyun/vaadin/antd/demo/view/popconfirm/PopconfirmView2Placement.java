package com.muyun.vaadin.antd.demo.view.popconfirm;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.popconfirm.Popconfirm;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 位置有十二个方向。
 *
 * @author muyun
 */
@Route("demo/popconfirm2")
public class PopconfirmView2Placement extends Div {
    Popconfirm popconfirm;

    public PopconfirmView2Placement() {
        Div div1 = createDiv1();
        Div div2 = createDiv2();
        //
        add(div1, div2);
    }


    /***
     *
     * @return
     */
    private Div createDiv1() {
        Div div1 = new Div();
        div1.getStyle().setMargin("400px");
        {
            //
            popconfirm = new Popconfirm()
                    .setTitle("Delete the task")
                    .setDescription("Are you sure to delete this task?")
                    .setOkText("Yes")
                    .setCancelText("No")
                    .add(new Button("Target")
                            .setDisabled(true));
            //

            div1.add(popconfirm);
        }
        return div1;
    }


    private Div createDiv2() {
        //
        Div div2 = new Div();
        {
            Button button = new Button("top")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("top");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("left")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("left");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("right")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("right");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("bottom")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("bottom");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("topLeft")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("topLeft");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("topRight")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("topRight");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("bottomLeft")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("bottomLeft");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("bottomRight")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("bottomRight");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("leftTop")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("leftTop");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("leftBottom")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("leftBottom");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("rightTop")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("rightTop");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        {
            Button button = new Button("rightBottom")
                    .addClickListener(e -> {
                        popconfirm.setPlacement("rightBottom");
                        popconfirm.setOpen(true);
                    });
            div2.add(button);
        }
        return div2;
    }
}
