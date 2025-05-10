<template>
  <el-form ref="handleFormRef" :model="handleForm" align-center label-width="180px" :rules="rules">
    <el-row>
      <el-col :span="12">
        <el-form-item label="作者单位" prop="unit">
          <el-input v-model="handleForm.unit" placeholder="单位" style="width: 100%" />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="系部中心" prop="departmentCenter">
          <el-input v-model="handleForm.departmentCenter" placeholder="系部中心" style="width: 100%"
          />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="论文名称" prop="paperTitle">
          <el-input v-model="handleForm.paperTitle" placeholder="论文名称" type="textarea" :rows="3"
                    style="width: 100%" />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="所有作者" prop="allAuthors">
          <el-input v-if="!isAdminHandle" v-model="handleForm.allAuthors" placeholder="所有作者" type="textarea" :rows="3" style="width: 100%"  disabled :value="allAuthorsFullNames"/>
          <el-input v-else v-model="handleForm.allAuthors" placeholder="所有作者" type="textarea" :rows="3" style="width: 100%" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="6">
        <el-form-item label="期刊类型" prop="journalType">
          <!--          <el-input v-model="handleForm.journalType" placeholder="期刊类型" style="width: 100%" />-->
          <el-select
            v-model="handleForm.journalType"
            placeholder="请选择期刊类型"
            clearable
          >
            <el-option
              v-for="option in journalTypeOptions"
              :key="option.dictCode"
              :label="option.dictLabel"
              :value="option.dictValue"
            />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="6">
        <el-form-item label="文献类型" prop="documentType">
          <el-input v-model="handleForm.documentType" placeholder="文献类型" style="width: 100%"
          />
        </el-form-item>
      </el-col>
      <el-col :span="6">
        <el-form-item label="JCR大类" prop="jcrCategory">
          <el-input v-model="handleForm.jcrCategory" placeholder="JCR大类" style="width: 100%" />
        </el-form-item>
      </el-col>
      <el-col :span="6">
        <el-form-item label="是否顶刊" prop="isTopJournal">
          <el-select v-model="handleForm.isTopJournal" placeholder="请选择" clearable>
            <el-option label="是" :value="true" />
            <el-option label="否" :value="false" />
          </el-select>
        </el-form-item>
      </el-col>
<!--    </el-row>-->

