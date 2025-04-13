<template>
  <div class="p-2">
    <el-row>
      <el-col :span="24">
        <el-card shadow="hover">
          <!-- 标签栏和按钮 -->
          <el-row>
            <el-col :span="4">
              <el-card>
                <div class="sticky-tabs">
                  <el-col>
                    <el-tabs v-model="activeTab" type="card" sticky tab-position="left">
                      <el-tab-pane label="个人基本信息" name="basicInfo"></el-tab-pane>
                      <el-tab-pane label="岗位信息" name="positionInfo"></el-tab-pane>
                      <el-tab-pane label="教育背景及工作情况" name="educationInfo"></el-tab-pane>
                      <el-tab-pane label="科研业绩" name="researchPerformance"></el-tab-pane>
                      <el-tab-pane label="社会服务情况" name="socialPerformance"></el-tab-pane>
                      <el-tab-pane label="自我评价" name="selfIntroduction"></el-tab-pane>
                      <el-tab-pane label="教学有关情况" name="teachingSituation"></el-tab-pane>
                      <el-tab-pane label="科研有关情况" name="researchSituation"></el-tab-pane>
                    </el-tabs>
                  </el-col>
                </div>
              </el-card>
            </el-col>

            <!-- 展示应聘人员信息 -->
            <el-col :span="20">
              <el-card style="margin-left: 20px">
                <div v-if="professorDetail">
                  <div v-if="activeTab==='basicInfo'">
                    <!-- 个人基本信息 -->
                    <b style="font-size: 18px">个人基本信息</b>
                    <div class="info_board">
                      <el-row :gutter="20" class="collapse-item">
                        <el-col :span="8">
                          <el-form-item label="姓名">
                            <el-input v-model="professorDetail.name" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="性别">
                            <el-select v-model="professorDetail.sex" :disabled="!isEditMode">
                              <el-option label="男" value="男"/>
                              <el-option label="女" value="女"/>
                            </el-select>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="国籍/地区" prop="region">
                            <RegionPicker
                              v-model="professorDetail.region"
                              required
                              placeholder="请选择省/市/区"
                              size="default"
                              style="width: 100%"
                              :disabled="!isEditMode"
                            />
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="出生日期">
                            <el-input v-model="professorDetail.birthDay" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="民族">
                            <el-input v-model="professorDetail.nationality" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="籍贯" prop="nativePlace">
                            <RegionPicker
                              v-model="professorDetail.nativePlace"
                              required
                              placeholder="请选择省/市/区"
                              size="default"
                              style="width: 100%"
                              :disabled="!isEditMode"
                            />
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="联系电话">
                            <el-input v-model="professorDetail.phone" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="电子邮箱">
                            <el-input v-model="professorDetail.email" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="证件类型">
                            <el-select v-model="professorDetail.licenseType" :disabled="!isEditMode">
                              <el-option label="身份证" value="身份证"/>
                              <el-option label="港澳台同胞证" value="港澳台同胞证"/>
                            </el-select>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="婚姻状况">
                            <el-select v-model="professorDetail.maritalStatus" :disabled="!isEditMode">
                              <el-option label="未婚" value="未婚"/>
                              <el-option label="已婚" value="已婚"/>
                              <el-option label="其他" value="其他"/>
                            </el-select>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="通讯地址">
                            <el-input v-model="professorDetail.contactAddress" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="内部人员">
                            <el-select v-model="professorDetail.insider" :disabled="!isEditMode">
                              <el-option label="是" value="是"/>
                              <el-option label="否" value="否"/>
                            </el-select>
                          </el-form-item>
                        </el-col>
                      </el-row>
                    </div>
                  </div>

                  <!-- 岗位信息 -->

                  <div v-if="activeTab==='positionInfo'">
                    <b style="font-size: 18px">岗位信息</b>
                    <div class="info_board">
                      <el-row :gutter="20" class="collapse-item">
                        <el-col :span="8">
                          <el-form-item label="聘任类型">
                            <el-select v-model="professorDetail.recruitType" :disabled="!isEditMode">
                              <el-option label="新聘" value="新聘"/>
                              <el-option label="高聘" value="高聘"/>
                            </el-select>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="聘任部门">
                            <el-select v-model="professorDetail.recruitDept" :disabled="!isEditMode">
                              <el-option label="皮肤科" value="皮肤科"/>
                              <el-option label="耳鼻咽喉科" value="耳鼻咽喉科"/>
                            </el-select>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="应聘学科">
                            <el-select v-model="professorDetail.subject" :disabled="!isEditMode">
                              <el-option label="临床医学" value="临床医学"/>
                              <el-option label="皮肤学" value="皮肤学"/>
                              <el-option label="其他" value="其他"/>
                            </el-select>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="应聘岗位">
                            <el-select v-model="professorDetail.position" :disabled="!isEditMode">
                              <el-option label="教授" value="教授"/>
                              <el-option label="副教授" value="副教授"/>
                              <el-option label="助理教授" value="助理教授"/>
                            </el-select>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="申请方式">
                            <el-input v-model="professorDetail.applyMethod" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="8">
                          <el-form-item label="研究方向或专业方向">
                            <el-input v-model="professorDetail.researchDirection" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                      </el-row>
                    </div>
                  </div>

                  <!-- 教育背景及工作情况 -->
                  <div v-if="activeTab==='educationInfo'">
                    <b style="font-size: 18px">教育背景及工作情况</b>
                    <el-card class="box-card">
                      <el-row :gutter="20" class="collapse-item">
                        <el-col :span="24">
                          <el-form-item label="教育背景（从本科/专科填起）：">
                            <el-input v-model="professorDetail.educationBackgroundWorkExperience1"
                                      :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="工作简历：">
                            <el-input v-model="professorDetail.educationBackgroundWorkExperience2"
                                      :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                      </el-row>
                    </el-card>
                  </div>

                  <!-- 科研业绩 -->
                  <div v-if="activeTab==='researchPerformance'">
                    <b style="font-size: 18px">科研业绩</b>
                    <div class="info_board">
                      <el-row :gutter="20" class="collapse-item">
                        <el-col :span="24">
                          <el-form-item label="主动对接国家或地方战略需求，承担科技攻关科研情况：">
                            <el-input v-model="professorDetail.researchPerformance1" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="阐述科研业绩中代表性成果的创新点和意义（不超过3项）：">
                            <el-input v-model="professorDetail.researchPerformance2" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                      </el-row>
                    </div>
                  </div>

                  <!-- 社会服务情况 -->
                  <div v-if="activeTab==='socialPerformance'">
                    <b style="font-size: 18px">社会服务情况</b>
                    <div class="info_board">
                      <el-row :gutter="20" class="collapse-item">
                        <el-col :span="24">
                          <el-form-item label="校内担任社会工作及服务工作情况：">
                            <el-input v-model="professorDetail.socialPerformance1" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="校外担任社会工作及服务工作情况：">
                            <el-input v-model="professorDetail.socialPerformance2" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="从事科技开发、成果推广、科技扶贫等情况及证明材料：">
                            <el-input v-model="professorDetail.socialPerformance3" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="重要学术组织任职及重要学术报告：">
                            <el-input v-model="professorDetail.socialPerformance4" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                      </el-row>
                    </div>
                  </div>

                  <!-- 自我评价 -->
                  <div v-if="activeTab==='selfIntroduction'">
                    <b style="font-size: 18px">自我评价</b>
                    <div class="info_board">
                      <el-row :gutter="20" class="collapse-item">
                        <el-col :span="24">
                          <el-form-item label="外语掌握情况：">
                            <el-input v-model="professorDetail.selfIntroduction1" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="个人思想政治表现、立德树人情况：">
                            <el-input v-model="professorDetail.selfIntroduction2" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="教学科研、社会服务和继续教育等情况：">
                            <el-input v-model="professorDetail.selfIntroduction3" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="教学科研（专任教师）/技术支撑（实验技术人员）等工作计划：">
                            <el-input v-model="professorDetail.selfIntroduction4" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="申报承诺：">
                            <el-input v-model="professorDetail.selfIntroduction5" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                      </el-row>
                    </div>
                  </div>

                  <!-- 教学有关情况 -->
                  <div v-if="activeTab==='teachingSituation'">
                    <b style="font-size: 18px">教学有关情况</b>
                    <div class="info_board">
                      <el-row :gutter="20" class="collapse-item">
                        <el-col :span="24">
                          <el-form-item label="教学情况：">
                            <el-input v-model="professorDetail.teachingSituation1" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="教学项目：">
                            <el-input v-model="professorDetail.teachingSituation2" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="教学奖项：">
                            <el-input v-model="professorDetail.teachingSituation3" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                      </el-row>
                    </div>
                  </div>

                  <!-- 科研有关情况 -->
                  <div v-if="activeTab==='researchSituation'">
                    <b style="font-size: 18px">科研有关情况</b>
                    <div class="info_board">
                      <el-row :gutter="20" class="collapse-item">
                        <el-col :span="24">
                          <el-form-item label="科研项目：">
                            <el-input v-model="professorDetail.researchSituation1" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="论文情况：">
                            <el-input v-model="professorDetail.researchSituation2" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="著作情况：">
                            <el-input v-model="professorDetail.researchSituation3" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="科研奖项：">
                            <el-input v-model="professorDetail.researchSituation4" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="科研项目到校经费：">
                            <el-input v-model="professorDetail.researchSituation5" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="咨询报告及采纳类成果：">
                            <el-input v-model="professorDetail.researchSituation6" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                        <el-col :span="24">
                          <el-form-item label="各类专利及软件著作权：">
                            <el-input v-model="professorDetail.researchSituation7" :disabled="!isEditMode"/>
                          </el-form-item>
                        </el-col>
                      </el-row>
                    </div>
                  </div>
                </div>
                <div style="display: flex; justify-content: center; gap: 5px; margin-top: 20px">
                  <el-button :loading="buttonLoading" type="primary" @click="handleEditOrSave">
                    {{ isEditMode ? '保存' : '修改' }}
                  </el-button>
                  <el-button @click="cancel">取 消</el-button>
                </div>
              </el-card>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="ProfessorDetail" lang="ts">
