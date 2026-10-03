import { pick } from 'lodash-es';


export function pickMouseEventArgs(e) {
    const mouseEventArgs = pick(e, [
        'screenX',
        'screenY',
        'clientX',
        'clientY',
        'clickCount',
        'button',
        'ctrlKey',
        'shiftKey',
        'altKey',
        'metaKey',
        'buttons',
        'movementX',
        'movementY',
        'pageX',
        'pageY',
    ]);
    return mouseEventArgs;
}

export function pickKeyboardEventArgs(e) {
    const keyboardEventArgs = pick(e, [
        'altKey',
        'charCode',
        'ctrlKey',
        'code',
        'key',
        'keyCode',
        'locale',
        'location',
        'metaKey',
        'repeat',
        'shiftKey',
        'which'
    ]);
    return keyboardEventArgs;
}








