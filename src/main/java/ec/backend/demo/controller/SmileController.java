package ec.backend.demo.controller;

import ec.backend.demo.service.SmileService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * 笑脸表情生成控制器
 */
@RestController
@RequestMapping("/api/smile")
@RequiredArgsConstructor
public class SmileController {

    @Autowired
    private SmileService smileService;

    /**
     * 生成并返回笑脸表情JPG图片
     * 直接在浏览器显示图片
     */
    @GetMapping
    public void getSmile(HttpServletResponse response) throws IOException {
        byte[] imageBytes = smileService.generateSmileJpg();
        response.setContentType("image/jpeg");
        response.setContentLength(imageBytes.length);
        response.getOutputStream().write(imageBytes);
    }
}