import { ref, onMounted } from 'vue';
import { getProfessorDetail, updateProfessorDetail } from '@/api/todolist/professorDetail';
import { ProfessorDetailVO } from '@/api/todolist/professorDetail/types';
import { ElMessage } from 'element-plus';
import { useRoute } from 'vue-router';
import RegionPicker from "@/components/RegionPicker/RegionPicker.vue";

const buttonLoading = ref(false);
const professorDetail = ref<ProfessorDetailVO | null>(null);
const loading = ref(true);
const isEditMode = ref(false); // 控制编辑模式的状态
const route = useRoute();
const activeTab = ref('basicInfo'); // 当前激活的标签
const activeCollapse = ref(['basicInfo']); // 当前展开的折叠面板

// 从路由参数中获取 id
const id = route.query.id as string;
const nationalityOptions = [
  "汉族", "蒙古族", "回族", "藏族", "维吾尔族", "苗族", "彝族", "壮族", "布依族", "朝鲜族",
  "满族", "侗族", "瑶族", "白族", "土家族", "哈尼族", "哈萨克族", "傣族", "黎族", "傈僳族",
  "佤族", "畲族", "高山族", "拉祜族", "水族", "东乡族", "纳西族", "景颇族", "柯尔克孜族", "土族",
  "达斡尔族", "仫佬族", "羌族", "布朗族", "撒拉族", "毛南族", "仡佬族", "锡伯族", "阿昌族", "普米族",
  "塔吉克族", "怒族", "乌孜别克族", "俄罗斯族", "鄂温克族", "德昂族", "保安族", "裕固族", "京族", "塔塔尔族",
  "独龙族", "鄂伦春族", "赫哲族", "门巴族", "珞巴族", "基诺族"
];

