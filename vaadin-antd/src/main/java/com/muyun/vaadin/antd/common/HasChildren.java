package com.muyun.vaadin.antd.common;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.dom.Element;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.CONTENT_WRAPPER;

/**
 * @author muyun
 **/
public interface HasChildren<T extends BaseAntdComponent<T>> {


    /**
     * 添加子元素
     *
     * @param children
     */
    @SuppressWarnings("java:S3740")
    default T add(Collection<Component> children) {
        Objects.requireNonNull(children, "Children must not be null");
        T self = (T) this;
        Element contentWrapper = self.getContentElement(CONTENT_WRAPPER);
        for (Component child : children) {
            contentWrapper.appendChild(child.getElement());
        }
        return self;
    }


    /**
     * 添加子元素
     *
     * @param children
     */
    default T add(Component... children) {
        Objects.requireNonNull(children, "Children must not be null");
        return add(Arrays.asList(children));
    }


    /**
     * 添加文本作为子元素
     *
     * @param text the text to add, not <code>null</code>
     */
    @SuppressWarnings("java:S3740")
    default T add(String text) {
//        T self = (T) this;
//         // todo  这个add 有问题。
//        Element contentWrapper = self.getContentElement(CONTENT_WRAPPER);
//        contentWrapper.setText(text);
//        return self;
        return add(new Text(text));
    }


    @SuppressWarnings("java:S3740")
    default T remove(Collection<Component> components) {
        Objects.requireNonNull(components, "Components should not be null");
        for (Component component : components) {
            component.removeFromParent();
        }
        return (T) this;
    }


    @SuppressWarnings("java:S3740")
    default T remove(Component... components) {
        Objects.requireNonNull(components, "Components should not be null");
        return remove(Arrays.asList(components));
    }


    @SuppressWarnings("java:S3740")
    default T removeAll() {
        T self = (T) this;
        Element contentWrapper = self.getContentElement(CONTENT_WRAPPER);
        contentWrapper.removeAllChildren();
        return self;
    }


}