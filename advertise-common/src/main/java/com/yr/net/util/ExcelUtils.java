package com.yr.net.util;

import java.io.IOException;
import java.io.OutputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

/**
 * Demo class
 *
 * @author luyuejia
 * @date 2019-04-06
 */
public class ExcelUtils {

    /**
     * 导出表的列名
     */
    private static String[] rowName;

    /**
     * 构造方法，传入要导出的数据
     * @param rowName
     */
    public ExcelUtils(String[] rowName) {
        ExcelUtils.rowName = rowName;
    }

    public static void export(String title, OutputStream out) {
        try {
            //创建工作薄
            XSSFWorkbook workbook = new XSSFWorkbook();
            //创建表格
            Sheet sheet = workbook.createSheet(title);
            //设置默认宽度
            sheet.setDefaultColumnWidth(25);
            //创建样式
            XSSFCellStyle style = workbook.createCellStyle();
            //设置样式
            style.setFillForegroundColor(IndexedColors.GOLD.index);
            style.setFillPattern(CellStyle.SOLID_FOREGROUND);
            style.setBorderBottom(CellStyle.BORDER_THIN);
            style.setBorderLeft(CellStyle.BORDER_THIN);
            style.setBorderRight(CellStyle.BORDER_THIN);
            style.setBorderTop(CellStyle.BORDER_THIN);

            //水平居中
            style.setAlignment(CellStyle.ALIGN_CENTER_SELECTION);

            //生成字体
            XSSFFont font = workbook.createFont();
            font.setColor(IndexedColors.VIOLET.index);
            font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
            //应用字体
            style.setFont(font);

            //自动换行
            style.setWrapText(true);

            //设置字体
            XSSFFont titleFont = workbook.createFont();
            titleFont.setFontHeightInPoints((short) 15);

            //粗体
            titleFont.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
            Row row = sheet.createRow(0);
            for (int i = 0; i < rowName.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellStyle(style);
                XSSFRichTextString text = new XSSFRichTextString(rowName[i]);
                cell.setCellValue(text);
            }

            if (workbook != null) {
                try {
                    workbook.write(out);
                    out.flush();
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    if (out != null) {
                        out.close();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
