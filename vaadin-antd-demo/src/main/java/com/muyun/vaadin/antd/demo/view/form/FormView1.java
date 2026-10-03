package com.muyun.vaadin.antd.demo.view.form;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.event.MouseClickEvent;
import com.muyun.vaadin.antd.form.Form;
import com.muyun.vaadin.antd.form.FormItem;
import com.muyun.vaadin.antd.form.enums.FormLayout;
import com.muyun.vaadin.antd.form.enums.ValidateStatus;
import com.muyun.vaadin.antd.form.props.FormCol;
import com.muyun.vaadin.antd.input.Input;
import com.muyun.vaadin.antd.input.InputPassword;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/form1")
@Slf4j
public class FormView1 extends Div {


    BeanValidationBinder<UserVo> binder = new BeanValidationBinder<>(UserVo.class);

    FormItem formItem1;
    FormItem formItem2;


    public FormView1() {
        Form form = new Form()
                .setName("basic")
                .setReactStyle(ReactStyle.of("max-width", "600px"))
                .setAutoComplete("off")
                .setLabelCol(new FormCol(8))
                .setWrapperCol(new FormCol(16))
                .setLayout(FormLayout.VERTICAL);

        //
        formItem1 = new FormItem()
                .setLabel("用户名")
                .setName("username")
                .setHtmlFor("basic_username")
                .setHasFeedback(true)
                .add(new Input());
        //
        formItem2 = new FormItem()
                .setLabel("密码")
                .setName("password")
                .setHtmlFor("basic_password")
                .add(new InputPassword());
        //
        Button button1 = new Button("设置为验证错误")
                .addClickListener(this::handleClickEvent1);
        //
        Button button2 = new Button("清除错误标识")
                .addClickListener(this::handleClickEvent2);
        //
        Button button3 = new Button("validate")
                .addClickListener(this::handleClickEvent3);
        //
        form.add(formItem1, formItem2, button1, button2, button3);
        //
        add(form);


        // binder
        binder.bind(formItem1, UserVo.Field.name);
        binder.bind(formItem2, UserVo.Field.password);

        // 设置初始值
        UserVo defaultUserVo = new UserVo();
        defaultUserVo.setName("muyun");
        defaultUserVo.setPassword("EPii#$32u822");
        binder.readBean(defaultUserVo);
    }


    void handleClickEvent1(MouseClickEvent event) {
        formItem1.setValidateStatus(ValidateStatus.ERROR)
                 .setHelp("error message")
                 .setHasFeedback(true);
        formItem2.setValidateStatus(ValidateStatus.ERROR)
                 .setHelp("error message")
                 .setHasFeedback(true);
    }

    void handleClickEvent2(MouseClickEvent event) {
        formItem1.setValidateStatus(ValidateStatus.SUCCESS)
                 .setHelp("")
                 .setHasFeedback(false);
        formItem2.setValidateStatus(ValidateStatus.SUCCESS)
                 .setHelp("")
                 .setHasFeedback(false);
    }

    void handleClickEvent3(MouseClickEvent event) {
        BinderValidationStatus<UserVo> validate = binder.validate();
        boolean ok = validate.isOk();
        log.info("isOk = " + ok);
        log.info("validate = " + validate);

        validate.getFieldValidationErrors().forEach(fieldValidationError -> {
            log.info("fieldValidationError = " + fieldValidationError);
        });

        UserVo user = new UserVo();
        // 只有验证的成功才会写入至
        binder.writeBeanIfValid(user);
        log.info("user = " + user);

        try {
            UserVo userVo2 = new UserVo();
            binder.writeBean(userVo2);
            log.info("userVo2 = " + userVo2);
        } catch (ValidationException exp) {
            exp.printStackTrace();
        }
    }

}
