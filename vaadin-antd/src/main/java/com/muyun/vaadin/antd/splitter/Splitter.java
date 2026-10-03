package com.muyun.vaadin.antd.splitter;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.muyun.vaadin.antd.splitter.event.SplitterResizeEndEvent;
import com.muyun.vaadin.antd.splitter.event.SplitterResizeEvent;
import com.muyun.vaadin.antd.splitter.event.SplitterResizeStartEvent;
import com.muyun.vaadin.antd.splitter.props.SplitterPanel;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.ArrayList;
import java.util.List;

import static com.muyun.vaadin.antd.common.Constants.STATE_LAYOUT;

/**
 * Splitter
 *
 * @author muyun
 **/
@JsModule("./antd/splitter/splitter.tsx")
@Tag("antd-splitter")
public class Splitter extends BaseAntdComponent<Splitter> {

    private transient List<SplitterPanel> splitterPanelList = new ArrayList<>();

    public Splitter() {
        // nop
    }


    /**
     * 是否开启拖拽伸缩
     * * 默认值：true
     *
     * @param resizable
     * @return
     */
    public Splitter setResizable(Boolean resizable) {
        setState("resizable", resizable);
        return this;
    }


    /**
     * 布局方向
     **/
    public Layout getLayout() {
        return getState(STATE_LAYOUT, Layout.class);
    }

    /**
     * 布局方向
     *
     * @param layout 默认值：horizontal
     **/
    public Splitter setLayout(Layout layout) {
        setState(STATE_LAYOUT, layout);
        return this;
    }


    /**
     * 延迟渲染模式
     **/
    public Boolean getLazy() {
        return getState("lazy", Boolean.class);
    }

    /**
     * 延迟渲染模式
     *
     * @param lazy 默认值：false
     **/
    public Splitter setLazy(Boolean lazy) {
        setState("lazy", lazy);
        return this;
    }


    public Splitter setPanelList(List<SplitterPanel> splitterPanelList) {
        for (int i = 0; i < splitterPanelList.size(); i++) {
            SplitterPanel splitterPanel = splitterPanelList.get(i);
            // 设置 contentWrapperName
            String contentWrapperName = "contentWrapper-" + i;
            splitterPanel.setContentWrapperName(contentWrapperName);
            // 为 pannel添加子元素
            Element contentWrapper = getContentElement(contentWrapperName);
            for (Component child : splitterPanel.getChildren()) {
                contentWrapper.appendChild(child.getElement());
            }
        }
        setState("panelList", splitterPanelList);
        this.splitterPanelList = splitterPanelList;
        return this;
    }


    /**
     * @param splitterPanelList
     * @return
     */
    public Splitter setPanelList(SplitterPanel... splitterPanelList) {
        return setPanelList(List.of(splitterPanelList));
    }


    public List<SplitterPanel> getPanelList() {
        return splitterPanelList;

    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Splitter addResizeStartListener(ComponentEventListener<SplitterResizeStartEvent> listener) {
        super.addListener(SplitterResizeStartEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Splitter addResizeListener(ComponentEventListener<SplitterResizeEvent> listener) {
        super.addListener(SplitterResizeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Splitter addResizeEndListener(ComponentEventListener<SplitterResizeEndEvent> listener) {
        super.addListener(SplitterResizeEndEvent.class, listener);
        return this;
    }


}