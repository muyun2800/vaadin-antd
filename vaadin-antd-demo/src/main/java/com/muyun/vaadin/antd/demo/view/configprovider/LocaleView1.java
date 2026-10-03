package com.muyun.vaadin.antd.demo.view.configprovider;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.calendar.Calendar;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.configprovider.ConfigProvider;
import com.muyun.vaadin.antd.configprovider.props.DesignToken;
import com.muyun.vaadin.antd.configprovider.props.ThemeConfig;
import com.muyun.vaadin.antd.datepicker.DatePicker;
import com.muyun.vaadin.antd.datepicker.DateRangePicker;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.image.Image;
import com.muyun.vaadin.antd.modal.Modal;
import com.muyun.vaadin.antd.modal.props.ModalProps;
import com.muyun.vaadin.antd.pagination.Pagination;
import com.muyun.vaadin.antd.qrcode.QRCode;
import com.muyun.vaadin.antd.qrcode.enums.QRCodeStatus;
import com.muyun.vaadin.antd.radio.RadioGroup;
import com.muyun.vaadin.antd.radio.enums.RadioGroupOptionType;
import com.muyun.vaadin.antd.radio.props.RadioOption;
import com.muyun.vaadin.antd.select.Select;
import com.muyun.vaadin.antd.table.Table;
import com.muyun.vaadin.antd.transfer.Transfer;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/config-provider/locale1")
@Slf4j
public class LocaleView1 extends Div {

    LocaleView1 localeView1 = null;

    public LocaleView1() {
        Flex toolbar = new Flex();
        {
            Span span = new Span("请选择语言：");
            RadioGroup<String> radioGroup = new RadioGroup<>(String.class)
                    .setOptionType(RadioGroupOptionType.BUTTON)
                    .setOptions(List.of(RadioOption.of("en_US", "英文"), RadioOption.of("zh_CN", "中文")))
                    .setValue("zh_CN")
                    .addChangeListener(event -> {
                        String value = event.getValue().asString();
                        log.info("locale value: {}", value);
                        ConfigProvider.setLocale(value);
                    });
            Button themeButton = new Button("切换主题(红)", ButtonType.PRIMARY)
                    .addClickListener(event -> {
//                                token: {
//                                    colorPrimary: '#ff182f', // 主色调


                    });
            //
            Select<String> select = new Select<>(String.class)
                    .setPlaceholder("请选择主题")
                    .setReactStyle(new ReactStyle().setWidth("200px"))
                    .setOptions(ConfigProvider.getPrimaryColorOptions())
                    .addChangeListener(event -> {
                        System.out.println("event = " + event);
                        String color = event.getValue().asString();
                        ThemeConfig themeConfig1 = new ThemeConfig()
                                .setToken(new DesignToken()
                                        .setColorPrimary(color));
                        ConfigProvider.setTheme(themeConfig1);
                    });
            toolbar.add(span, radioGroup, select);
        }
        //
        Pagination pagination1 = new Pagination()
                .setDefaultCurrent(2)
                .setTotal(85)
                .setShowSizeChanger(true);
        //
        DatePicker datePicker = new DatePicker();
        //
        DateRangePicker dateRangePicker = new DateRangePicker();
        //
        Div calendarDiv = new Div();
        calendarDiv.getStyle().setWidth("350px");
        {
            Calendar calendar = new Calendar().setFullscreen(false);
            calendarDiv.add(calendar);
        }
        //
        QRCode qrCode = new QRCode()
                .setValue("https://ant.design/")
                .setStatus(QRCodeStatus.EXPIRED);
        //
        Image image = new Image()
                .setWidth("160px")
                .setSrc("https://zos.alipayobjects.com/rmsportal/jkjgkEfvpUPVyRjUImniVslZfWPnJuuZ.png")
                .setPreview(true);


        //
        Div modalDiv = new Div();
        {
            Button infoButton = new Button("Show info")
                    .addClickListener(event -> {
                        localeView1 = this;
                        Modal.info(new ModalProps(this)
                                .setTitle("some info")
                                .setContent("some info"));
                    });
            //
            Button confirmButton = new Button("Show confirm")
                    .addClickListener(event -> {
                        localeView1 = this;
                        Modal.confirm(new ModalProps(this)
                                .setTitle("some info")
                                .setContent("some info"));
                    });
            //
            modalDiv.add(infoButton, confirmButton);
        }
        //
        Transfer transfer = new Transfer()
                .setShowSearch(true)
                .setDataSource(Collections.emptyList())
                .setTargetKeys(Collections.emptyList());
        //
        Table table = new Table()
                .setDataSource(Collections.emptyList())
                .setColumns(Collections.emptyList());

        //
        add(toolbar, pagination1, datePicker, dateRangePicker, calendarDiv,
                qrCode, image, modalDiv, transfer, table);
    }


}
