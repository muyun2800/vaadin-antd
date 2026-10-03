package com.muyun.vaadin.antd.tabs;

import cn.hutool.core.collection.CollUtil;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.tabs.enums.TabPosition;
import com.muyun.vaadin.antd.tabs.enums.TabType;
import com.muyun.vaadin.antd.tabs.event.TabsChangeEvent;
import com.muyun.vaadin.antd.tabs.event.TabsEditEvent;
import com.muyun.vaadin.antd.tabs.props.TabItem;
import com.vaadin.flow.component.ClientCallable;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Tabs
 *
 * @author muyun
 **/
@JsModule("./antd/tabs/tabs.tsx")
@Tag("antd-tabs")
@Slf4j
public class Tabs extends BaseAntdComponent<Tabs> {

    private static final String STATE_ACTIVE_KEY = "activeKey";

    public Tabs() {
        addStateChangeListener(STATE_ACTIVE_KEY, Object.class, p -> {
        });


//        addChangeListener(event -> {
//            System.out.println("tab ChangeEvent = " + event.getActiveKey());
//
//            appendChildToDom(event.getActiveKey());
//        });


    }


    /**
     * 当前激活 tab 面板的 key
     **/
    public String getActiveKey() {
        return getState(STATE_ACTIVE_KEY, String.class);
    }

    /**
     * 当前激活 tab 面板的 key
     *
     * @param activeKey 默认值：-
     **/
    public Tabs setActiveKey(String activeKey) {
        setState(STATE_ACTIVE_KEY, activeKey);

        appendChildToDom(activeKey);

        return this;
    }

    /**
     * 是否使用动画切换 Tabs
     **/
    public Boolean getAnimated() {
        return getState("animated", Boolean.class);
    }

    /**
     * 是否使用动画切换 Tabs
     *
     * @param animated 默认值：{ inkBar: true, tabPane: false }
     **/
    public Tabs setAnimated(Boolean animated) {
        setState("animated", animated);
        return this;
    }

    /**
     * 标签居中展示
     **/
    public Boolean getCentered() {
        return getState("centered", Boolean.class);
    }

    /**
     * 标签居中展示
     *
     * @param centered 默认值：false
     **/
    public Tabs setCentered(Boolean centered) {
        setState("centered", centered);
        return this;
    }

    /**
     * 初始化选中面板的 key，如果没有设置 activeKey
     **/
    public String getDefaultActiveKey() {
        return getState("defaultActiveKey", String.class);
    }

    /**
     * 初始化选中面板的 key，如果没有设置 activeKey
     *
     * @param defaultActiveKey 默认值：第一个面板的 key
     **/
    public Tabs setDefaultActiveKey(String defaultActiveKey) {
        setState("defaultActiveKey", defaultActiveKey);
        return this;
    }

    /**
     * 是否隐藏加号图标，在 type="editable-card" 时有效
     **/
    public Boolean getHideAdd() {
        return getState("hideAdd", Boolean.class);
    }

    /**
     * 是否隐藏加号图标，在 type="editable-card" 时有效
     *
     * @param hideAdd 默认值：false
     **/
    public Tabs setHideAdd(Boolean hideAdd) {
        setState("hideAdd", hideAdd);
        return this;
    }

    /**
     * 自定义指示条的长度和对齐方式
     **/
    public Double getIndicator() {
        return getState("indicator", Double.class);
    }

    /**
     * 自定义指示条的长度和对齐方式
     *
     * @param indicator 默认值：-
     **/
    public Tabs setIndicator(Number indicator) {
        setState("indicator", indicator);
        return this;
    }


    /**
     * 自定义折叠菜单属性
     **/
    public String getMore() {
        return getState("more", String.class);
    }

    /**
     * 自定义折叠菜单属性
     *
     * @param more 默认值：{ icon: <EllipsisOutlined /> , trigger: 'hover' }
     **/
    public Tabs setMore(String more) {
        setState("more", more);
        return this;
    }

