package ec.backend.demo.service;

import com.alibaba.excel.EasyExcel;
import ec.backend.demo.mapper.UserMapper;
import ec.backend.demo.vo.UserExportVO;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

@Service
public class ExcelService {

    @Autowired
    private UserMapper userMapper;

    public void exportDepartmentStaff(HttpServletResponse response, String deptName) throws IOException {
        // 1. 设置响应头：告诉浏览器这是一个 Excel 文件，并且给它起个中文名字
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        // 这里必须用 URLEncoder 编码，否则中文文件名在浏览器会乱码
        String fileName = null;

        fileName = URLEncoder.encode("员工数据报表", "UTF-8").replaceAll("\\+", "%20");

        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        // 3. 用 EasyExcel 写数据
        EasyExcel.write(response.getOutputStream(), UserExportVO.class)
                .sheet("员工名单")
                .doWrite(userMapper.selectExportList(deptName));
    }
}
