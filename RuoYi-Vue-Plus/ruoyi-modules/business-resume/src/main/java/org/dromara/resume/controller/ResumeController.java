package org.dromara.resume.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.resume.dto.ListResumeDto;
import org.dromara.resume.dto.ResumeDTO;
import org.dromara.resume.service.IResumeService;
import org.dromara.resume.vo.ResumeVo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 个人简历
 * @author Xing
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/resume")
public class ResumeController {

    private final IResumeService resumeService;

    /**
     * 新增简历
     * @param
     * @return
     */
    @PostMapping("/save")
    public R save(@Validated(AddGroup.class) @RequestBody ResumeDTO resumeDTO) {
        resumeService.save(resumeDTO);
        return R.ok();
    }

    /**
     * 更新简历
     * @param resumeDTO
     * @return
     */
    @PutMapping("/update")
    public R update(@Validated(EditGroup.class) @RequestBody ResumeDTO resumeDTO) {
        resumeService.update(resumeDTO);
        return R.ok();
    }

    /**
     * 根据id获取简历
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public R<ResumeVo> getResumeById(@PathVariable Long id) {
        return R.ok(resumeService.getResumeById(id));
    }

    /**
     * 根据用户id获取简历
     * @param userId
     * @return
     */
    @GetMapping("/user/{userId}")
    public R<ResumeVo> getResumeByUserId(@PathVariable Long userId) {
        return R.ok(resumeService.getResumeByUserId(userId));
    }

    /**
     * 获取简历列表
     * @param listResumeDto
     * @return
     */
    @PostMapping("/list")
    public R<IPage<ResumeVo>> listData(@Validated @RequestBody ListResumeDto listResumeDto, PageQuery pageQuery) {
        return R.ok(resumeService.listData(listResumeDto, pageQuery));
    }


}
