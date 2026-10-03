package com.muyun.vaadin.antd.modal;

import cn.hutool.core.util.StrUtil;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.button.props.ButtonProps;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.css.AlignItems;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.muyun.vaadin.antd.modal.event.ModalAfterCloseEvent;
import com.muyun.vaadin.antd.modal.event.ModalAfterOpenChangeEvent;
import com.muyun.vaadin.antd.modal.event.ModalCancelEvent;
import com.muyun.vaadin.antd.modal.event.ModalOkEvent;
import com.muyun.vaadin.antd.modal.props.ModalProps;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.HasComponents;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.ColorConstants.*;
import static com.muyun.vaadin.antd.common.Constants.*;
import static com.muyun.vaadin.antd.icon.enums.IconName.INFO_CIRCLE_FILLED;

/**
 * Modal
 *
 * @author muyun
 **/
@JsModule("./antd/modal/modal.tsx")
@Tag("antd-modal")
public class Modal extends BaseAntdComponent<Modal> implements HasChildren<Modal> {


    public Modal() {
        // 注册状态监听器
        addStateChangeListener(STATE_OPEN, Object.class, p -> {
        });
        setClosable(true);
        setTitle("");
    }

    /**
     * Modal 完全关闭后的回调
     **/
    public String getAfterClose() {
        return getState("afterClose", String.class);
    }

    /**
     * Modal 完全关闭后的回调
     *
     * @param afterClose 默认值：-
     **/
    public Modal setAfterClose(String afterClose) {
        setState("afterClose", afterClose);
        return this;
    }


    /**
     * cancel 按钮 props
     **/
    public ButtonProps getCancelButtonProps() {
        return getState("cancelButtonProps", ButtonProps.class);
    }

    /**
     * cancel 按钮 props
     *
     * @param cancelButtonProps 默认值：-
     **/
    public Modal setCancelButtonProps(ButtonProps cancelButtonProps) {
        setState("cancelButtonProps", cancelButtonProps);
        return this;
    }

    /**
     * 垂直居中展示 Modal
     **/
    public Boolean getCentered() {
        return getState("centered", Boolean.class);
    }

    /**
     * 垂直居中展示 Modal
     *
     * @param centered 默认值：false
     **/
    public Modal setCentered(Boolean centered) {
        setState("centered", centered);
        return this;
    }

    /**
     * 是否显示右上角的关闭按钮
     **/
    public Boolean getClosable() {
        return getState("closable", Boolean.class);
    }

    /**
     * 是否显示右上角的关闭按钮
     *
     * @param closable 默认值：true
     **/
    public Modal setClosable(Boolean closable) {
        setState("closable", closable);
        return this;
    }

    /**
     * 确定按钮 loading
     **/
    public Boolean getConfirmLoading() {
        return getState("confirmLoading", Boolean.class);
    }

    /**
     * 确定按钮 loading
     *
     * @param confirmLoading 默认值：false
     **/
    public Modal setConfirmLoading(Boolean confirmLoading) {
        setState("confirmLoading", confirmLoading);
        return this;
    }

    /**
     * 关闭时销毁 Modal 里的子元素
     **/
    public Boolean getDestroyOnHidden() {
        return getState("destroyOnHidden", Boolean.class);
    }

    /**
     * 关闭时销毁 Modal 里的子元素
     *
     * @param destroyOnHidden 默认值：false
     **/
    public Modal setDestroyOnHidden(Boolean destroyOnHidden) {
        setState("destroyOnHidden", destroyOnHidden);
        return this;
    }

    /**
     * 对话框关闭后是否需要聚焦触发元素
     **/
    public Boolean getFocusTriggerAfterClose() {
        return getState("focusTriggerAfterClose", Boolean.class);
    }

    /**
     * 对话框关闭后是否需要聚焦触发元素
     *
     * @param focusTriggerAfterClose 默认值：true
     **/
    public Modal setFocusTriggerAfterClose(Boolean focusTriggerAfterClose) {
        setState("focusTriggerAfterClose", focusTriggerAfterClose);
        return this;
    }


