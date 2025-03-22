package org.dromara.achievement.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.DictJcrDto;
import org.dromara.achievement.domain.dto.PrRegistrationDto;
import org.dromara.achievement.domain.po.DictJcrPo;
import org.dromara.achievement.domain.po.PrRegistrationPo;
import org.dromara.achievement.domain.vo.PrRegistrationVo;
import org.dromara.achievement.service.IDictJCRService;
import org.dromara.achievement.service.IPrRegistrationService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.system.domain.bo.SysDeptBo;
import org.dromara.system.domain.vo.SysDeptVo;
import org.dromara.system.service.ISysDeptService;

import java.util.List;
import java.util.Map;

@Slf4j
public class PrRegistrationImportListener extends AnalysisEventListener<PrRegistrationVo> implements ExcelListener<PrRegistrationVo> {

    private final IPrRegistrationService prRegistrationService;
    private final ISysDeptService sysDeptService;

    private final Boolean isUpdateSupport;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public PrRegistrationImportListener(Boolean updateSupport) {
        this.prRegistrationService = SpringUtils.getBean(IPrRegistrationService.class);
        this.sysDeptService = SpringUtils.getBean(ISysDeptService.class);
        this.isUpdateSupport = updateSupport;
    }

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        // 校验表头逻辑（略）
    }

    @Override
    public void invoke(PrRegistrationVo data, AnalysisContext analysisContext) {
        PrRegistrationPo prRegistrationPo = prRegistrationService.getOne(new LambdaQueryWrapper<PrRegistrationPo>().eq(PrRegistrationPo::getProjectNumber, data.getProjectNumber()));
        try {
            if (prRegistrationPo == null) {
                    //取消部门认证 直接记录相关部门信息
//                SysDeptBo sysDeptBo = new SysDeptBo();
//                sysDeptBo.setDeptName(data.getDepartmentName());
//                List<SysDeptVo> sysDeptVos = sysDeptService.selectDeptList(sysDeptBo);
//                if (sysDeptVos.isEmpty()) {
//                    throw new ServiceException("部门不存在");
//                }
//                if(sysDeptVos.size() > 1) {
//                    throw new ServiceException("部门名称重复");
//                }
//                data.setDepartment(sysDeptVos.get(0).getDeptId());
                prRegistrationService.save(MapstructUtils.convert(data, PrRegistrationPo.class));
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、项目名称 ").append(data.getProjectName()).append(" 导入成功");
            } else {
                if (isUpdateSupport) {
                    data.setId(prRegistrationPo.getId());
                    prRegistrationService.updateById(MapstructUtils.convert(data, PrRegistrationPo.class));
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、项目名称 ").append(data.getProjectName()).append(" 更新成功");
                } else {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、项目名称 ").append(data.getProjectName()).append(" 已存在");
                }
            }
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、项目名称 " + data.getProjectName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<PrRegistrationVo> getExcelResult() {
        return new ExcelResult<>() {
            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new RuntimeException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<PrRegistrationVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }

}
