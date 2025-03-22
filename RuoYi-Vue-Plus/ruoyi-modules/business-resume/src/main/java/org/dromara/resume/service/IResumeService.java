package org.dromara.resume.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.resume.domain.ResumePo;
import org.dromara.resume.dto.ListResumeDto;
import org.dromara.resume.dto.ResumeDTO;
import org.dromara.resume.vo.ResumeVo;

import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
public interface IResumeService extends IService<ResumePo> {

    /**
     * 新增简历
     * @param resumeDTO
     */
    void save(ResumeDTO resumeDTO);

    /**
     * 更新简历
     * @param resumeDTO
     */
    void update(ResumeDTO resumeDTO);

    /**
     * 获取简历
     * @param id
     * @return
     */
    ResumeVo getResumeById(Long id);

    /**
     * 获取简历
     * @param userId
     * @return
     */
    ResumeVo getResumeByUserId(Long userId);

    /**
     * 获取简历列表
     * @param listResumeDto
     * @param pageQuery
     * @return
     */
    IPage<ResumeVo> listData(ListResumeDto listResumeDto, PageQuery pageQuery);

    /**
     * 获取电子签名
     * @param userIdList
     * @return K-用户id V-电子签名文件url
     */
    Map<Long, String> listSignature(List<Long> userIdList);

    /**
     * 获取GCP证书
     * @param userIdList
     * @return
     */
    Map<Long, Long> listGcp(List<Long> userIdList);
}