    /**
     * 指定 Modal 挂载的节点，但依旧为全屏展示，false 为挂载在当前位置
     **/
    public String getGetContainer() {
        return getState("getContainer", String.class);
    }

    /**
     * 指定 Modal 挂载的节点，但依旧为全屏展示，false 为挂载在当前位置
     *
     * @param getContainer 默认值：document.body
     **/
    public Modal setGetContainer(String getContainer) {
        setState("getContainer", getContainer);
        return this;
    }

    /**
     * 是否支持键盘 esc 关闭
     **/
    public Boolean getKeyboard() {
        return getState("keyboard", Boolean.class);
    }

    /**
     * 是否支持键盘 esc 关闭
     *
     * @param keyboard 默认值：true
     **/
    public Modal setKeyboard(Boolean keyboard) {
        setState("keyboard", keyboard);
        return this;
    }

    /**
     * 是否展示遮罩
     **/
    public Boolean getMask() {
        return getState("mask", Boolean.class);
    }

    /**
     * 是否展示遮罩
     *
     * @param mask 默认值：true
     **/
    public Modal setMask(Boolean mask) {
        setState("mask", mask);
        return this;
    }

    /**
     * 点击蒙层是否允许关闭
     **/
    public Boolean getMaskClosable() {
        return getState("maskClosable", Boolean.class);
    }

    /**
     * 点击蒙层是否允许关闭
     *
     * @param maskClosable 默认值：true
     **/
    public Modal setMaskClosable(Boolean maskClosable) {
        setState("maskClosable", maskClosable);
        return this;
    }

    /**
     * 自定义渲染对话框
     **/
    public String getModalRender() {
        return getState("modalRender", String.class);
    }

    /**
     * 自定义渲染对话框
     *
     * @param modalRender 默认值：-
     **/
    public Modal setModalRender(String modalRender) {
        setState("modalRender", modalRender);
        return this;
    }

    /**
     * ok 按钮 props
     **/
    public Boolean getOkButtonProps() {
        return getState("okButtonProps", Boolean.class);
    }

    /**
     * ok 按钮 props
     *
     * @param okButtonProps 默认值：-
     **/
    public Modal setOkButtonProps(ButtonProps okButtonProps) {
        setState("okButtonProps", okButtonProps);
        return this;
    }

    /**
     * 确认按钮类型
     **/
    public String getOkType() {
        return getState("okType", String.class);
    }

    /**
     * 确认按钮类型
     *
     * @param okType 默认值：primary
     **/
    public Modal setOkType(ButtonType okType) {
        setState("okType", okType);
        return this;
    }


