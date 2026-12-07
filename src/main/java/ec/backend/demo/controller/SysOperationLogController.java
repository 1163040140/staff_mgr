//package ec.backend.demo.controller;
//
//import ec.backend.demo.common.Result;
//import ec.backend.demo.dto.OperationLogQueryDto;
//import ec.backend.demo.entity.SysOperationLog;
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import ec.backend.demo.mapper.SysOperationLogMapper;
//import ec.backend.demo.service.SysOperationLogService;
//import lombok.RequiredArgsConstructor;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
///**
// * <p>
// * 操作日志表 前端控制器
// * </p>
// */
//@RestController
//@RequestMapping("/api/operation-log")
//@RequiredArgsConstructor
//public class SysOperationLogController {
//
//    private final SysOperationLogMapper operationLogMapper;
//
//    /**
//     * 分页查询操作日志
//     */
//    @GetMapping("/page")
//    public Result<Page<SysOperationLog>> page(
//            @ModelAttribute OperationLogQueryDto query) {
//
//        Page<SysOperationLog> page = new Page<>(query.getPageNum(), query.getPageSize());
//
//        LambdaQueryWrapper<SysOperationLog> wrapper = new LambdaQueryWrapper<>();
//
//        if (query.getUserId() != null) {
//            wrapper.eq(SysOperationLog::getUserId, query.getUserId());
//        }
//        if (StringUtils.isNotBlank(query.getAction())) {
//            wrapper.eq(SysOperationLog::getAction, query.getAction());
//        }
//
//        Page<SysOperationLog> result = operationLogMapper.page(page, wrapper);
//        return Result.ok(result);
//    }
//
//    /**
//     * 查询所有操作日志
//     */
//    @GetMapping("/list")
//    public Result<List<SysOperationLog>> list(@RequestParam(required = false) Long userId) {
//        LambdaQueryWrapper<SysOperationLog> wrapper = new LambdaQueryWrapper<>();
//        if (userId != null) {
//            wrapper.eq(SysOperationLog::getUserId, userId);
//        }
//        List<SysOperationLog> list = operationLogMapper.list(wrapper);
//        return Result.ok(list);
//    }
//
//    /**
//     * 根据ID查询操作日志
//     */
//    @GetMapping("/{id}")
//    public Result<SysOperationLog> getById(@PathVariable Long id) {
//        SysOperationLog log = operationLogMapper.getById(id);
//        if (log == null) {
//            return Result.fail(404, "操作日志不存在");
//        }
//        return Result.ok(log);
//    }
//
//    /**
//     * 新增操作日志
//     */
//    @PostMapping("/create")
//    public Result<String> create(@RequestBody SysOperationLog operationLog) {
//        boolean saved = operationLogMapper.save(operationLog);
//        if (saved) {
//            return Result.ok("新增成功");
//        }
//        return Result.fail("新增失败");
//    }
//
//    /**
//     * 更新操作日志
//     */
//    @PostMapping("/update")
//    public Result<String> update(@RequestBody SysOperationLog operationLog) {
//        SysOperationLog existing = operationLogMapper.getById(operationLog.getId());
//        if (existing == null) {
//            return Result.fail(404, "操作日志不存在");
//        }
//        boolean updated = operationLogMapper.updateById(operationLog);
//        if (updated) {
//            return Result.ok("更新成功");
//        }
//        return Result.fail("更新失败");
//    }
//
//    /**
//     * 删除操作日志（硬删除）
//     */
//    @PostMapping("/delete/{id}")
//    public Result<String> delete(@PathVariable Long id) {
//        SysOperationLog existing = operationLogMapper.getById(id);
//        if (existing == null) {
//            return Result.fail(404, "操作日志不存在");
//        }
//        boolean removed = operationLogMapper.removeById(id);
//        if (removed) {
//            return Result.ok("删除成功");
//        }
//        return Result.fail("删除失败");
//    }
//}