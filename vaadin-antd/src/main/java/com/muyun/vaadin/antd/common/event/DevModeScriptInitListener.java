package com.muyun.vaadin.antd.common.event;


import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinServiceInitListener;
import com.vaadin.flow.server.communication.IndexHtmlRequestListener;
import org.jsoup.nodes.DataNode;

public class DevModeScriptInitListener implements VaadinServiceInitListener {

    @Override
    public void serviceInit(ServiceInitEvent event) {
        boolean productionMode = event.getSource()
                                      .getDeploymentConfiguration()
                                      .isProductionMode();
        // 生成环境不处理
        if (productionMode) {
            return;
        }
        // 注入一段内联 JS（也可改为外部 src）
        IndexHtmlRequestListener listener = response -> {
            response.getDocument().head()
                    .appendElement("script")
                    .attr("type", "text/javascript")
                    // 注意：text 内容会被 Jsoup 转义，需用 DataNode 写入原始 JS
                    .appendChild(new DataNode("""
                            console.error = (...args) => {
                                  // 要抑制的错误
                                  const suppressedErrors = [
                                    'Warning: Can not find FormContext. Please make sure you wrap Field under Form',
                                    'Warning: findDOMNode is deprecated and will be removed in the next major release',
                                    'Warning: [antd: notification] Static function can not consume context like dynamic theme',
               
                                  ];
                                  // 检查是否包含任何需要抑制的错误文本
                                  const containsSuppressedErrors = args.some(arg => {
                                    const text = typeof arg === 'string' ? arg : arg?.message || String(arg);
                                    return suppressedErrors.some(warning => text.includes(warning));
                                  });
                                  if (!containsSuppressedErrors) {
                                    browserConsoleError(...args);
                                  }
                                  window.Vaadin.ConsoleErrors.push(args);
                             }
                             """
                    ));
        };
        event.addIndexHtmlRequestListener(listener);
    }
}