// //import { ReactAdapterElement, RenderHooks } from 'Frontend/generated/flow/ReactAdapter';
// import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter';
// import { ReactElement } from 'react';
// import { message } from 'antd';

// class AntdMessageElement extends ReactAdapterElement {
//   protected override render(hooks: RenderHooks): ReactElement | null {
//     const [messageApi, contextHolder] = message.useMessage();
//     // 挂载到window对象，供java端调用，在组件卸载之后，这个函数也会被卸载

//     (window as any).messageInfo = function (text: any) {
//       messageApi.info(text);
//     };

//     (window as any).messageSuccess = function (text: any) {
//       messageApi.success(text);
//     };

//     (window as any).messageError = function (text: any) {
//       messageApi.error(text);
//     };

//     (window as any).messageWarning = function (text: any) {
//       messageApi.warning(text);
//     };

//     (window as any).messageLoading = function (text: any) {
//       messageApi.loading(text);
//     };

//     (window as any).messageOpen = function (obj: any) {
//       messageApi.open(obj);
//     };

//     return <div>{contextHolder}</div>;
//   }
// }
// customElements.define('antd-message', AntdMessageElement);



import { message } from 'antd';

(function (window) {
    // 确保命名空间存在
    window.vaadin = window.vaadin || {};
    window.vaadin.antd = window.vaadin.antd || {};
    // 挂载到全局命名空间
    if (!window.vaadin.antd.message) {
        window.vaadin.antd.message = {
            // open
            open: function (props) {
                message.open(props);
            },
        };
    }
})(window);