<!--    <el-row>-->

    </el-row>
    <el-row>
      <el-col :span="20">
        <el-form-item label="附件" prop="file">
          <fileUpload v-model="handleForm.file" />
        </el-form-item>
      </el-col>
    </el-row>
    <!-- 论文详情和修改表单中的企业合作字段 -->
    <el-row>
      <el-col :span="12">
        <el-form-item label="是否企业合作" prop="isEnterpriseCooperation">
          <el-select v-model="handleForm.isEnterpriseCooperation" placeholder="请选择" clearable>
            <el-option label="是" :value="true" />
            <el-option label="否" :value="false" />
          </el-select>
        </el-form-item>
      </el-col>
    </el-row>

    <el-row>
      <el-col :span="12">
        <el-form-item label="第一单位是否厦门大学" prop="isFirstUnitXmu">
          <el-select v-model="handleForm.isFirstUnitXmu" placeholder="请选择" clearable>
            <el-option label="是" :value="true" />
            <el-option label="否" :value="false" />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="我校唯一通讯单位" prop="isXmuOnlyCorrespondingUnit">
          <el-select v-model="handleForm.isXmuOnlyCorrespondingUnit" placeholder="请选择" clearable>
            <el-option label="是" :value="true" />
            <el-option label="否" :value="false" />
          </el-select>
        </el-form-item>
      </el-col>

    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="第一单位是否有厦门大学医学院" prop="isFirstUnitXmuMedical">
          <el-select v-model="handleForm.isFirstUnitXmuMedical" placeholder="请选择" clearable>
            <el-option label="是" :value="true" />
            <el-option label="否" :value="false" />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="境外合作" prop="isInternationalCollaboration">
          <el-select v-model="handleForm.isInternationalCollaboration" placeholder="请选择" clearable>
            <el-option label="是" :value="true" />
            <el-option label="否" :value="false"/>
          </el-select>
        </el-form-item>
      </el-col>
    </el-row>

    <el-row v-if="!isAdminHandle">
      <el-col :span="24">
        <div v-for="(author, index) in handleForm.authorList" :key="index" class="author-row">
          <el-row>
            <el-col :span="6">
              <el-form-item :label="'排序: ' + (index + 1)+'  姓名'">
                <el-input v-model="author.name" placeholder="姓名" />
              </el-form-item>
            </el-col>

            <el-col :span="6">
              <el-form-item label="系统用户" prop="sysUserId">
                <el-select v-model="author.sysUserId" placeholder="请选择系统用户" clearable  filterable>
                  <el-option
                    v-for="user in userOptions"
                    :key="user.userId"
                    :label="user.nickName"
                    :value="user.userId">
                    <template #default>
                      <div>
                        <span>{{ user.nickName }}</span>
                        <span v-if="user.employeeCode" style="margin-left: 10px; color: gray;">教工号：{{ user.employeeCode }}</span>
                        <span v-else-if="user.phonenumber" style="margin-left: 10px; color: gray;">手机号：{{ user.phonenumber }}</span>
                        <span v-else style="margin-left: 10px; color: gray;">暂无教工号、手机号</span>
                      </div>
                    </template>
                  </el-option>
                </el-select>
              </el-form-item>
            </el-col>

            <el-col :span="6">
              <el-form-item label="身份">
                <el-select v-model="author.identity" placeholder="选择身份" clearable multiple>
                  <el-option label="教师" value="教师" />
                  <el-option label="本科生" value="本科生" />
                  <el-option label="硕士" value="硕士" />
                  <el-option label="博士" value="博士" />
                  <el-option label="博士后" value="博士后" />
                </el-select>
              </el-form-item>
            </el-col>

            <el-col :span="6">
              <el-form-item label="作者类别">
                <el-select v-model="author.authorCategory" placeholder="选择类别" clearable multiple>
                  <el-option label="第一作者" value="第一作者" />
                  <el-option label="参与作者" value="参与作者" />
                  <el-option label="通讯作者" value="通讯作者" />
                </el-select>
              </el-form-item>
            </el-col>


          </el-row>

          <el-row>

            <el-col :span="6">
              <el-form-item label="作者第一单位是否为本单位">
                <el-select v-model="author.location" placeholder="请选择" clearable>
                  <el-option label="是" :value="1" />
                  <el-option label="否" :value="0" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="地址">
                <el-input v-model="author.address" placeholder="地址" type="textarea"/>
              </el-form-item>
            </el-col>

            <el-col :span="1">
              <el-form-item label="">
                <el-button @click="removeAuthor(index)" type="danger" icon="Delete" />
              </el-form-item>
            </el-col>

            <el-col :span="1">
              <el-form-item label="">
                <el-button @click="addAuthor" type="primary" icon="Plus"></el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </div>
      </el-col>
    </el-row>

    <el-row>
      <el-col :span="12">
        <el-form-item label="第一作者" prop="firstAuthors">
          <el-input v-if="!isAdminHandle" v-model="handleForm.firstAuthors" placeholder="第一作者"  disabled   :value="firstAuthorName"/>
          <el-input v-else v-model="handleForm.firstAuthors" placeholder="第一作者"/>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="第一作者单位" prop="firstAuthorsUnits">
          <el-input v-if="!isAdminHandle" v-model="handleForm.firstAuthorsUnits" placeholder="第一作者单位" disabled :value="firstAuthorUnit"/>
          <el-input v-else v-model="handleForm.firstAuthorsUnits" placeholder="第一作者单位"/>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="通讯作者" prop="correspondingAuthors">
          <el-input v-if="!isAdminHandle" v-model="handleForm.correspondingAuthors" placeholder="通讯作者" disabled :value="reprintAuthorName"/>
          <el-input v-else v-model="handleForm.correspondingAuthors" placeholder="通讯作者"/>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="通讯作者第一单位" prop="correspondingAuthorsUnits">
          <el-input v-if="!isAdminHandle" v-model="handleForm.correspondingAuthorsUnits" placeholder="通讯作者单位" disabled :value="reprintAuthorUnit"/>
          <el-input v-else v-model="handleForm.correspondingAuthorsUnits" placeholder="通讯作者单位"/>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="影响因子" prop="impactFactor">
          <el-input v-model="handleForm.impactFactor" placeholder="影响因子" />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="刊物名称" prop="journalName">
          <el-input v-model="handleForm.journalName" placeholder="刊物名称" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="年度" prop="publicationYear">
          <el-date-picker v-model="handleForm.publicationYear" type="year" placeholder="选择年份" value-format="YYYY"/>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="月份" prop="publicationMonth">
          <el-input v-model="handleForm.publicationMonth" placeholder="月份" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="卷" prop="volume">
          <el-input v-model="handleForm.volume" placeholder="卷" style="width: 100%" />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="期" prop="issue">
          <el-input v-model="handleForm.issue" placeholder="期" style="width: 100%" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="开始页码" prop="startPage">
          <el-input v-model="handleForm.startPage" placeholder="开始页码" style="width: 100%" />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="结束页码" prop="endPage">
          <el-input v-model="handleForm.endPage" placeholder="结束页码" style="width: 100%" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="WOS" prop="wos">
          <el-input v-model="handleForm.wos" placeholder="WOS" style="width: 100%" />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="ISSN" prop="issn">
          <el-input v-model="handleForm.issn" placeholder="ISSN" style="width: 100%" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-form-item label="DOI" prop="doi">
          <el-input v-model="handleForm.doi" placeholder="DOI" style="width: 100%" />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="handleForm.remarks" placeholder="备注" style="width: 100%" />
        </el-form-item>
      </el-col>
    </el-row>
  </el-form>
