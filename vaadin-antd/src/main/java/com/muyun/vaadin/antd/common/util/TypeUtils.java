package com.muyun.vaadin.antd.common.util;

import cn.hutool.core.lang.ParameterizedTypeImpl;
import com.fasterxml.jackson.core.type.TypeReference;

import java.lang.reflect.Type;
import java.util.List;

/**
 * TypeUtils
 *
 * @author muyun
 **/
public class TypeUtils {

    private TypeUtils() {
        // nop
    }


    /**
     * 获取List<T>的TypeReference
     *
     * @param valueType
     * @param <T>
     * @return
     */
    public static <T> TypeReference<List<T>> getListTypeReference(Class<?> valueType) {
        ParameterizedTypeImpl listType = new ParameterizedTypeImpl(
                new Type[]{valueType},
                null,
                List.class
        );
        TypeReference<List<T>> listTypeReference = new TypeReference<>() {
            @Override
            public Type getType() {
                return listType;
            }
        };
        return listTypeReference;
    }


    /**
     * 获取 List<List<T>> 的 TypeReference
     * 复用已验证的 getListTypeReference 来构造内层类型
     */
    public static <T> TypeReference<List<List<T>>> getListListTypeReference(Class<?> valueType) {
        // 1. 先获取内层 List<T> 的 TypeReference，并提取其 Type
        TypeReference<List<T>> innerRef = getListTypeReference(valueType);
        Type innerType = innerRef.getType();   // 这里返回的是已经被 Jackson 认可的类型

        // 2. 用内层类型作为泛型参数，构造外层 List 的类型
        ParameterizedTypeImpl outerListType = new ParameterizedTypeImpl(
                new Type[]{innerType},   // 外层泛型参数是 innerType
                null,                    // ownerType
                List.class               // rawType
        );

        // 3. 返回 TypeReference，覆盖 getType()
        return new TypeReference<List<List<T>>>() {
            @Override
            public Type getType() {
                return outerListType;
            }
        };
    }


}