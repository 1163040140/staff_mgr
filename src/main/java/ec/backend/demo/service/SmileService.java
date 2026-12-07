package ec.backend.demo.service;

import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * 笑脸表情生成服务
 */
@Service
public class SmileService {

    /**
     * 生成笑脸表情的JPG图片字节数组
     * @return 图片字节数组
     * @throws IOException
     */
    public byte[] generateSmileJpg() throws IOException {
        // 图片尺寸
        int width = 200;
        int height = 200;

        // 创建BufferedImage
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        // 获取画笔
        Graphics2D g = image.createGraphics();

        try {
            // 设置背景色（黄色）
            g.setColor(Color.YELLOW);
            g.fillRect(0, 0, width, height);

            // 绘制外圈（黑色边框）
            g.setColor(Color.BLACK);
            g.drawOval(20, 20, 160, 160);

            // 绘制两个眼睛
            g.setColor(Color.BLACK);
            g.fillOval(70, 80, 20, 20);  // 左眼
            g.fillOval(130, 80, 20, 20); // 右眼

            // 绘制微笑的弧形
            g.setColor(Color.BLACK);
            Arc2D.Double smile = new Arc2D.Double(
                    80, 120, 80, 50, 200, 140, Arc2D.PIE);
            g.draw(smile);

        } finally {
            g.dispose();
        }

        // 输出为JPG格式到字节数组
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "jpg", baos);
        return baos.toByteArray();
    }
}