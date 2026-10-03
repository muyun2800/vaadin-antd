package com.muyun.vaadin.antd.demo.view.modal;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.props.ButtonProps;
import com.muyun.vaadin.antd.modal.Modal;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * ModalView1
 *
 * @author muyun
 **/
@Route("demo/modal3")
@Slf4j
public class ModalView3 extends Div {
    Modal modal;

    public ModalView3() {
        modal = new Modal()
                .setTitle("Basic Modal")
                .add(new Paragraph("Some contents 1..."),
                        new Paragraph("Some contents 2..."),
                        new Paragraph("Some contents 3..."))
                // 隐藏取消按钮
                .setCancelButtonProps(new ButtonProps()
                        .setHidden(true));
        // 移除底部
        // modal.setFooter(null);


        //
        Button button1 = new Button("Open Modal")
                .addClickListener(e -> {
                    modal.setOpen(true);
                });
        //
        add(modal, button1);

    }
}
