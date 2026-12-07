package ec.backend.demo.service;

import ec.backend.demo.entity.SysOperationLog;
import ec.backend.demo.mapper.SysOperationLogMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 操作日志表 服务实现类
 * </p>
 */
@Service
public class SysOperationLogService extends ServiceImpl<SysOperationLogMapper,SysOperationLog>{

}