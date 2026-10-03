package com.muyun.vaadin.antd.typography;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.Clickable;
import com.muyun.vaadin.antd.typography.enums.TypographyType;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Text
 *
 * @author muyun
 **/
@JsModule("./antd/typography/text.tsx")
@Tag("antd-text")
public class Text extends BaseAntdComponent<Text> implements Clickable<Text> {

    public Text() {
    }

    public Text(String text) {
        this.setText(text);
    }

    /**
     * @param
     **/
    public Text setText(String text) {
        setState(STATE_TEXT, text);
        return this;
    }

    public String setText() {
        return getState(STATE_TEXT, String.class);
    }

    public Boolean getCode() {
        return getState("code", Boolean.class);
    }

    /**
     * 添加代码样式
     *
     * @param code 默认值：false
     **/
    public Text setCode(Boolean code) {
        setState("code", code);
        return this;
    }

    public String getCopyable() {
        return getState("copyable", String.class);
    }

    /**
     * 是否可拷贝，为对象时可进行各种自定义
     *
     * @param copyable 默认值：false
     **/
    public Text setCopyable(String copyable) {
        setState("copyable", copyable);
        return this;
    }

    public Boolean getDeleted() {
        return getState("deleted", Boolean.class);
    }

    /**
     * 添加删除线样式
     *
     * @param deleted 默认值：false
     **/
    public Text setDeleted(Boolean deleted) {
        setState("deleted", deleted);
        return this;
    }

    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 禁用文本
     *
     * @param disabled 默认值：false
     **/
    public Text setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }

    public String getEditable() {
        return getState("editable", String.class);
    }

    /**
     * 是否可编辑，为对象时可对编辑进行控制
     *
     * @param editable 默认值：false
     **/
    public Text setEditable(String editable) {
        setState("editable", editable);
        return this;
    }

    public String getEllipsis() {
        return getState("ellipsis", String.class);
    }

    /**
     * 自动溢出省略，为对象时不能设置省略行数、是否可展开、onExpand 展开事件。不同于 Typography.Paragraph，Text 组件自身不带 100%
     * 宽度样式，因而默认情况下初次缩略后宽度便不再变化。如果需要自适应宽度，请手动配置宽度样式
     *
     * @param ellipsis 默认值：false
     **/
    public Text setEllipsis(String ellipsis) {
        setState("ellipsis", ellipsis);
        return this;
    }

    public Boolean getKeyboard() {
        return getState("keyboard", Boolean.class);
    }

    /**
     * 添加键盘样式
     *
     * @param keyboard 默认值：false
     **/
    public Text setKeyboard(Boolean keyboard) {
        setState("keyboard", keyboard);
        return this;
    }

    public Boolean getMark() {
        return getState("mark", Boolean.class);
    }

    /**
     * 添加标记样式
     *
     * @param mark 默认值：false
     **/
    public Text setMark(Boolean mark) {
        setState("mark", mark);
        return this;
    }


    public Boolean getStrong() {
        return getState("strong", Boolean.class);
    }

    /**
     * 是否加粗
     *
     * @param strong 默认值：false
     **/
    public Text setStrong(Boolean strong) {
        setState("strong", strong);
        return this;
    }

    public Boolean getItalic() {
        return getState("italic", Boolean.class);
    }

    /**
     * 是否斜体
     *
     * @param italic 默认值：false
     **/
    public Text setItalic(Boolean italic) {
        setState("italic", italic);
        return this;
    }

    public TypographyType getType() {
        return getState(STATE_TYPE, TypographyType.class);
    }

    /**
     * 文本类型
     *
     * @param type 默认值：-
     **/
    public Text setType(TypographyType type) {
        setState(STATE_TYPE, type);
        return this;
    }

    public Boolean getUnderline() {
        return getState("underline", Boolean.class);
    }

    /**
     * 添加下划线样式
     *
     * @param underline 默认值：false
     **/
    public Text setUnderline(Boolean underline) {
        setState("underline", underline);
        return this;
    }

}