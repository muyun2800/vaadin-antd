import { notification } from 'antd';

(function (window) {
    // 确保命名空间存在
    window.vaadin = window.vaadin || {};
    window.vaadin.antd = window.vaadin.antd || {};
    // 挂载到全局命名空间
    if (!window.vaadin.antd.notification) {
        window.vaadin.antd.notification = {
            // open
            open: function (props) {
                notification.open(props);
            }
        };
    }
})(window);