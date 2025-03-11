import { ref, reactive } from 'vue';
import { getAchCountMap } from '@/api/resume/achList/index';
import AchStandarList from '@/views/resume/resumeList/ach_user/achStandarList.vue';
import achAwardList from '@/views/resume/resumeList/ach_user/achAwardList.vue';
import achPaperList from '@/views/resume/resumeList/ach_user/achPaperList.vue';
import achPatentList from '@/views/resume/resumeList/ach_user/achPatentList.vue';
import achGuidelineList from '@/views/resume/resumeList/ach_user/achGuidelineList.vue';
import achBookList from '@/views/resume/resumeList/ach_user/achBookList.vue';

export default function () {
  // 个人成果tab默认选中值
  const editableTabsValue = ref('ach_paper_origin');
  // 个人成果tab集合
  const editableTabs = ref([
    {
      title: '论文',
      name: 'ach_paper_origin',
      commpent: achPaperList,
      count: 0
    },
    {
      title: '标准',
      name: 'ach_standard',
      commpent: AchStandarList,
      count: 0
    },
    {
      title: '专利',
      name: 'ach_patent',
      commpent: achPatentList,
      count: 0
    },
    {
      title: '获奖',
      name: 'ach_award',
      commpent: achAwardList,
      count: 0
    },
    {
      title: '指南',
      name: 'ach_guideline',
      commpent: achGuidelineList,
      count: 0
    },
    {
      title: '专著',
      name: 'ach_book_info',
      commpent: achBookList,
      count: 0
    }
  ]);
  // 初始化各类成果统计数
  const achCountMap = reactive({});
  const initAchCountMap = async (userId) => {
    const res = await getAchCountMap(userId);
    Object.assign(achCountMap, res.data);
    editableTabs.value.forEach((item) => {
      item.count = achCountMap[item.name];
    });
    console.log('initAchCountMap->', res, achCountMap);
  };

  return { editableTabs, editableTabsValue, initAchCountMap, achCountMap };
}
