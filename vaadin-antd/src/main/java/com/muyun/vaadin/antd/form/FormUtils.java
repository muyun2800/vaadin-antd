package com.muyun.vaadin.antd.form;

import cn.hutool.core.util.ReflectUtil;
import com.vaadin.flow.component.Component;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Method;

/**
 * FormUtils
 *
 * @author muyun
 **/
@Slf4j
class FormUtils {


    /**
     * @param component
     * @return
     */
    public static boolean hasGetDefaultValueMethod(Component component) {
        if (component == null) {
            return false;
        }
        try {
            Method getDefaultValueMethod = ReflectUtil.getMethodByName(component.getClass(), "getDefaultValue");
            return getDefaultValueMethod != null;
        } catch (Exception exp) {
            return false;
        }
    }

    /**
     * @param component
     * @return
     */
    public static Object callGetDefaultValueMethod(Component component) {
        if (component == null) {
            return null;
        }
        try {
            Method getDefaultValueMethod = ReflectUtil.getMethodByName(component.getClass(), "getDefaultValue");
            //  调用 component getDefaultValue方法
            return ReflectUtil.invoke(component, getDefaultValueMethod);
        } catch (Exception exp) {
            log.debug("callGetDefaultValueMethod 调用反射失败, 错误信息:{}", exp.getMessage());
            return null;
        }
    }


    /**
     * @param component
     * @return
     */
    public static boolean hasGetValueMethod(Component component) {
        if (component == null) {
            return false;
        }
        try {
            Method getValueMethod = ReflectUtil.getMethodByName(component.getClass(), "getValue");
            return getValueMethod != null;
        } catch (Exception exp) {
            return false;
        }
    }

    /**
     * @param component
     * @return
     */
    public static Object callGetValueMethod(Component component) {
        if (component == null) {
            return null;
        }
        try {
            Method getValueMethod = ReflectUtil.getMethodByName(component.getClass(), "getValue");
            //  调用 component getValue方法
            return ReflectUtil.invoke(component, getValueMethod);
        } catch (Exception exp) {
            log.debug("callGetValueMethod 调用反射失败, 错误信息:{}", exp.getMessage());
            return null;
        }
    }


    public static boolean hasSetValueMethod(Component component) {
        if (component == null) {
            return false;
        }
        try {
            Method setValueMethod = ReflectUtil.getMethodByName(component.getClass(), "setValue");
            return setValueMethod != null;
        } catch (Exception exp) {
            return false;
        }

    }


    /**
     * @param component
     * @param args
     * @return
     */
    public static Object callSetValueMethod(Component component, Object... args) {
        if (component == null) {
            return null;
        }
        try {
            Method setValueMethod = ReflectUtil.getMethodByName(component.getClass(), "setValue");
            //  调用 component getDefaultValue方法
            return ReflectUtil.invoke(component, setValueMethod, args);
        } catch (Exception e) {
            log.debug("callSetValueMethod 调用反射失败, 错误信息: {}", e.getMessage());
            return null;
        }
    }


}