package com.muyun.vaadin.antd.result;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.result.enums.ResultStatus;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.STATE_STATUS;

/**
 * Result
 *
 * @author muyun
 **/

@JsModule("./antd/result/result.tsx")
@Tag("antd-result")
public class Result extends BaseAntdComponent<Result> {

    public Result() {
        setHasIcon(false);
    }

    public Result(ResultStatus status) {
        setStatus(status);
        setHasIcon(false);
    }

    /**
     * 结果的状态，决定图标和颜色
     **/
    public ResultStatus getStatus() {
        return getState(STATE_STATUS, ResultStatus.class);
    }

    /**
     * 结果的状态，决定图标和颜色
     *
     * @param status 默认值：info
     **/
    public Result setStatus(ResultStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Result setHasExtra(boolean hasExtra) {
        setState("hasExtra", hasExtra);
        return this;
    }

    /**
     *
     **/
    public String getExtra() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Result setExtra(String extraText) {
        setHasExtra(true);
        Element extraWrapper = getContentElement("extraWrapper");
        extraWrapper.setText(extraText);
        return this;
    }

    /**
     *
     **/
    public Result setExtra(Component extra) {
        Element extraWrapper = getContentElement("extraWrapper");
        if (extra == null) {
            setHasExtra(false);
            extraWrapper.removeAllChildren();
        } else {
            setHasExtra(true);
            extraWrapper.removeAllChildren();
            extraWrapper.appendChild(extra.getElement());
        }
        return this;
    }


    /**
     *
     **/
    private Result setHasSubTitle(boolean hasSubTitle) {
        setState("hasSubTitle", hasSubTitle);
        return this;
    }

    /**
     *
     **/
    public String getSubTitle() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Result setSubTitle(String subTitleText) {
        setHasSubTitle(true);
        Element subTitleWrapper = getContentElement("subTitleWrapper");
        subTitleWrapper.setText(subTitleText);
        return this;
    }

    /**
     *
     **/
    public Result setSubTitle(Component subTitle) {
        Element subTitleWrapper = getContentElement("subTitleWrapper");
        if (subTitle == null) {
            setHasSubTitle(false);
            subTitleWrapper.removeAllChildren();
        } else {
            setHasSubTitle(true);
            subTitleWrapper.removeAllChildren();
            subTitleWrapper.appendChild(subTitle.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Result setHasTitle(boolean hasTitle) {
        setState("hasTitle", hasTitle);

        return this;
    }

    /**
     *
     **/
    public String getTitle() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Result setTitle(String titleText) {
        setHasTitle(true);
        Element titleWrapper = getContentElement("titleWrapper");
        titleWrapper.setText(titleText);
        return this;
    }

    /**
     *
     **/
    public Result setTitle(Component title) {
        Element titleWrapper = getContentElement("titleWrapper");
        if (title == null) {
            setHasTitle(false);
            titleWrapper.removeAllChildren();
        } else {
            setHasTitle(true);
            titleWrapper.removeAllChildren();
            titleWrapper.appendChild(title.getElement());
        }
        return this;
    }


    /**
     *
     **/
    private Result setHasIcon(boolean hasIcon) {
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
    public Result setIcon(Component icon) {
        Element iconWrapper = getContentElement("iconWrapper");
        if (icon == null) {
            setHasIcon(false);
            iconWrapper.removeAllChildren();
        } else {
            icon.addClassName("ant-result-icon");
            setHasIcon(true);
            iconWrapper.removeAllChildren();
            iconWrapper.appendChild(icon.getElement());
        }
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}