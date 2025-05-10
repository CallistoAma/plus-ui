import classicTheme from './classic.png';
import modernTheme from './modern.png';
import passionTheme from './passion.png';
import trendyTheme from './trendy.png';
import elegantTheme from './elegant.png';

// 定义五种配色方案
export const colorSchemes = {
    classic: ['#6a8eff', '#ff6e6e', '#ffcf62', '#17d4b8', '#a964fa', '#df63e4', '#39cef3', '#fe95c2', '#9ee37f'],
    modern: ['#0466c8', '#00b4d8', '#023e8a', '#90e0ef', '#0096c7', '#ade8f4', '#032174', '#48cae4', '#0077b6'],
    passion: ['#e4748a', '#dc2f02', '#6a040f', '#f48c06', '#d00000', '#faa307', '#440710', '#e85d04', '#9d0208'],
    trendy: ['#f72585', '#db1baf', '#8a08e0', '#680bd4', '#580dd0', '#450ec4', '#4364ff', '#4ad4ff', '#f72585'],
    elegant: ['#cbbfd5', '#99a8ba', '#becbd8', '#e5cccf', '#b1c5af', '#eacab2', '#f6d0db', '#f1ebe4', '#c3bbbb']
};

// export const colorThemeOptions = [
//     {
//         label:'经典',
//         value:'classic',
//         path:require('./colorThemes/classic.png')
//     },
//     {
//         label:'现代',
//         value:'modern',
//         path:require('./colorThemes/modern.png')
//     },
//     {
//         label:'热情',
//         value:'passion',
//         path:require('./colorThemes/passion.png')
//     },
//     {
//         label:'新潮',
//         value:'trendy',
//         path:require('./colorThemes/trendy.png')
//     },
//     {
//         label:'素雅',
//         value:'elegant',
//         path:require('./colorThemes/elegant.png')
//     },
// ]

export const colorThemeOptions = [
    {
        label: '经典',
        value: 'classic',
        path: classicTheme
    },
    {
        label: '现代',
        value: 'modern',
        path: modernTheme
    },
    {
        label: '热情',
        value: 'passion',
        path: passionTheme
    },
    {
        label: '新潮',
        value: 'trendy',
        path: trendyTheme
    },
    {
        label: '素雅',
        value: 'elegant',
        path: elegantTheme
    }
];
