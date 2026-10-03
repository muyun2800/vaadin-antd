package com.muyun.vaadin.antd.typography;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.Clickable;
import com.muyun.vaadin.antd.typography.enums.TypographyType;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Title
 *
 * @author muyun
 **/
@JsModule("./antd/typography/title.tsx")
@Tag("antd-title")
public class Title extends BaseAntdComponent<Title> implements Clickable<Title> {

    public Title() {
    }

    public Title(String text) {
        this.setText(text);
    }

    public Title(String text, int level) {
        this.setText(text);
        this.setLevel(level);
    }

    /**
     * @param
     **/
    public Title setText(String text) {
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
    public Title setCode(Boolean code) {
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
    public Title setCopyable(String copyable) {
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
    public Title setDeleted(Boolean deleted) {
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
    public Title setDisabled(Boolean disabled) {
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
    public Title setEditable(String editable) {
        setState("editable", editable);
        return this;
    }

    public String getEllipsis() {
        return getState("ellipsis", String.class);
    }

    /**
     * 自动溢出省略，为对象时可设置省略行数、是否可展开、添加后缀等
     *
     * @param ellipsis 默认值：false
     **/
    public Title setEllipsis(String ellipsis) {
        setState("ellipsis", ellipsis);
        return this;
    }

    public Integer getLevel() {
        return getState("level", Integer.class);
    }

    /**
     * 重要程度，相当于 h1、h2、h3、h4、h5
     *
     * @param level 默认值：1
     **/
    public Title setLevel(Integer level) {
        setState("level", level);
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
    public Title setMark(Boolean mark) {
        setState("mark", mark);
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
    public Title setItalic(Boolean italic) {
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
    public Title setType(TypographyType type) {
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
    public Title setUnderline(Boolean underline) {
        setState("underline", underline);
        return this;
    }

}