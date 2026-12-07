package ec.backend.demo.converter;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;


/**
 * 员工状态转换器 (0-禁用, 1-启用)
 */
public class StatusConverter implements Converter<Integer> {

    // 1. 导出时：Java的 Integer 转 Excel的 String
    @Override
    public WriteCellData<?> convertToExcelData(Integer value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        if (value == null) {
            return new WriteCellData<>("");
        }
        // 如果是 1，写入“启用”；否则写入“禁用”
        String statusStr = value == 1 ? "启用" : "禁用";
        return new WriteCellData<>(statusStr);
    }

    // 2. 导入时：Excel的 String 转 Java的 Integer
    @Override
    public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        // 如果 Excel 里写的是“启用”，返回 1
        if ("启用".equals(cellData.getStringValue())) {
            return 1;
        }
        // 否则返回 0（也可以在这里抛异常拦截非法数据）
        return 0;
    }

    // 3. 告诉 EasyExcel，我们接收的 Java 类型是 Integer
    @Override
    public Class<Integer> supportJavaTypeKey() {
        return Integer.class;
    }

    // 4. 告诉 EasyExcel，Excel 里的数据类型是 String
    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
        return CellDataTypeEnum.STRING;
    }
}