</template>
<script setup lang="ts" name="HandlePaperDataForm">
import { defineProps, onMounted, ref } from 'vue';
import { ElCol, ElForm, ElFormItem, ElRow } from 'element-plus';
const userOptions = ref<UserVO[]>([]);
const journalTypeOptions = ref([]);
import { PaperHandleDataVO } from '@/api/achievement/paper/type';
import { getDicts } from '@/api/system/dict/data';
import { UserVO } from '@/api/system/user/types';
import api from '@/api/system/user';
// 校验规则
const rules = ref({
  unit: [
    { required: true, message: '请输入作者单位', trigger: 'blur' }
    // { min: 2, max: 50, message: '长度在 2 到 50 个字符之间', trigger: 'blur' },
  ],
  departmentCenter: [
    { required: true, message: '请输入系部中心', trigger: 'blur' }
  ],
  paperTitle: [
    { required: true, message: '请输入论文名称', trigger: 'blur' }
    // { min: 5, max: 100, message: '长度在 5 到 100 个字符之间', trigger: 'blur' },
  ],
  // allAuthors: [
  //   { required: true, message: '请输入所有作者', trigger: 'blur' }
  //   // { min: 5, max: 200, message: '长度在 5 到 200 个字符之间', trigger: 'blur' },
  // ],
  // journalType: [
  //   { required: true, message: '请选择期刊类型', trigger: 'change' }
  // ],
  documentType: [
    { required: true, message: '请输入文献类型', trigger: 'blur' }
  ],
  jcrCategory: [
    { required: false, message: '请输入JCR大类', trigger: 'blur' }
  ],
  isTopJournal: [
    { required: true, message: '请选择是否为顶刊', trigger: 'change' }
  ],
  isXmuOnlyCorrespondingUnit: [
    { required: true, message: '请选择是否为我校唯一通讯单位', trigger: 'change' }
  ],
  isInternationalCollaboration: [
    { required: true, message: '请选择是否有境外合作', trigger: 'change' }
  ],
  // firstAuthors: [
  //   { required: true, message: '请输入第一作者', trigger: 'blur' }
  // ],
  // firstAuthorsUnits: [
  //   { required: true, message: '请输入第一作者单位', trigger: 'blur' }
  // ],
  // correspondingAuthors: [
  //   { required: true, message: '请输入通讯作者', trigger: 'blur' }
  // ],
  // correspondingAuthorsUnits: [
  //   { required: true, message: '请输入通讯作者单位', trigger: 'blur' }
  // ],
  impactFactor: [
    { required: false, message: '请输入影响因子', trigger: 'blur' },
    { pattern: /^[0-9]+(\.[0-9]{1,3})?$/, message: '请输入有效的数字（最多三位小数）', trigger: 'blur' }
  ],
  journalName: [
    { required: true, message: '请输入刊物名称', trigger: 'blur' }
  ],
  publicationYear: [
    { required: true, message: '请输入年度', trigger: 'blur' },
    { pattern: /^[0-9]{4}$/, message: '请输入有效的年份（四位数字）', trigger: 'blur' }
  ],
  publicationMonth: [
    { required: true, message: '请输入月份', trigger: 'blur' },
    { pattern: /^(0?[1-9]|1[0-2])$/, message: '请输入有效的月份（1-12）', trigger: 'blur' }
  ],
  volume: [
    { required: false, message: '请输入卷号', trigger: 'blur' }
  ],
  issue: [
    { required: false, message: '请输入期号', trigger: 'blur' }
  ],
  startPage: [
    { required: false, message: '请输入开始页码', trigger: 'blur' }
    // { pattern: /^[0-9]+$/, message: '页码只能是正整数', trigger: 'blur' },
  ],
  endPage: [
    { required: false, message: '请输入结束页码', trigger: 'blur' }
    // { pattern: /^[0-9]+$/, message: '页码只能是正整数', trigger: 'blur' },
  ],
  wos: [
    { required: false, message: '请输入WOS', trigger: 'blur' }
  ],
  issn: [
    { required: false, message: '请输入ISSN', trigger: 'blur' },
    { pattern: /^\d{4}-\d{3}[\dX]$/, message: '请输入有效的ISSN（如1234-567X）', trigger: 'blur' }
  ],
  doi: [
    { required: false, message: '请输入DOI', trigger: 'blur' },
    // { pattern: /^10.\d{4,9}\/[-._;()\/:A-Z0-9]+$/i, message: '请输入有效的DOI格式', trigger: 'blur' }
  ],
  remarks: [
    { required: false, message: '请输入备注', trigger: 'blur' },
    { max: 500, message: '备注内容不能超过500字符', trigger: 'blur' }
  ]
});
// 接收来自父组件的表单模型
const props = defineProps({
  handleForm: {
    type: Object as () => PaperHandleDataVO,
    required: true
  },
  isAdminHandle: {
    type: Boolean,
    default: false
  }
});

