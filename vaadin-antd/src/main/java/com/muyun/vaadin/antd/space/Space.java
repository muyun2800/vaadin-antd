package com.muyun.vaadin.antd.space;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.space.enums.SpaceAlign;
import com.muyun.vaadin.antd.space.enums.SpaceSize;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Space
 *
 * @author muyun
 **/
@Tag("antd-space")
@JsModule("./antd/space/space.tsx")
@CssImport(value = "./antd/space/space.css")
public class Space extends BaseAntdComponent<Space> implements HasChildren<Space> {

    public Space() {
        // nop
    }

    public SpaceAlign getAlign() {
        return getState(STATE_ALIGN, SpaceAlign.class);
    }

    /**
     * 对齐方式
     *
     * @param align 默认值：-
     **/
    public Space setAlign(SpaceAlign align) {
        setState(STATE_ALIGN, align);
        return this;
    }


    public Direction getDirection() {
        return getState(STATE_DIRECTION, Direction.class);
    }

    /**
     * 间距方向
     *
     * @param direction 默认值：horizontal
     **/
    public Space setDirection(Direction direction) {
        setState(STATE_DIRECTION, direction);
        return this;
    }

    public SpaceSize getSize() {
        return getState(STATE_SIZE, SpaceSize.class);
    }

    /**
     * 间距大小
     * 默认值：small
     **/
    public Space setSize(SpaceSize size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 间距大小
     * 默认值：small
     **/
    public Space setSize(SpaceSize[] size) {
        if (size == null || size.length != 2) {
            throw new IllegalArgumentException("size must be an array of length 2");
        }
        setState(STATE_SIZE, size);
        return this;
    }


    public Space setSize(Integer size) {
        setState(STATE_SIZE, size);
        return this;
    }

    public Space setSize(Integer[] size) {
        if (size == null || size.length != 2) {
            throw new IllegalArgumentException("size must be an array of length 2");
        }
        setState(STATE_SIZE, size);
        return this;
    }

    public String getSplit() {
        return getState("split", String.class);
    }

    /**
     * 设置分隔符
     *
     * @param split 默认值：-
     **/
    public Space setSplit(String split) {
        setState("split", split);
        return this;
    }


    public Boolean getWrap() {
        return getState(STATE_WRAP, Boolean.class);
    }

    /**
     * 是否自动换行，仅在 horizontal 时有效
     *
     * @param wrap 默认值：false
     **/
    public Space setWrap(Boolean wrap) {
        setState(STATE_WRAP, wrap);
        return this;
    }


}