package com.muyun.vaadin.antd.progress;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.progress.enums.*;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Progress
 *
 * @author muyun
 **/
@JsModule("./antd/progress/progress.tsx")
@Tag("antd-progress")
public class Progress extends BaseAntdComponent<Progress> {

    public Progress() {
        // nop
    }

    /**
     * 内容的模板函数
     **/
    public String getFormat() {
        return getState("format", String.class);
    }

    /**
     * 内容的模板函数
     *
     * @param format 默认值：(percent) => percent + %
     **/
    public Progress setFormat(String format) {
        setState("format", format);
        return this;
    }

    /**
     * 百分比
     **/
    public Double getPercent() {
        return getState("percent", Double.class);
    }

    /**
     * 百分比
     *
     * @param percent 默认值：0
     **/
    public Progress setPercent(Number percent) {
        setState("percent", percent);
        return this;
    }

    /**
     * 是否显示进度数值或状态图标
     **/
    public Boolean getShowInfo() {
        return getState("showInfo", Boolean.class);
    }

    /**
     * 是否显示进度数值或状态图标
     *
     * @param showInfo 默认值：true
     **/
    public Progress setShowInfo(Boolean showInfo) {
        setState("showInfo", showInfo);
        return this;
    }

    /**
     * 状态，可选：success exception normal active(仅限 line)
     **/
    public ProgressStatus getStatus() {
        return getState(STATE_STATUS, ProgressStatus.class);
    }


    /**
     * 状态，可选：success exception normal active(仅限 line)
     *
     * @param status 默认值：-
     **/
    public Progress setStatus(ProgressStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }

    /**
     * 进度条的色彩
     **/
    public String getStrokeColor() {
        return getState("strokeColor", String.class);
    }

    /**
     * 进度条的色彩
     *
     * @param strokeColor 默认值：-
     **/
    public Progress setStrokeColor(String strokeColor) {
        setState("strokeColor", strokeColor);
        return this;
    }

    /**
     * 进度条的样式
     **/
    public StrokeLinecap getStrokeLinecap() {
        return getState("strokeLinecap", StrokeLinecap.class);
    }

    /**
     * 进度条的样式
     *
     * @param strokeLinecap 默认值：round
     **/
    public Progress setStrokeLinecap(StrokeLinecap strokeLinecap) {
        setState("strokeLinecap", strokeLinecap);
        return this;
    }

    /**
     * 成功进度条相关配置
     **/
    public Double getSuccess() {
        return getState("success", Double.class);
    }

    /**
     * 成功进度条相关配置
     *
     * @param success 默认值：-
     **/
    public Progress setSuccess(Number success) {
        setState("success", success);
        return this;
    }

    /**
     * 未完成的分段的颜色
     **/
    public String getTrailColor() {
        return getState("trailColor", String.class);
    }

    /**
     * 未完成的分段的颜色
     *
     * @param trailColor 默认值：-
     **/
    public Progress setTrailColor(String trailColor) {
        setState("trailColor", trailColor);
        return this;
    }

    /**
     * 类型，可选 line circle dashboard
     **/
    public String getType() {
        return getState(STATE_TYPE, String.class);
    }

    /**
     * 类型，可选 line circle dashboard
     *
     * @param type 默认值：line
     **/
    public Progress setType(ProgressType type) {
        setState(STATE_TYPE, type);
        return this;
    }

    /**
     * 进度条的尺寸
     **/
    public Double getSize() {
        return getState(STATE_SIZE, Double.class);
    }

    /**
     * 进度条的尺寸
     *
     * @param size 默认值："default"
     **/
    public Progress setSize(Number size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 进度条的尺寸
     *
     * @param size 默认值："default"
     **/
    public Progress setSize(String size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 进度条的尺寸
     *
     * @param size 默认值："default"
     **/
    public Progress setSize(ProgressSize size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 进度条总共步数
     **/
    public Double getSteps() {
        return getState("steps", Double.class);
    }

    /**
     * 进度条总共步数
     *
     * @param steps 默认值：-
     **/
    public Progress setSteps(Number steps) {
        setState("steps", steps);
        return this;
    }

    /**
     * 进度条类型为"line"专有属性。用于四舍五入数值的函数。
     **/
    public Double getRounding() {
        return getState("rounding", Double.class);
    }

    /**
     * 进度条类型为"line"专有属性。用于四舍五入数值的函数。
     *
     * @param rounding 默认值：Math.round
     **/
    public Progress setRounding(Number rounding) {
        setState("rounding", rounding);
        return this;
    }


    /**
     * 进度条类型为"line"专有属性。进度数值位置，传入对象，align 表示数值的水平位置，type 表示数值在进度条内部还是外部。
     **/
    public String getPercentPosition() {
        return getState("percentPosition", String.class);
    }

    /**
     * 进度条类型为"line"专有属性。进度数值位置，传入对象，align 表示数值的水平位置，type 表示数值在进度条内部还是外部。
     *
     * @param percentPosition 默认值：{ align: "end", type: "outer" }
     **/
    public Progress setPercentPosition(String percentPosition) {
        setState("percentPosition", percentPosition);
        return this;
    }

    /**
     * 进度条类型"circle"和"dashboard"专有属性。进度条线的宽度，单位是进度条画布宽度的百分比
     **/
    public Double getStrokeWidth() {
        return getState("strokeWidth", Double.class);
    }

    /**
     * 进度条类型"circle"和"dashboard"专有属性。进度条线的宽度，单位是进度条画布宽度的百分比
     *
     * @param strokeWidth 默认值：6
     **/
    public Progress setStrokeWidth(Number strokeWidth) {
        setState("strokeWidth", strokeWidth);
        return this;
    }

    /**
     * 进度条类型"dashboard"专有属性。仪表盘进度条缺口角度，可取值 0 ~ 295
     **/
    public Double getGapDegree() {
        return getState("gapDegree", Double.class);
    }

    /**
     * 进度条类型"dashboard"专有属性。仪表盘进度条缺口角度，可取值 0 ~ 295
     *
     * @param gapDegree 默认值：75
     **/
    public Progress setGapDegree(Number gapDegree) {
        setState("gapDegree", gapDegree);
        return this;
    }

    /**
     * 进度条类型"dashboard"专有属性。仪表盘进度条缺口位置
     **/
    public GapPosition getGapPosition() {
        return getState("gapPosition", GapPosition.class);
    }

    /**
     * 进度条类型"dashboard"专有属性。仪表盘进度条缺口位置
     *
     * @param gapPosition 默认值：bottom
     **/
    public Progress setGapPosition(GapPosition gapPosition) {
        setState("gapPosition", gapPosition);
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

}