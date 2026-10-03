package com.muyun.vaadin.antd.typography;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.Clickable;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.typography.enums.TypographyType;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.STATE_DISABLED;
import static com.muyun.vaadin.antd.common.Constants.STATE_TYPE;

/**
 * Paragraph
 *
 * @author muyun
 **/
@JsModule("./antd/typography/paragraph.tsx")
@Tag("antd-paragraph")
public class Paragraph extends BaseAntdComponent<Paragraph> implements Clickable<Paragraph>, HasChildren<Paragraph> {

    public Paragraph() {
        // nop
    }

    public Boolean getCode() {
        return getState("code", Boolean.class);
    }

    /**
     * 添加代码样式
     *
     * @param code 默认值：false
     **/
    public Paragraph setCode(Boolean code) {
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
    public Paragraph setCopyable(String copyable) {
        setState("copyable", copyable);
        return this;
    }

    public Boolean getDelete() {
        return getState("delete", Boolean.class);
    }

    /**
     * 添加删除线样式
     *
     * @param delete 默认值：false
     **/
    public Paragraph setDelete(Boolean delete) {
        setState("delete", delete);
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
    public Paragraph setDisabled(Boolean disabled) {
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
    public Paragraph setEditable(String editable) {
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
    public Paragraph setEllipsis(String ellipsis) {
        setState("ellipsis", ellipsis);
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
    public Paragraph setMark(Boolean mark) {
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
    public Paragraph setStrong(Boolean strong) {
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
    public Paragraph setItalic(Boolean italic) {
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
    public Paragraph setType(TypographyType type) {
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
    public Paragraph setUnderline(Boolean underline) {
        setState("underline", underline);
        return this;
    }


}