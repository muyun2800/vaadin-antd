package com.muyun.vaadin.antd.qrcode.event;

import com.muyun.vaadin.antd.qrcode.QRCode;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("qRCodeRefresh")
@Getter
@ToString
public class QRCodeRefreshEvent extends ComponentEvent<QRCode> {


    public QRCodeRefreshEvent(QRCode source, boolean fromClient) {
        super(source, fromClient);
    }


}
