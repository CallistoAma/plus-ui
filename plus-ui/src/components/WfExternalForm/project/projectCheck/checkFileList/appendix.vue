<template>
  <div class="p-2">
    <h3 class="title">附录： 研究者发起的临床研究范畴和分类</h3>
    <p>1. 按照资助情况、知识产权归属以及受试者损害赔偿责任分类：</p>
    <el-table :data="tableData" border style="width: 100%">
      <el-table-column prop="id" label="序号" width="100" align="center" />
      <el-table-column prop="support" label="资助（含经费、药品、器械、耗材等）" align="center" />
      <el-table-column prop="ascription" label="知识产权归属（含论文、成果、专利等）" align="center" />
      <el-table-column prop="compensation" label="赔偿责任（受试者的赔偿补偿等）" align="center" />
      <el-table-column prop="projectEstablishment" label="立项" align="center" />
    </el-table>
    <p>资助来源包括：药企、基金会、学会/协会（如中华医学会、中国抗癌协会、 吴阶平基金等）、私人捐赠等。如资助来源为本院或其他医院等，另行考虑。</p>
    <p>2. 按照研究设计类型分类：</p>
    <p class="text-section">
      <span class="title">2.1 干预性研究（Interventional study）：</span>
      是一种临床研究，旨在通过施加某种干预措施来评估其对人类健康或疾病的影响。这种研究通常涉及对受试者施加新的治疗方法、药物、医疗器械、手术程序或其他类型的干预措施，察以观其安全性和有效性。
    </p>
    <p class="text-section">
      <span class="title">2.2 观察性研究（Observational study）： </span>
      是一种研究方法，其核心在于研究人员在不干预或操纵变量的情况下，对自然环境中的现象进行观察和记录。这种方法广泛应用于社会科学、医学、流行病学等领域，旨在通过系统地收集数据来理解人类行为、社会互动以及健康状况等。
    </p>
    <p>3. 按照适应症范围分类：</p>
    <p class="text-section">3.1 适应症范围内： 研究用药品严格按说明书使用，不涉及改变说明书适应症、 剂量、给药途径、给药方式、时间。</p>
    <p class="text-section">
      3.2 增加适应症研究： 肿瘤专业开展此类研究应为肿瘤领域新适应症的探索性研究。如：增加新瘤种；增加新给药方案；增加早期或晚期用药；增加三/二/
      一线用药；增加单药或联合用药；增加儿童用药或成人用药。（可参考：CFDA 2012年颁布的《已上市抗肿瘤药物增加新适应症技术指导原则》）
    </p>
    <p style="color: blue">已经上市的抗肿瘤药物增加非肿瘤领域新适应症的申请，属于注册类研究！</p>
    <p>4. 按照研究风险分级：</p>
    <p>根据研究类型、研究对象参与该研究可能面临的安全性和除安全性外的其他权益的风险、研究成本损失相关风险等，将项目风险分为以下 4 级：</p>
    <p class="text-section">
      4.1 风险 1 级： 风险 1 级为最小风险。适用于不涉及研究对象随访的描述性研究或回顾性病例分析，如：
      病例报告、匿名化数据分析研究、既有的人的生物样本研究等。
    </p>
    <p class="text-section">
      4.2 风险 2 级：
      研究对象所面临的安全性风险不大于最小风险，但研究对象权益受损的风险增加，研究成本相应增加。适用于病例系列研究、横断面研究、病例对照研究、回顾性队列研究和非前瞻性队列研究设计的诊断试验等。
    </p>
    <p class="text-section">
      4.3 风险 3 级：
      研究对象所面临的安全性风险可能大于最小风险，研究对象权益受损的风险增加，研究成本明显增加。适用于部分观察性研究和风险较低的干预性研究：
    </p>
    <p class="text-section1">4.3.1 观察性研究若符合以下任意一条则应分类为风险 3 级：</p>
    <p style="text-indent: 6em">
      4.3.1.1 研究对象因参与观察性研究接受超出常规诊疗或疾病防控需要的额外检查、检验、诊断等措施，可能造成的风险超出最小风险的研究，如
      脑脊液抽取（腰穿）、心脏导管检查、动脉穿刺、经颅磁刺激、脑电图 （EEG）长时间监测等。
    </p>
    <p class="text-section2">4.3.1.4 前瞻性及双向性队列研究。</p>
    <p class="text-section2">4.3.1.3 前瞻性队列研究设计的诊断试验。</p>
    <p class="text-section2">4.3.1.4 研究对象为弱势人群的观察性研究。</p>
    <p class="text-section1">
      4.3.2 不大于最小风险的干预性临床研究，包括常规医疗干预措施的研究、非药物干预措施的研究以及已批准产品适应症范围内的干预性临床研究。
    </p>
    <p class="text-section2">
      4.3.2.1
      常规医疗干预措施研究，是指其研究风险与常规临床实践中预期的风险相当，如内窥镜检查、口服糖耐量试验、皮肤或肌肉活检、肠腔清洗、骨髓活检等研究。
    </p>
    <p class="text-section2">4.3.2.2 非药物干预措施的研究，包括但不限于生活方式的调整、教育和培训项目、减重、心理支持、环境改变等研究。</p>
    <p class="text-section2">
      4.3.2.3
      已获批准的产品在获批准的适用范围内或在符合诊疗规范的前提下开展的干预性临床研究或真实世界研究，如比较不同给药方式、探索最佳剂量和治疗方案、评估附加收益、进一步评估安全性或疗效等。
    </p>
    <p class="text-section">
      4.4 风险 4 级：
      研究对象安全性风险大于最小风险，研究对象权益受损的风险明显增加，研究成本明显增加的干预性临床研究。临床研究符合以下任意一条则应分类为风险 4 级：
    </p>
    <p class="text-section1">4.4.1 超适应症研究。</p>
    <p class="text-section1">4.4.2 超说明书用法、用量的研究。</p>
    <p class="text-section1">4.4.3 新技术应用的干预性临床研究，如新手术方式的临床试验。</p>
    <p class="text-section1">4.4.4 涉及生物治疗的研究，如：体细胞、干细胞、基因治疗、疫苗研究等。</p>
    <p class="text-section1">4.4.5 研究对象为弱势人群的干预性研究。 儿童、青少年、妇女和高龄患者（＞ 65 岁）为研究对象的研究；</p>
    <p class="text-section1">
      4.4.6
      符合《科技伦理审查办法（试行）》公开发布的《需要开展伦理审查复核的科技活动清单》的相关临床研究，如侵入式脑机接口用于神经、精神类疾病治疗的临床研究。
    </p>
    <!-- <div class="app-container">
      <iframe :src="iframeSrc" frameborder="0" style="width: 100%; height: 600px; border: none"></iframe>
    </div> -->
  </div>
