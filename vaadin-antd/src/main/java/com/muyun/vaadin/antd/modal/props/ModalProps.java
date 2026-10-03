package com.muyun.vaadin.antd.modal.props;

import com.muyun.vaadin.antd.button.props.ButtonProps;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.modal.event.ModalCancelEvent;
import com.muyun.vaadin.antd.modal.event.ModalOkEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.html.Div;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * ModalProps
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
public class ModalProps {


    @Setter(value = AccessLevel.PRIVATE)
    Component contentComponent;


    @Setter(value = AccessLevel.PRIVATE)
    Component iconComponent;

    //@Setter(value = AccessLevel.PRIVATE)
    ComponentEventListener<ModalOkEvent> okListener;

    //@Setter(value = AccessLevel.PRIVATE)
    ComponentEventListener<ModalCancelEvent> cancelListener;
    /**
     * 标题
     */
    String title;


    /**
     * 内容
     */
    String content;


    /**
     * 确认按钮属性
     */
    ButtonProps okButtonProps;


    /**
     * 确认按钮文字, 默认值：确定
     */
    String okText;


    /**
     * 确认按钮类型, 默认值：primary
     */
    String okType;


    /**
     * 设置 取消按钮文字. 默认值：取消
     */
    String cancelText;

    /**
     * 取消按钮的属性。
     */
    ButtonProps cancelButtonProps;


    /**
     * 垂直居中展示 。 默认值：false
     */
    Boolean centered;

    /**
     * 是否支持键盘 esc 关闭。 默认值：true
     */
    Boolean keyboard;

    /**
     * 是否展示遮罩。 默认值：true
     */
    Boolean mask;


    /**
     * 可用于设置浮层的样式，调整浮层位置等
     */
    ReactStyle reactStyle;


    /**
     * 宽度， 默认值：416px
     */
    String width;


    /**
     * 设置 Modal 的 z-index, 默认值：1000
     */
    Number zIndex;

//
//    /**
//     * @param listener
//     */
//    public ModalProps setCancelListener(ComponentEventListener<ModalCancelEvent> listener) {
//        cancelListener.add(listener);
//        // super.addListener(ModalCancelEvent.class, listener);
//        return this;
//    }
//
//
//    /**
//     * @param listener
//     */
//    public ModalProps setkListener(ComponentEventListener<ModalOkEvent> listener) {
//        okListenerList.add(listener);
//        //  super.addListener(ModalOkEvent.class, listener);
//        return this;
//    }


    @Setter(value = AccessLevel.PRIVATE)
    Component parent;

    public ModalProps(Component parent) {
        this.parent = parent;
    }


    /**
     * @param contentComponent
     * @return
     */
    public ModalProps setContent(Component contentComponent) {
        this.contentComponent = contentComponent;
        return this;
    }


    /**
     * @param content
     * @return
     */
    public ModalProps setContent(String content) {
        this.content = content;
        //
        contentComponent = new Div();
        contentComponent.getElement().setText(content);
        return this;
    }


    public ModalProps setIcon(Component iconComponent) {
        this.iconComponent = iconComponent;
        return this;
    }


//    public void setOnCancel(Func onCancel) {
//        this.onCancel = onCancel;
//    }
//
//
//    public void setOnOk(Func onOk) {
//        this.onOk = onOk;
//    }


}