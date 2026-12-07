package ec.backend.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import ec.backend.demo.entity.SysOperationLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 操作日志表 Mapper
 * </p>
 */
@Mapper
public interface SysOperationLogMapper extends BaseMapper<SysOperationLog> {
}