    /**
     * 更多菜单的 className
     **/
    public String getPopupClassName() {
        return getState("popupClassName", String.class);
    }

    /**
     * 更多菜单的 className
     *
     * @param popupClassName 默认值：-
     **/
    public Tabs setPopupClassName(String popupClassName) {
        setState("popupClassName", popupClassName);
        return this;
    }

    /**
     * 替换 TabBar，用于二次封装标签头
     **/
    public String getRenderTabBar() {
        return getState("renderTabBar", String.class);
    }

    /**
     * 替换 TabBar，用于二次封装标签头
     *
     * @param renderTabBar 默认值：-
     **/
    public Tabs setRenderTabBar(String renderTabBar) {
        setState("renderTabBar", renderTabBar);
        return this;
    }

    /**
     * 大小，提供 large middle 和 small 三种大小
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 大小，提供 large middle 和 small 三种大小
     *
     * @param size 默认值：middle
     **/
    public Tabs setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * tabs 之间的间隙
     **/
    public Double getTabBarGutter() {
        return getState("tabBarGutter", Double.class);
    }

    /**
     * tabs 之间的间隙
     *
     * @param tabBarGutter 默认值：-
     **/
    public Tabs setTabBarGutter(Number tabBarGutter) {
        setState("tabBarGutter", tabBarGutter);
        return this;
    }

    /**
     * tab bar 的样式对象
     **/
    public ReactStyle getTabBarStyle() {
        return getState("tabBarStyle", ReactStyle.class);
    }

    /**
     * tab bar 的样式对象
     *
     * @param tabBarStyle 默认值：-
     **/
    public Tabs setTabBarStyle(ReactStyle tabBarStyle) {
        setState("tabBarStyle", tabBarStyle);
        return this;
    }

    /**
     * 页签位置，可选值有 top right bottom left
     **/
    public TabPosition getTabPosition() {
        return getState("tabPosition", TabPosition.class);
    }

    /**
     * 页签位置，可选值有 top right bottom left
     *
     * @param tabPosition 默认值：top
     **/
    public Tabs setTabPosition(TabPosition tabPosition) {
        setState("tabPosition", tabPosition);
        return this;
    }


    /**
     * 页签的基本样式，可选 line、card editable-card 类型
     **/
    public TabType getType() {
        return getState(STATE_TYPE, TabType.class);
    }

