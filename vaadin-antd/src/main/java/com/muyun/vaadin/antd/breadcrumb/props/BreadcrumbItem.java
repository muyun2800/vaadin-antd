package com.muyun.vaadin.antd.breadcrumb.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * BreadcrumbItem // todo 当前只实现了最基本的，后续需要完善。比如 title、separator 要求支持 ReactNode。
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BreadcrumbItem {

    String key;

    String href;

    /**
     * Different with `href`. It will concat all prev `path` to the current one.
     */
    String path;

    String title;

    String separator;

}