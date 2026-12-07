package ec.backend.demo.common;

import lombok.Getter;

/**
 * 自定义业务异常
 */
@Getter
public class BusinessException extends RuntimeException {

    private final int code;

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    // 默认给一个 400 的状态码
    public BusinessException(String message) {
        super(message);
        this.code = 400;
    }
}