const authorList = ref([
  {
    index: 1,
    name: '',
    identity: '',
    address: '',
    location: '',
    authorCategory: ''
  }
]);
const initDictData = async () => {
  getDicts('journal_level').then(res => {
    journalTypeOptions.value = res.data;
  });
};
const getUserSelect = async () => {
  const res = await api.listUser();
  userOptions.value = res.rows;
};
const allAuthorsFullNames = computed(() => {
  return props.handleForm.authorList.map(author => author.name).join(';');
});

const firstAuthorName  =  computed(() => {
  //author.authorCategory 是数组 需要判断里面是否包含第一作者
  return props.handleForm.authorList.filter(author => author.authorCategory.includes('第一作者')).map(author => author.name).join(';');
});

const firstAuthorUnit = computed(() => {
  return props.handleForm.authorList.filter(author => author.authorCategory.includes('第一作者')).map(author => author.address).join(';');
});

const reprintAuthorName = computed(() => {
  return props.handleForm.authorList.filter(author => author.authorCategory.includes('通讯作者')).map(author => author.name).join(';');
});

const reprintAuthorUnit = computed(() => {
  return props.handleForm.authorList.filter(author => author.authorCategory.includes('通讯作者')).map(author => author.address).join(';');
});

const addAuthor = () => {
  props.handleForm.authorList.push({
    index: props.handleForm.authorList.length + 1,
    name: '',
    identity: '',
    address: '',
    location: '',
    authorCategory: ''});
};

// 删除某一行作者信息
const removeAuthor = (index) => {
  if (props.handleForm.authorList.length === 1) {
    ElMessage.warning('至少保留一行作者信息');
    return;
  }
  props.handleForm.authorList.splice(index, 1);
  // 更新排序
  props.handleForm.authorList.forEach((author, idx) => {
    author.index = idx + 1;
  });
};
onMounted(() => {
  initDictData();
  getUserSelect();
});
</script>
<style scoped lang="scss">

</style>
