//
function fullScreenStatus() {
    return document.fullscreen
    || document.mozFullScreen
    || document.webkitIsFullScreen
    || false;
};

//
function cancelFullScreen() {
    if (document.exitFullscreen) {
        document.exitFullscreen();
    } else if (document.mozCancelFullScreen) {
        document.mozCancelFullScreen();
    } else if (document.webkitCancelFullScreen) {
        document.webkitCancelFullScreen();
    }
};

//
function requestFullScreen() {
    var elem = document.documentElement;
    if (elem.requestFullscreen) {
        elem.requestFullscreen();
    } else if (elem.mozRequestFullScreen) {
        elem.mozRequestFullScreen();
    } else if (elem.webkitRequestFullScreen) {
        elem.webkitRequestFullScreen(Element.ALLOW_KEYBOARD_INPUT);
    }
};


/**
 * 切换全屏
 */
function toggleFullScreen() {
    //console.debug(fullScreenStatus())
    if (!fullScreenStatus()) {
        requestFullScreen();
    } else {
        cancelFullScreen();
    }
};

export { toggleFullScreen }

