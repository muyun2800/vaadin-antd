package com.muyun.vaadin.antd.common.binder;


import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.RequiredFieldConfigurator;
import com.vaadin.flow.data.converter.Converter;
import com.vaadin.flow.data.converter.ConverterFactory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * ExtendedBeanValidationBinder
 *
 * @author muyun
 **/
public class ExtBeanValidationBinder<T> extends BeanValidationBinder<T> {


    private static final CustomConverterFactory CONVERTER_FACTORY = new CustomConverterFactory();


    public ExtBeanValidationBinder(Class<T> beanType) {
        super(beanType);

        initRequiredConfigurator();

    }


    /**
     * 初始化 RequiredFieldConfigurator, 支持 @NotNull, @NotEmpty, @Size, @NotBlank
     */
    private void initRequiredConfigurator() {
        // 检查 @NotNull
        RequiredFieldConfigurator notNullConfigurator = (annotation, binding) ->
                annotation.annotationType().equals(NotNull.class);
        // 检查 @NotEmpty
        RequiredFieldConfigurator notEmptyConfigurator = (annotation, binding) ->
                (annotation.annotationType().equals(NotEmpty.class) ||
                 annotation.annotationType().getName().equals("org.hibernate.validator.constraints.NotEmpty"));
        // 检查 @Size
        RequiredFieldConfigurator sizeConfigurator = (annotation, binding) ->
                annotation.annotationType().equals(Size.class) &&
                ((Size) annotation).min() > 0;
        // 检查 NotBlank
        RequiredFieldConfigurator notBlankConfigurator = (annotation, binding) ->
                annotation.annotationType().equals(NotBlank.class);
        //
        RequiredFieldConfigurator chainedConfigurator = notNullConfigurator
                .chain(notEmptyConfigurator)
                .chain(sizeConfigurator)
                .chain(notBlankConfigurator);
        // 设置 RequiredFieldConfigurator
        super.setRequiredConfigurator(chainedConfigurator);
    }


    @Override
    public ConverterFactory getConverterFactory() {
        return CONVERTER_FACTORY;
    }

    public static <P, M> void registerConverter(Class<P> presentationType, Class<M> modelType, Converter<P, M> converter) {
        CONVERTER_FACTORY.registerConverter(presentationType, modelType, converter);
    }


}