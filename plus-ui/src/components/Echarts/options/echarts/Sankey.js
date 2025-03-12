export default {
    title: {
        left: 'center',
        top: 0,
        textStyle: {
            fontSize: '120%',
            color: '#000',
        },
    },
    toolbox: {
        show: true,
        orient: 'horizontal',
        itemSize: '15',
        itemGap: 10,
        top: 20,
        feature: {
            saveAsImage: {
                show: true,
                title: 'save as image',
                type: 'png',
            },
            restore: {
                show: true,
                title: 'restore',
            },
            dataView: {
                show: true,
                title: 'data view',
                readOnly: false,
            },
            dataZoom: {
                show: true,
                title: {
                    zoom: 'data zoom',
                    back: 'data zoom restore',
                },
            },
        },
    },
    tooltip: {
        trigger: 'item',
        triggerOn: 'mousemove|click',
        textStyle: {
            fontSize: '100%',
        },
    },
    series: {
        type: 'sankey',
        layout: 'none',
        focusNodeAdjacency: 'allEdges',
        left: 'center',
        width: '80%',
    },
}