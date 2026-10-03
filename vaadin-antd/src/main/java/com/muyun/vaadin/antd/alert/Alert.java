package com.muyun.vaadin.antd.alert;

import com.muyun.vaadin.antd.alert.event.AlertCloseEvent;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.STATE_TYPE;

/**
 * Alert
 *
 * @author muyun
 **/
@JsModule("./antd/alert/alert.tsx")
@Tag("antd-alert")
public class Alert extends BaseAntdComponent<Alert> {

    public Alert() {
    }

    public Alert(String text) {
        setMessage(text);
    }

    /**
     * 关闭动画结束后触发的回调函数
     **/
    public String getAfterClose() {
        return getState("afterClose", String.class);
    }

    /**
     * 关闭动画结束后触发的回调函数
     *
     * @param afterClose 默认值：-
     **/
    public Alert setAfterClose(String afterClose) {
        setState("afterClose", afterClose);
        return this;
    }

    /**
     * 是否用作顶部公告
     **/
    public Boolean getBanner() {
        return getState("banner", Boolean.class);
    }

    /**
     * 是否用作顶部公告
     *
     * @param banner 默认值：false
     **/
    public Alert setBanner(Boolean banner) {
        setState("banner", banner);
        return this;
    }

    /**
     * 可关闭配置，>=5.15.0: 支持 aria-*
     **/
    public Boolean getClosable() {
        return getState("closable", Boolean.class);
    }

    /**
     * 可关闭配置，>=5.15.0: 支持 aria-*
     *
     * @param closable 默认值：false
     **/
    public Alert setClosable(Boolean closable) {
        setState("closable", closable);
        return this;
    }

    /**
     * 是否显示辅助图标
     **/
    public Boolean getShowIcon() {
        return getState("showIcon", Boolean.class);
    }

    /**
     * 是否显示辅助图标
     *
     * @param showIcon 默认值：false，banner 模式下默认值为 true
     **/
    public Alert setShowIcon(Boolean showIcon) {
        setState("showIcon", showIcon);
        return this;
    }

    /**
     * 指定警告提示的样式，有四种选择 success、info、warning、error
     **/
    public String getType() {
        return getState(STATE_TYPE, String.class);
    }

    /**
     * 指定警告提示的样式，有四种选择 success、info、warning、error
     *
     * @param type 默认值：info，banner 模式下默认值为 warning
     **/
    public Alert setType(String type) {
        setState(STATE_TYPE, type);
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Alert setHasAction(boolean hasAction) {
        setState("hasAction", hasAction);
        return this;
    }

    /**
     *
     **/
    public String getAction() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Alert setAction(String actionText) {
        setHasAction(true);
        Element actionWrapper = getContentElement("actionWrapper");
        actionWrapper.setText(actionText);
        return this;
    }

    /**
     *
     **/
    public Alert setAction(Component action) {
        Element actionWrapper = getContentElement("actionWrapper");
        if (action == null) {
            setHasAction(false);
            actionWrapper.removeAllChildren();
        } else {
            setHasAction(true);
            actionWrapper.removeAllChildren();
            actionWrapper.appendChild(action.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Alert setHasDescription(boolean hasDescription) {
        setState("hasDescription", hasDescription);
        return this;
    }

    /**
     *
     **/
    public String getDescription() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Alert setDescription(String descriptionText) {
        setHasDescription(true);
        Element descriptionWrapper = getContentElement("descriptionWrapper");
        descriptionWrapper.setText(descriptionText);
        return this;
    }

    /**
     *
     **/
    public Alert setDescription(Component description) {
        Element descriptionWrapper = getContentElement("descriptionWrapper");
        if (description == null) {
            setHasDescription(false);
            descriptionWrapper.removeAllChildren();
        } else {
            setHasDescription(true);
            descriptionWrapper.removeAllChildren();
            descriptionWrapper.appendChild(description.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Alert setHasIcon(boolean hasIcon) {
        setState("hasIcon", hasIcon);
        return this;
    }

    /**
     *
     **/
    public String getIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Alert setIcon(Component icon) {
        Element iconWrapper = getContentElement("iconWrapper");
        if (icon == null) {
            setHasIcon(false);
            iconWrapper.removeAllChildren();
        } else {
            setHasIcon(true);
            iconWrapper.removeAllChildren();
            iconWrapper.appendChild(icon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Alert setHasMessage(boolean hasMessage) {
        setState("hasMessage", hasMessage);
        return this;
    }

    /**
     *
     **/
    public String getMessage() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Alert setMessage(String messageText) {
        setHasMessage(true);
        Element messageWrapper = getContentElement("messageWrapper");
        messageWrapper.setText(messageText);
        return this;
    }

    /**
     *
     **/
    public Alert setMessage(Component message) {
        Element messageWrapper = getContentElement("messageWrapper");
        if (message == null) {
            setHasMessage(false);
            messageWrapper.removeAllChildren();
        } else {
            setHasMessage(true);
            messageWrapper.removeAllChildren();
            messageWrapper.appendChild(message.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Alert addCloseListener(ComponentEventListener<AlertCloseEvent> listener) {
        super.addListener(AlertCloseEvent.class, listener);
        return this;
    }

}