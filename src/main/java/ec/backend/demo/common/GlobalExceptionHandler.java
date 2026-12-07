package ec.backend.demo.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 */
@Slf4j // 开启日志打印，方便排错
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 1. 拦截自定义的业务异常（比如密码错误、用户不存在、余额不足等）
     */
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        log.warn("业务异常: {}", e.getMessage());
        // 直接使用你写好的 Result.fail 返回
        return Result.fail(e.getCode(), e.getMessage());
    }

    /**
     * 2. 拦截 @Valid 参数校验失败异常（比如注册时密码长度不够）
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidException(MethodArgumentNotValidException e) {
        // 获取第一个校验失败的提示信息
        FieldError fieldError = e.getBindingResult().getFieldError();
        String msg = fieldError != null ? fieldError.getDefaultMessage() : "参数校验失败";
        log.warn("参数校验异常: {}", msg);
        return Result.fail(400, msg);
    }

    /**
     * 3. 兜底拦截：拦截所有未预料到的 Exception（比如空指针、除零错误）
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        // 系统级异常，必须打印完整堆栈，方便查 Bug
        log.error("系统内部异常: ", e);
        return Result.fail(500, "服务器开小差了，请稍后再试");
    }
}