</template>

<script setup lang="ts">
const tableData = [
  {
    id: '1',
    support: '无资助',
    ascription: '医院',
    compensation: '研究者',
    projectEstablishment: '可考虑'
  },
  {
    id: '2',
    support: '部分资助',
    ascription: '医院',
    compensation: '研究者',
    projectEstablishment: '可考虑'
  },
  {
    id: '3',
    support: '部分资助',
    ascription: '资助方',
    compensation: '研究者',
    projectEstablishment: '不考虑'
  },
  {
    id: '4',
    support: '部分资助',
    ascription: '资助方',
    compensation: '资助方',
    projectEstablishment: '可考虑'
  },
  {
    id: '5',
    support: '全额资助',
    ascription: '医院',
    compensation: '研究者',
    projectEstablishment: '可考虑'
  },
  {
    id: '6',
    support: '全额资助',
    ascription: '资助方',
    compensation: '研究者',
    projectEstablishment: '不考虑'
  },
  {
    id: '7',
    support: '全额资助',
    ascription: '资助方',
    compensation: '资助方',
    projectEstablishment: '可考虑'
  }
];
// 计算属性，根据路由参数计算iframe的src
const iframeSrc = computed(() => {
  if (urlParam) {
    return decodeURIComponent(urlParam);
  }
  return 'about:blank'; // 如果没有url参数，返回about:blank
});
const fileUrl = import.meta.env.VITE_APP_FILE_ONLINE;
const base64EncodedUrl = btoa('http://47.99.86.118:9000/kygl/2025/01/02/202cf599cf8d4ca789386f809b984d99.doc');
const urlParam = fileUrl + encodeURIComponent(base64EncodedUrl);
</script>

<style scoped>
.title {
  font-weight: bold;
}
.text-section {
  text-indent: 2em;
}
.text-section1 {
  text-indent: 4em;
}
.text-section2 {
  text-indent: 6em;
}
.note {
  color: blue;
}
</style>