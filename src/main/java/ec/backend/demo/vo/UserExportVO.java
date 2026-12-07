package ec.backend.demo.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import ec.backend.demo.converter.StatusConverter;
import lombok.Data;

@Data
public class UserExportVO {
    // 数组的第一个元素是外层表头，第二个是内层表头
    @ExcelProperty({"基本信息", "姓名"})
    private String realName;

    // 导出时，把手机号中间四位打码（可以在 get 方法里或者转换器里做）
    @ExcelProperty({"基本信息", "手机号"})
    private String phone;

    @ExcelProperty({"岗位信息", "部门名称"})
    private String deptName;

    // 状态 0/1 转成 "禁用"/"启用"（EasyExcel 支持自定义 Converter）
    @ExcelProperty(value = {"岗位信息", "状态"}, converter = StatusConverter.class)
    private Integer status;
}