    /**
     * 显示骨架屏
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 显示骨架屏
     *
     * @param loading 默认值：
     **/
    public Modal setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }

    /**
     * 对话框是否可见
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 对话框是否可见
     *
     * @param open 默认值：-
     **/
    public Modal setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return this;
    }

    /**
     * 宽度
     **/
    public Double getWidth() {
        return getState(STATE_WIDTH, Double.class);
    }

    /**
     * 宽度
     *
     * @param width 默认值：520
     **/
    public Modal setWidth(Number width) {
        setState(STATE_WIDTH, width);
        return this;
    }

    /**
     * 对话框外层容器的类名
     **/
    public String getWrapClassName() {
        return getState("wrapClassName", String.class);
    }

    /**
     * 对话框外层容器的类名
     *
     * @param wrapClassName 默认值：-
     **/
    public Modal setWrapClassName(String wrapClassName) {
        setState("wrapClassName", wrapClassName);
        return this;
    }

    /**
     * 设置 Modal 的 z-index
     **/
    public Double getZIndex() {
        return getState("zIndex", Double.class);
    }

    /**
     * 设置 Modal 的 z-index
     *
     * @param zIndex 默认值：1000
     **/
    public Modal setZIndex(Number zIndex) {
        setState("zIndex", zIndex);
        return this;
    }


    /**
     *
     **/
    public String getOkText() {
        return getState("okText", String.class);
    }

    /**
     *
     **/
    public Modal setOkText(String okText) {
        setState("okText", okText);
        return this;
    }


    /**
     *
     **/
    public String getCancelText() {
        return getState("cancelText", String.class);
    }

    /**
     *
     **/
    public Modal setCancelText(String cancelText) {
        setState("cancelText", cancelText);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // ****************************************** ReactNode: closeIcon ************************************************

    /**
     *
     **/
    private Modal setHasCloseIcon(boolean hasCloseIcon) {
        setState("hasCloseIcon", hasCloseIcon);
        return this;
    }

    /**
     *
     **/
    public String getCloseIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Modal setCloseIcon(Component closeIcon) {
        Element closeIconWrapper = getContentElement("closeIconWrapper");
        if (closeIcon == null) {
            setHasCloseIcon(false);
            closeIconWrapper.removeAllChildren();
        } else {
            setHasCloseIcon(true);
            closeIconWrapper.removeAllChildren();
            closeIconWrapper.appendChild(closeIcon.getElement());
        }
        return this;
    }


    // ****************************************** ReactNode: footer ************************************************

    private static final String FOOTER_WRAPPER = "footerWrapper";


    private void setHasFooter(boolean hasFooter) {
        setState("hasFooter", hasFooter);
    }


    public String getFooter() {
        throw new UnsupportedOperationException();
    }


    /**
     * 设置自定义的底部内容，当不需要默认底部按钮时，可以设为 footer={null}。
     *
     * @param footer
     */
    public Modal setFooter(Component footer) {
        if (footer == null) {
            setHasFooter(false);
        } else {
            setHasFooter(true);
            Element footerWrapper = getContentElement(FOOTER_WRAPPER);
            footerWrapper.removeAllChildren();
            footerWrapper.appendChild(footer.getElement());
        }
        return this;
    }


//    /**
//     * 设置为false时，将移除footer
//     *
//     * @param footerFlag
//     * @return
//     */
//    public Modal setFooter(boolean footerFlag) {
//        if (!footerFlag) {
//            setHasFooter(false);
//            Element footerWrapper = getContentElement(FOOTER_WRAPPER);
//            footerWrapper.removeAllChildren();
//        }
//        return this;
//    }


    // ****************************************** ReactNode: title ************************************************

    private static final String TITLE_WRAPPER = "titleWrapper";


    private void setHasTitle(boolean hasTitle) {
        setState("hasTitle", hasTitle);
    }


    public String getTitle() {
        throw new UnsupportedOperationException();
    }


    /**
     * @param titleText
     * @return
     */
    public Modal setTitle(String titleText) {
        setHasTitle(true);
        Element titleWrapper = getContentElement(TITLE_WRAPPER);
        titleWrapper.setText(titleText);
        return this;
    }


    /**
     * @param title
     */
    public Modal setTitle(Component title) {
        setHasTitle(true);
        Element titleWrapper = getContentElement(TITLE_WRAPPER);
        titleWrapper.removeAllChildren();
        titleWrapper.appendChild(title.getElement());
        return this;
    }


    /**
     * 设置为false时，将移除title
     *
     * @param titleFlag
     * @return
     */
    public Modal setTitle(boolean titleFlag) {
        if (!titleFlag) {
            setHasTitle(false);
            Element titleWrapper = getContentElement(TITLE_WRAPPER);
            titleWrapper.removeAllChildren();
        }
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Modal addCancelListener(ComponentEventListener<ModalCancelEvent> listener) {
        super.addListener(ModalCancelEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Modal addOkListener(ComponentEventListener<ModalOkEvent> listener) {
        super.addListener(ModalOkEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Modal addAfterCloseListener(ComponentEventListener<ModalAfterCloseEvent> listener) {
        super.addListener(ModalAfterCloseEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Modal addAfterOpenChangeListener(ComponentEventListener<ModalAfterOpenChangeEvent> listener) {
        super.addListener(ModalAfterOpenChangeEvent.class, listener);
        return this;
    }


    // ************************************************* 静态快捷方法 ****************************************************


    /**
     * @param props
     * @return
     */
    public static Modal info(ModalProps props) {
        return createModal("info", props);
    }

    /**
     * @param props
     * @return
     */
    public static Modal success(ModalProps props) {
        return createModal("success", props);
    }


    /**
     * @param props
     * @return
     */
    public static Modal error(ModalProps props) {
        return createModal("error", props);
    }


    /**
     * @param props
     * @return
     */
    public static Modal warning(ModalProps props) {
        return createModal("warning", props);
    }

    /**
     * 确认框, 带确认和取消按钮
     *
     * @param props
     * @return
     */
    public static Modal confirm(ModalProps props) {
        return createModal("confirm", props);
    }


    private static Modal createModal(String type, ModalProps props) {
        // 检查父组件类型
        Component parent = props.getParent();
        if (!(parent instanceof HasComponents) && !(parent instanceof HasChildren<?>)) {
            throw new IllegalArgumentException("parent must be a HasComponents or HasChildren");
        }
        // 创建 Modal
        Modal modal = new Modal();
        modal.setClosable(false);
        modal.setWidth(416);
        modal.setTitle(false);
        //  取消按钮事件
        modal.addCancelListener(event -> {
            ComponentEventListener<ModalCancelEvent> cancelListener = props.getCancelListener();
            if (cancelListener != null) {
                cancelListener.onComponentEvent(event);
            } else {
                modal.setOpen(false);
            }
            modal.removeFromParent();
        });
        // 确认按钮时间
        modal.addOkListener(event -> {
            ComponentEventListener<ModalOkEvent> okListener = props.getOkListener();
            if (okListener != null) {
                okListener.onComponentEvent(event);
            } else {
                modal.setOpen(false);
            }
            modal.removeFromParent();
        });
        // 取消按钮配置
        if (StrUtil.equals(type, "info") || StrUtil.equals(type, "success")
            || StrUtil.equals(type, "error") || StrUtil.equals(type, "warning")) {
            modal.setCancelButtonProps(new ButtonProps()
                    .setHidden(true));
        }
        //
        Flex bodyContainer = new Flex().setAlign(AlignItems.START);
        {
            // 图标
            Component icon = props.getIconComponent() != null ? props.getIconComponent() : createDefaultIcon(type);
            bodyContainer.add(icon);
            // 标题+内容区
            Flex titleContentContainer = new Flex()
                    .setVertical(true).setGap("8px");
            {
                // 标题区
                Div title = new Div();
                title.getStyle().setColor("rgba(0, 0, 0, 0.88)")
                     .setFontWeight(600)
                     .setFontSize("16px")
                     .setLineHeight("1.5");
                title.add(props.getTitle());

                //  内容区
                Div content = new Div();
                content.getStyle().setColor("rgba(0, 0, 0, 0.88)")
                       .setFontSize("14px")
                       .setLineHeight("1.5714");
                if (props.getContentComponent() != null) {
                    content.add(props.getContentComponent());
                }
                //
                titleContentContainer.add(title, content);
            }
            //
            bodyContainer.add(titleContentContainer);
        }
        modal.add(bodyContainer);

        // 添加到父组件
        if (parent instanceof HasComponents parent1) {
            parent1.add(modal);
        } else {
            HasChildren<?> parent2 = (HasChildren<?>) parent;
            parent2.add(modal);
        }
        // 显示
        modal.setOpen(true);
        //
        return modal;
    }


    /**
     * @param type
     * @return
     */
    private static Icon createDefaultIcon(String type) {
        String color = null;
        IconName iconName = null;
        //
        if (StrUtil.equals(type, "info")) {
            color = COLOR_INFO;
            iconName = INFO_CIRCLE_FILLED;
        } else if (StrUtil.equals(type, "success")) {
            color = COLOR_SUCCESS;
            iconName = IconName.CHECK_CIRCLE_FILLED;
        } else if (StrUtil.equals(type, "error")) {

            color = COLOR_ERROR;
            iconName = IconName.CLOSE_CIRCLE_FILLED;
        }
        // warn,  confirm
        else {
            color = COLOR_WARNING;
            iconName = IconName.EXCLAMATION_CIRCLE_FILLED;
        }

        ReactStyle reactStyle = new ReactStyle().setFontSize("22px")
                                                .setMarginInlineEnd("12px")
                                                .setColor(color);
        //
        return Icon.of(iconName).setReactStyle(reactStyle);

    }


}