    /**
     * 页签的基本样式，可选 line、card editable-card 类型
     *
     * @param type 默认值：line
     **/
    public Tabs setType(TabType type) {
        setState(STATE_TYPE, type);
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Tabs setHasAddIcon(boolean hasAddIcon) {
        setState("hasAddIcon", hasAddIcon);
        return this;
    }

    /**
     *
     **/
    public String getAddIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Tabs setAddIcon(Component addIcon) {
        Element addIconWrapper = getContentElement("addIconWrapper");
        if (addIcon == null) {
            setHasAddIcon(false);
            addIconWrapper.removeAllChildren();
        } else {
            setHasAddIcon(true);
            addIconWrapper.removeAllChildren();
            addIconWrapper.appendChild(addIcon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Tabs setHasRemoveIcon(boolean hasRemoveIcon) {
        setState("hasRemoveIcon", hasRemoveIcon);
        return this;
    }

    /**
     *
     **/
    public String getRemoveIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Tabs setRemoveIcon(Component removeIcon) {
        Element removeIconWrapper = getContentElement("removeIconWrapper");
        if (removeIcon == null) {
            setHasRemoveIcon(false);
            removeIconWrapper.removeAllChildren();
        } else {
            setHasRemoveIcon(true);
            removeIconWrapper.removeAllChildren();
            removeIconWrapper.appendChild(removeIcon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Tabs setHasTabBarExtraContent(boolean hasTabBarExtraContent) {
        setState("hasTabBarExtraContent", hasTabBarExtraContent);
        return this;
    }

    /**
     *
     **/
    public String getTabBarExtraContent() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Tabs setTabBarExtraContent(String tabBarExtraContentText) {
        setHasTabBarExtraContent(true);
        Element tabBarExtraContentWrapper = getContentElement("tabBarExtraContentWrapper");
        tabBarExtraContentWrapper.setText(tabBarExtraContentText);
        return this;
    }

    /**
     *
     **/
    public Tabs setTabBarExtraContent(Component tabBarExtraContent) {
        Element tabBarExtraContentWrapper = getContentElement("tabBarExtraContentWrapper");
        if (tabBarExtraContent == null) {
            setHasTabBarExtraContent(false);
            tabBarExtraContentWrapper.removeAllChildren();
        } else {
            setHasTabBarExtraContent(true);
            tabBarExtraContentWrapper.removeAllChildren();
            tabBarExtraContentWrapper.appendChild(tabBarExtraContent.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Tabs addChangeListener(ComponentEventListener<TabsChangeEvent> listener) {
        super.addListener(TabsChangeEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Tabs addEditListener(ComponentEventListener<TabsEditEvent> listener) {
        super.addListener(TabsEditEvent.class, listener);
        return this;
    }

    // ********************************************** items相关 ***********************************************************

    private List<TabItem> items = new ArrayList<>();


    /**
     * 配置选项卡内容
     **/
    public List<TabItem> getItems() {
        return this.items;
    }


    /**
     * @param item
     */
    public void addItem(TabItem item) {
        this.items.add(item);
        setItems(this.items);
        // 激活新页签
        this.setActiveKey(item.getKey());
    }


    /**
     * @param targetKey
     */
    public void removeItem(String targetKey) {
        // 获取上一个页签的索引
        int lastIndex = -1;
        for (int i = 0; i < items.size(); i++) {
            TabItem item = items.get(i);
            if (item.getKey().equals(targetKey)) {
                lastIndex = i - 1;
                break;
            }
        }
        // 移除tab
        items.removeIf(item1 -> item1.getKey().equals(targetKey));
        setState("items", items);
        // 激活上一个页签（如果存在）
        if (CollUtil.isNotEmpty(items) && lastIndex >= 0) {
            String newActiveKey = items.get(lastIndex).getKey();
            setActiveKey(newActiveKey);
        }
    }

    /**
     * 配置选项卡内容
     *
     * @param items 默认值：[]
     **/
    public Tabs setItems(List<TabItem> items) {
        // items可能是不可修改的，所以不能直接赋值给this.items
        this.items = new ArrayList<>(items);
        setState(STATE_ITEMS, items);


        for (TabItem item : items) {

            appendChildToDom(item.getKey());
        }

        return this;
    }

    /**
     * 配置选项卡内容
     *
     * @param items 默认值：[]
     **/
    public Tabs setItems(TabItem... items) {
        return setItems(Arrays.asList(items));
    }


    /**
     * 此方法被client调用
     */
    @ClientCallable
    private void onTabChildrenRender(String activeKey) {
        System.out.println("activeKey = " + activeKey);
        appendChildToDom(activeKey);
    }


    /**
     * 添加子元素
     *
     * @param itemKey
     */
    private void appendChildToDom(String itemKey) {
        Optional<TabItem> tabItemOptional = this.items.stream().filter(p -> p.getKey().equals(itemKey)).findFirst();
        if (tabItemOptional.isEmpty()) {
            return;
        }
        //
        Element childElement = tabItemOptional.get().getChildrenComponent().getElement();
        // 当未添加过，则添加
        if (!childElement.isVirtualChild()) {
            try {
                // 添加到virtualChild中，先不渲染出来。等到被js移动到正确的位置再渲染
                getElement().appendVirtualChild(childElement);
            } catch (Exception exp) {
                // nop
                log.warn("tabChildrenWrapper已经被appendVirtualChild", exp);
                exp.printStackTrace();
            }
        }
        // 附加到父组件中
        getElement().callJsFunction("attachToParent", childElement, tabItemOptional.get().getChildrenWrapperId());


    }

}