package ec.backend.demo.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.builder.ExcelWriterBuilder;
import ec.backend.demo.common.Result;
import ec.backend.demo.service.ExcelService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/excel")
@RequiredArgsConstructor
public class ExcelController {

    @Autowired
    private ExcelService excelService;

    @PostMapping("/exportDepartmentStaff")
    public void exportDepartmentStaff(HttpServletResponse response, String deptName) throws IOException {
        excelService.exportDepartmentStaff(response,deptName);
    }
}
