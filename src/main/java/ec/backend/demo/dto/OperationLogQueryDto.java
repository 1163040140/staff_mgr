package ec.backend.demo.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 操作日志查询参数
 */
@Data
public class OperationLogQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 操作用户ID */
    private Long userId;

    /** 操作动作 */
    private String action;

    /** 分页起始页 */
    private Integer pageNum = 1;

    /** 分页大小 */
    private Integer pageSize = 10;
}