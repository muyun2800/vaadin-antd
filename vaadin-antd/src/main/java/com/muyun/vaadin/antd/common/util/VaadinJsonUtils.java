package com.muyun.vaadin.antd.common.util;

import elemental.json.JsonObject;

/**
 * VaadinJson
 *
 * @author muyun
 **/
public class VaadinJsonUtils {


    /**
     * @param param
     * @param key
     * @return
     */
    public static String getString(JsonObject param, String key) {
        return param.hasKey(key) ? param.getString(key) : "";
    }


    /**
     * @param param
     * @param key
     * @param defaultValue
     * @return
     */
    public static String getString(JsonObject param, String key, String defaultValue) {
        return param.hasKey(key) ? param.getString(key) : defaultValue;
    }


    /**
     * @param param
     * @param key
     * @return
     */
    public static double getDouble(JsonObject param, String key) {
        return param.hasKey(key) ? param.getNumber(key) : 0;
    }


    /**
     * @param param
     * @param key
     * @param defaultValue
     * @return
     */
    public static double getDouble(JsonObject param, String key, double defaultValue) {
        return param.hasKey(key) ? param.getNumber(key) : defaultValue;
    }


    /**
     * @param param
     * @param key
     * @return
     */
    public static boolean getBoolean(JsonObject param, String key) {
        return param.hasKey(key) ? param.getBoolean(key) : false;
    }


    /**
     * @param param
     * @param key
     * @param defaultValue
     * @return
     */
    public static boolean getBoolean(JsonObject param, String key, boolean defaultValue) {
        return param.hasKey(key) ? param.getBoolean(key) : defaultValue;
    }


}