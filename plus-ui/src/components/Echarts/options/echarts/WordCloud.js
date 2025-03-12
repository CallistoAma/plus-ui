export default {
    backgroundColor: 'rgb(128, 128, 128)',
    title: {
        show: false,
        left: 'center',
        textStyle: {
            fontSize: '100%',
            color: '#000',
        },
    },
    tooltip: {},
    toolbox: {
        show: false,
        orient: 'horizontal',
        itemSize: 15,
        itemGap: 10,
        left: '80%',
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
    series: {
        type: 'wordCloud',
        width: '100%',
        height: '100%',
        gridSize: 15,
        sizeRange: [0, 60],
        rotationRange: [0, 20],
        textStyle: {
            normal: {
                color: function () {
                    return (
                        'rgb(' +
                        Math.round(Math.random() * 220) +
                        ', ' +
                        Math.round(Math.random() * 200) +
                        ', ' +
                        Math.round(Math.random() * 100) +
                        ')'
                    )
                },
            },
        },
    },
}