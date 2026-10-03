package com.muyun.vaadin.antd.common.enums;

/**
 * IEmum
 *
 * @author muyun
 **/
public interface IEnum<T> {

    T getValue();


    /**
     * 根据字符串值获取对应的枚举实例
     *
     * @param value     枚举对应的字符串值
     * @param enumClass 枚举类型 Class 对象
     * @return 对应的枚举实例
     * @throws IllegalArgumentException 当传入未知的位置值时抛出此异常
     */
    static <E extends Enum<E> & IEnum<?>> E fromValue(String value, Class<E> enumClass) {
        for (E enumConstant : enumClass.getEnumConstants()) {
            if (enumConstant.getValue().toString().equalsIgnoreCase(value)) {
                return enumConstant;
            }
        }
        throw new IllegalArgumentException("Unknown enum value: " + value);
    }
}