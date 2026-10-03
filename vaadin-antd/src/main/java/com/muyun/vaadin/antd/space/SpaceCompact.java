package com.muyun.vaadin.antd.space;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * SpaceCompact
 *
 * @author muyun
 **/
@JsModule("./antd/space/space-compact.tsx")
@Tag("antd-space-compact")
public class SpaceCompact extends BaseAntdComponent<SpaceCompact> implements HasChildren<SpaceCompact> {

    public SpaceCompact() {
        // nop
    }

    public Boolean getBlock() {
        return getState(STATE_BLOCK, Boolean.class);
    }

    /**
     * 将宽度调整为父元素宽度的选项
     *
     * @param block 默认值：false
     **/
    public SpaceCompact setBlock(Boolean block) {
        setState(STATE_BLOCK, block);
        return this;
    }

    public Direction getDirection() {
        return getState(STATE_DIRECTION, Direction.class);
    }

    /**
     * 指定排列方向
     *
     * @param direction 默认值：horizontal
     **/
    public SpaceCompact setDirection(Direction direction) {
        setState(STATE_DIRECTION, direction);
        return this;
    }

    public String getSize() {
        return getState(STATE_SIZE, String.class);
    }

    /**
     * 子组件大小
     *
     * @param size 默认值：middle
     **/
    public SpaceCompact setSize(String size) {
        setState(STATE_SIZE, size);
        return this;
    }


}