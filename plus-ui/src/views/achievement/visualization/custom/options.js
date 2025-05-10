export const corChartnumOptions =[
    {
      label:'100',
      value:100
    },
    {
      label:'50',
      value:50
    },
    {
      label:'30',
      value:30
    },
    {
      label:'20',
      value:20
    },
    {
      label:'10',
      value:10
    }
  ]
  
  export const burstStrengthOptions =[
    {
      label:'200',
      value:200
    },
    {
      label:'180',
      value:180
    },
    {
      label:'160',
      value:160
    },
    {
      label:'150',
      value:150
    },
    {
      label:'100',
      value:100
    },
    {
      label:'50',
      value:50
    },
    {
      label:'全部',
      value:'all'
    }
  ]
  
  export const burstStrengthOptions2 =[
    {
      label:'50',
      value:50
    },
    {
      label:'30',
      value:30
    },
    {
      label:'25',
      value:25
    },
    {
      label:'20',
      value:20
    },
    {
      label:'10',
      value:10
    },
    {
      label:'5',
      value:5
    },
    {
      label:'全部',
      value:'all'
    }
  ]
  
  export const orderOptions = [
    {
      label: '倒序',
      value: -1
    },
    {
      label: '正序',
      value: 1
    }
  ]
  export const displayOptions = [
    {
      label: '垂直',
      value: 'vertical',
      icon: 'md-stats'
    },
    {
      label: '水平',
      value: 'horizontal',
      icon: 'md-list'
    }
  ]

  export const yearDisplayOptions = [
    {
      label:'年份递增',
      value:'increase'
    },
    {
      label:'年份随机',
      value:'random'
    }
  ]

  export const mapOrBarOptions = [
    {
      label:'地图',
      value:'MapChart'
    },
    {
      label:'条状图',
      value:'BarChart'
    }
  ]

  export const yLabelOptions = [
    {
      label: '爆发强度',
      value: 'BurstStrength'
    },
    {
      label: '总数',
      value: 'totalNum'
    }
  ]

  export const layoutOptions=[
    {
      label:'力导向布局',
      value:0,
    },
    {
      label:'随机布局',
      value:1
    },
    {
      label:'grid布局',
      value:2
    },
    {
      label:'圈布局',
      value:3
    },
    {
      label:'水平线布局',
      value:4
    }
  ]

  export const shortcuts = [
    {
      text: 'This Year',
      value: [new Date(), new Date()],
    },
    {
      text: 'Last 10 years',
      value: () => {
        const end = new Date()
        const start = new Date(
          new Date().setFullYear(new Date().getFullYear() - 10)
        )
        return [start, end]
      },
    },
    {
      text: 'Next 50 years',
      value: () => {
        const start = new Date()
        const end = new Date(
          new Date().setFullYear(new Date().getFullYear() + 50)
        )
        return [start, end]
      },
    },
  ]