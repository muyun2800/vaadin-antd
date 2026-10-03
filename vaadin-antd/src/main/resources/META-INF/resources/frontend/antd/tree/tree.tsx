import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Tree } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdTreeElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [allowDrop, setAllowDrop] = hooks.useState<boolean>('allowDrop');
        const [autoExpandParent, setAutoExpandParent] = hooks.useState<boolean>('autoExpandParent');
        const [blockNode, setBlockNode] = hooks.useState<boolean>('blockNode');
        const [checkable, setCheckable] = hooks.useState<boolean>('checkable');
        const [checkedKeys, setCheckedKeys] = hooks.useState<string[]>('checkedKeys');
        const [checkStrictly, setCheckStrictly] = hooks.useState<boolean>('checkStrictly');
        const [defaultCheckedKeys, setDefaultCheckedKeys] = hooks.useState<string[]>('defaultCheckedKeys');
        const [defaultExpandAll, setDefaultExpandAll] = hooks.useState<boolean>('defaultExpandAll');
        const [defaultExpandedKeys, setDefaultExpandedKeys] = hooks.useState<any>('defaultExpandedKeys');
        const [defaultExpandParent, setDefaultExpandParent] = hooks.useState<boolean>('defaultExpandParent');
        const [defaultSelectedKeys, setDefaultSelectedKeys] = hooks.useState<any>('defaultSelectedKeys');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [draggable, setDraggable] = hooks.useState<boolean>('draggable');
        const [expandedKeys, setExpandedKeys] = hooks.useState<string[]>('expandedKeys');
        const [fieldNames, setFieldNames] = hooks.useState<string>('fieldNames');
        const [filterTreeNode, setFilterTreeNode] = hooks.useState<string>('filterTreeNode');
        const [height, setHeight] = hooks.useState<number>('height');
        const [loadData, setLoadData] = hooks.useState<string>('loadData');
        const [loadedKeys, setLoadedKeys] = hooks.useState<string[]>('loadedKeys');
        const [multiple, setMultiple] = hooks.useState<boolean>('multiple');
        const [rootStyle, setRootStyle] = hooks.useState<React.CSSProperties>('rootStyle');
        const [selectable, setSelectable] = hooks.useState<boolean>('selectable');
        const [selectedKeys, setSelectedKeys] = hooks.useState<string[]>('selectedKeys');
        const [showIcon, setShowIcon] = hooks.useState<boolean>('showIcon');
        const [showLine, setShowLine] = hooks.useState<boolean>('showLine');
        const [titleRender, setTitleRender] = hooks.useState<string>('titleRender');
        const [treeData, setTreeData] = hooks.useState<any>('treeData');
        const [virtual, setVirtual] = hooks.useState<boolean>('virtual');

        //console.log('treeData:', treeData);

        // icon
        const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
        const icon = hasIcon == true ? hooks.useContent('iconWrapper') : null;
        // switcherIcon
        const [hasSwitcherIcon, setHasSwitcherIcon] = hooks.useState<boolean>('hasSwitcherIcon');
        const switcherIcon = hasSwitcherIcon == true ? hooks.useContent('switcherIconWrapper') : null;
        // switcherLoadingIcon
        const [hasSwitcherLoadingIcon, setHasSwitcherLoadingIcon] = hooks.useState<boolean>('hasSwitcherLoadingIcon');
        const switcherLoadingIcon = hasSwitcherLoadingIcon == true ? hooks.useContent('switcherLoadingIconWrapper') : null;

        // event
        const fireCheckEvent = hooks.useCustomEvent<any>('treeCheck');
        const onCheck = (checked: any) => {
            //console.log("checked:", checked)
            fireCheckEvent({ checkedKeys: checked });
            setCheckedKeys(checked);
        };
        const fireDragEndEvent = hooks.useCustomEvent<any>('treeDragEnd');
        const onDragEnd = (e: any) => {
            fireDragEndEvent({});
        };
        const fireDragEnterEvent = hooks.useCustomEvent<any>('treeDragEnter');
        const onDragEnter = (e: any) => {
            fireDragEnterEvent({});
        };
        const fireDragLeaveEvent = hooks.useCustomEvent<any>('treeDragLeave');
        const onDragLeave = (e: any) => {
            fireDragLeaveEvent({});
        };
        const fireDragOverEvent = hooks.useCustomEvent<any>('treeDragOver');
        const onDragOver = (e: any) => {
            fireDragOverEvent({});
        };
        const fireDragStartEvent = hooks.useCustomEvent<any>('treeDragStart');
        const onDragStart = (e: any) => {
            fireDragStartEvent({});
        };
        const fireDropEvent = hooks.useCustomEvent<any>('treeDrop');
        const onDrop = (e: any) => {
            fireDropEvent({});
        };
        const fireExpandEvent = hooks.useCustomEvent<any>('treeExpand');
        const onExpand = (expandedKeys: any) => {
            fireExpandEvent({ expandedKeys });
            setExpandedKeys(expandedKeys);
        };
        const fireLoadEvent = hooks.useCustomEvent<any>('treeLoad');
        const onLoad = (e: any) => {
            fireLoadEvent({});
        };
        const fireRightClickEvent = hooks.useCustomEvent<any>('treeRightClick');
        const onRightClick = (e: any) => {
            fireRightClickEvent({});
        };
        const fireSelectEvent = hooks.useCustomEvent<any>('treeSelect');
        const onSelect = (selectedKeys: any) => {
            fireSelectEvent({ selectedKeys: selectedKeys });
            setSelectedKeys(selectedKeys);
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Tree
        className={reactClassName}
        style={reactStyle}
        // allowDrop={allowDrop}
        // autoExpandParent={autoExpandParent}
        // blockNode={blockNode}
        checkable={checkable}
        checkedKeys={checkedKeys}
        checkStrictly={checkStrictly}
        defaultCheckedKeys={defaultCheckedKeys}
        defaultExpandAll={defaultExpandAll}
        defaultExpandedKeys={defaultExpandedKeys}
        defaultExpandParent={defaultExpandParent}
        defaultSelectedKeys={defaultSelectedKeys}
        // disabled={disabled}
        // draggable={draggable}
        // expandedKeys={expandedKeys}
        // fieldNames={fieldNames}
        // filterTreeNode={filterTreeNode}
        // height={height}
        // loadData={loadData}
        // loadedKeys={loadedKeys}
        // multiple={multiple}
        // rootStyle={rootStyle}
        // selectable={selectable}
        selectedKeys={selectedKeys}
        // showIcon={showIcon}
        // showLine={showLine}
        // titleRender={titleRender}
        treeData={treeData}
        // virtual={virtual}
        // // reactNode
        // icon={icon}
        // switcherIcon={switcherIcon}
        // switcherLoadingIcon={switcherLoadingIcon}
        // // event

        // onDragEnd={onDragEnd}
        // onDragEnter={onDragEnter}
        // onDragLeave={onDragLeave}
        // onDragOver={onDragOver}
        // onDragStart={onDragStart}
        // onDrop={onDrop}
        onExpand={onExpand}
        // onLoad={onLoad}
        // onRightClick={onRightClick}
        onSelect={onSelect}
        onCheck={onCheck}></Tree>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-tree', AntdTreeElement);
