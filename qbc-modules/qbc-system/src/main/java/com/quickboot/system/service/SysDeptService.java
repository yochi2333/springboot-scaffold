package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.system.dto.SysDeptCreateDTO;
import com.quickboot.system.dto.SysDeptQueryDTO;
import com.quickboot.system.dto.SysDeptUpdateDTO;
import com.quickboot.system.entity.SysDept;
import com.quickboot.system.vo.SysDeptVO;

import java.util.List;

/**
 * 部门服务接口
 */
public interface SysDeptService extends IService<SysDept> {

    /** 创建部门 */
    Long createDept(SysDeptCreateDTO dto);

    /** 更新部门 */
    void updateDept(SysDeptUpdateDTO dto);

    /** 删除部门 */
    void deleteDept(Long id);

    /** 查询部门详情 */
    SysDeptVO getDeptById(Long id);

    /** 查询部门列表 */
    List<SysDeptVO> listDepts(SysDeptQueryDTO dto);

    /** 获取部门树 */
    List<SysDeptVO> getDeptTree();
}
