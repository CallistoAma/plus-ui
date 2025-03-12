export default {
    title: {
        left: 'center',
        top: 0,
        textStyle: {
            fontSize: '100%',
            color: '#000',
        },
    },
    tooltip: {
        show: true,
        trigger: 'item',
        triggerOn: 'mousemove|click',
        formatter: function (params) {
            const {
                dataType,
                data
            } = params
            if (dataType === 'node') {
                return `${params.marker}
          ${data.name} :
          ${data.value}`
            } else if (dataType === 'edge') {
                return `${data.source} -
          ${data.value} -
          ${data.target}`
            }
        },
    },
    series: {
        type: 'graph',
        layout: 'force',
        focusNodeAdjacency: true,
        roam: true,
        left: 'center',
        draggable: true,
        lineStyle: {
            opacity: 0.9,
            curveness: 0.3,
            width: 1,
            color: '#dedede',
        },
        zoom: 1,
        legendHoverLink: true,
        hoverAnimation: true,
        label: {
            normal: {
                show: true,
                position: 'top',
            },
        },
        edgeSymbolSize: [4, 12],
        edgeLabel: {
            normal: {
                textStyle: {
                    fontSize: '100%',
                },
            },
        },
        emphasis: {
            lineStyle: {
                color: '#000',
            },
        },
        force: {
            repulsion: 400,
            gravity: 0.1,
            edgeLength: 150,
        },
        itemStyle: {
            normal: {
                borderColor: '#fff',
                borderWidth: 1,
                color: function (params) {
                    const colors = [
                        '#fda67e',
                        '#81cacc',
                        '#cca8ba',
                        '#88cc81',
                        '#82a0c5',
                        '#fddb7e',
                        '#735ba1',
                        '#bda29a',
                        '#6e7074',
                        '#546570',
                    ];
                    return colors[Math.floor(Math.random() * 10) + 1]
                },
            },
        },
    },
}
