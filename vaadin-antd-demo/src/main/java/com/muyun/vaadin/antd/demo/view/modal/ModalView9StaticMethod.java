package com.muyun.vaadin.antd.demo.view.modal;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.modal.Modal;
import com.muyun.vaadin.antd.modal.props.ModalProps;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 **/
@Route("demo/modal9")
@Slf4j
public class ModalView9StaticMethod extends Div {

    Modal confirmModal = null;

    public ModalView9StaticMethod() {
        // 确认模态框
        Button confirmButton = new Button("confirm").addClickListener(event -> {
            confirmModal = Modal.confirm(new ModalProps(this)
                    .setTitle("This is a notification message")
                    .setContent("some messages...some messages...")
                    .setOkListener(event1 -> {
                        log.info("点击了确认, 执行保存操作");
                        event1.getSource().setOpen(false);
                    })
                    .setCancelListener(event1 -> {
                        log.info("点击了取消");
                        confirmModal.setOpen(false);
                    })
            );

        });
        // 提示模态框
        Button infoButton = new Button("info")
                .addClickListener(event -> {
                    Modal.info(new ModalProps(this)
                            .setTitle("This is a info message")
                            .setContent("some messages...some messages...")
                    );
                });
        // 成功模态框
        Button successButton = new Button("success")
                .addClickListener(event -> {
                    Modal.success(new ModalProps(this)
                            .setTitle("This is a success message")
                            .setContent("some messages...some messages...")
                    );
                });
        // 警告模态框
        Button warningButton = new Button("warning")
                .addClickListener(event -> {
                    Modal.warning(new ModalProps(this)
                            .setTitle("This is a warning message")
                            .setContent("some messages...some messages...")
                    );
                });
        // 错误模态框
        Button errorButton = new Button("error")
                .addClickListener(event -> {
                    Modal.error(new ModalProps(this)
                            .setTitle("This is an error message")
                            .setContent("some messages...some messages...")
                    );
                });

        //
        add(confirmButton, infoButton, successButton, warningButton, errorButton);

    }


}
