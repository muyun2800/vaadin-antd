package com.muyun.vaadin.antd.alert;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.STATE_DIRECTION;

/**
 * Marquee
 *
 * @author muyun
 **/
@JsModule("./antd/alert/marquee.tsx")
@Tag("antd-marquee")
public class Marquee extends BaseAntdComponent<Marquee> {

    private static final String STATE_CONTENT = "content";

    public Marquee() {
        // nop
    }


    /**
     * Whether to automatically fill blank space in the marquee with copies of the children or not
     **/
    public Boolean getAutoFill() {
        return getState("autoFill", Boolean.class);
    }

    /**
     * Whether to automatically fill blank space in the marquee with copies of the children or not
     *
     * @param autoFill 默认值：false
     **/
    public Marquee setAutoFill(Boolean autoFill) {
        setState("autoFill", autoFill);
        return this;
    }

    /**
     * Whether to play or pause the marquee
     **/
    public Boolean getPlay() {
        return getState("play", Boolean.class);
    }

    /**
     * Whether to play or pause the marquee
     *
     * @param play 默认值：true
     **/
    public Marquee setPlay(Boolean play) {
        setState("play", play);
        return this;
    }

    /**
     * Whether to pause the marquee when hovered
     **/
    public Boolean getPauseOnHover() {
        return getState("pauseOnHover", Boolean.class);
    }

    /**
     * Whether to pause the marquee when hovered
     *
     * @param pauseOnHover 默认值：false
     **/
    public Marquee setPauseOnHover(Boolean pauseOnHover) {
        setState("pauseOnHover", pauseOnHover);
        return this;
    }

    /**
     * Whether to pause the marquee when clicked
     **/
    public Boolean getPauseOnClick() {
        return getState("pauseOnClick", Boolean.class);
    }

    /**
     * Whether to pause the marquee when clicked
     *
     * @param pauseOnClick 默认值：false
     **/
    public Marquee setPauseOnClick(Boolean pauseOnClick) {
        setState("pauseOnClick", pauseOnClick);
        return this;
    }

    /**
     * The direction the marquee slides.Warning: Vertical marquees are currently experimental and may be buggy. Please
     * swap the values of the marquee's height and width when setting them
     **/
    public String getDirection() {
        return getState(STATE_DIRECTION, String.class);
    }

    /**
     * The direction the marquee slides.Warning: Vertical marquees are currently experimental and may be buggy. Please
     * swap the values of the marquee's height and width when setting them
     *
     * @param direction 默认值："left"
     **/
    public Marquee setDirection(String direction) {
        setState(STATE_DIRECTION, direction);
        return this;
    }

    /**
     * Speed calculated as pixels/second
     **/
    public Double getSpeed() {
        return getState("speed", Double.class);
    }

    /**
     * Speed calculated as pixels/second
     *
     * @param speed 默认值：50
     **/
    public Marquee setSpeed(Number speed) {
        setState("speed", speed);
        return this;
    }

    /**
     * Duration to delay the animation after render, in seconds
     **/
    public Double getDelay() {
        return getState("delay", Double.class);
    }

    /**
     * Duration to delay the animation after render, in seconds
     *
     * @param delay 默认值：0
     **/
    public Marquee setDelay(Number delay) {
        setState("delay", delay);
        return this;
    }

    /**
     * The number of times the marquee should loop, 0 is equivalent to infinite
     **/
    public Double getLoop() {
        return getState("loop", Double.class);
    }

    /**
     * The number of times the marquee should loop, 0 is equivalent to infinite
     *
     * @param loop 默认值：0
     **/
    public Marquee setLoop(Number loop) {
        setState("loop", loop);
        return this;
    }

    /**
     * Whether to show the gradient or not
     **/
    public Boolean getGradient() {
        return getState("gradient", Boolean.class);
    }

    /**
     * Whether to show the gradient or not
     *
     * @param gradient 默认值：false
     **/
    public Marquee setGradient(Boolean gradient) {
        setState("gradient", gradient);
        return this;
    }

    /**
     * The color of the gradient
     **/
    public String getGradientColor() {
        return getState("gradientColor", String.class);
    }

    /**
     * The color of the gradient
     *
     * @param gradientColor 默认值：white
     **/
    public Marquee setGradientColor(String gradientColor) {
        setState("gradientColor", gradientColor);
        return this;
    }

    /**
     * The width of the gradient on either side
     **/
    public Double getGradientWidth() {
        return getState("gradientWidth", Double.class);
    }

    /**
     * The width of the gradient on either side
     *
     * @param gradientWidth 默认值：200
     **/
    public Marquee setGradientWidth(Number gradientWidth) {
        setState("gradientWidth", gradientWidth);
        return this;
    }


    public Marquee setContent(String... lines) {
        Objects.requireNonNull(lines);
        StringBuilder sb = new StringBuilder();
        for (String line : lines) {
            String lineHtml = "<p>" + line + "</p>";
            sb.append(lineHtml);
        }
        setState(STATE_CONTENT, sb.toString());
        return this;
    }

    /**
     * @param html
     * @return
     */
    public Marquee setContentHtml(String html) {
        Objects.requireNonNull(html);
        setState(STATE_CONTENT, html);
        return this;
    }

    public Marquee doSetContent(String content) {
        setState(STATE_CONTENT, content);
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}