// 根据 id 获取详情数据
const fetchData = async () => {
  try {
    const res = await getProfessorDetail(id);
    professorDetail.value = res.data;
    if (professorDetail.value.birthDay) {
      professorDetail.value.birthDay = professorDetail.value.birthDay.slice(0,10);
    }
  } catch (error) {
    console.error('获取数据失败', error);
  } finally {
    loading.value = false;
  }
};

// 处理标签点击事件
const handleTabClick = (tab) => {
  activeCollapse.value = [tab.paneName]; // 展开对应的折叠面板
};

// 处理编辑或保存操作
const handleEditOrSave = async () => {
  if (isEditMode.value) {
    // 保存操作
    buttonLoading.value = true;
    try {
      await updateProfessorDetail(professorDetail.value);
      ElMessage.success('保存成功');
      isEditMode.value = false; // 退出编辑模式
    } catch (error) {
      console.error('保存失败', error);
      ElMessage.error('保存失败');
    } finally {
      buttonLoading.value = false;
    }
  } else {
    // 进入编辑模式
    isEditMode.value = true;
  }
};

// 取消操作
const cancel = () => {
  if (isEditMode.value) {
    // 如果是编辑模式，取消编辑并重新获取数据
    isEditMode.value = false;
    fetchData();
  } else {
    // 如果不是编辑模式，执行其他取消操作
    // 例如关闭对话框或返回上一页
  }
};

onMounted(() => {
  fetchData();
});
</script>

<style scoped>

.el-form-item {
  margin-bottom: 18px;
}

.collapse-item {
  padding: 20px;
  border-bottom: 1px solid #ebeef5;
}

.collapse-item:last-child {
  border-bottom: none;
}

.box-card {
  margin-bottom: 50px;
  margin-top: 20px;
}

.sticky-tabs{
  position: sticky;
}

.info_board{
  margin-top:25px;
}
</style>
