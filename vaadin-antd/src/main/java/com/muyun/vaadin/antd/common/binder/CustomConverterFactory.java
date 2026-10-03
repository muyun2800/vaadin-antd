package com.muyun.vaadin.antd.common.binder;

/**
 * CustomConverterFactory
 *
 * @author muyun
 **/

import com.vaadin.flow.data.converter.Converter;
import com.vaadin.flow.data.converter.ConverterFactory;
import com.vaadin.flow.data.converter.DefaultConverterFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 *
 */
public class CustomConverterFactory implements ConverterFactory {
    private final ConverterFactory defaultFactory;
    private final transient Map<ConverterKey, Converter<?, ?>> registeredConverters;

    public CustomConverterFactory() {
        this.defaultFactory = DefaultConverterFactory.INSTANCE;
        this.registeredConverters = new HashMap<>();
    }

    public <P, M> void registerConverter(Class<P> presentationType, Class<M> modelType, Converter<P, M> converter) {
        registeredConverters.put(new ConverterKey(presentationType, modelType), converter);
    }

    @Override
    public <P, M> Optional<Converter<P, M>> newInstance(Class<P> presentationType, Class<M> modelType) {
        // First check if we have a custom converter registered
        Converter<P, M> customConverter =
                (Converter<P, M>) registeredConverters.get(new ConverterKey(presentationType, modelType));
        if (customConverter != null) {
            return Optional.of(customConverter);
        }

        // Fall back to the default factory
        return defaultFactory.newInstance(presentationType, modelType);
    }

    /**
     *
     */
    private static class ConverterKey {
        private final Class<?> presentationType;
        private final Class<?> modelType;

        public ConverterKey(Class<?> presentationType, Class<?> modelType) {
            this.presentationType = presentationType;
            this.modelType = modelType;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ConverterKey that = (ConverterKey) o;
            return presentationType.equals(that.presentationType) && modelType.equals(that.modelType);
        }

        @Override
        public int hashCode() {
            return presentationType.hashCode() * 31 + modelType.hashCode();
        }
    }
}