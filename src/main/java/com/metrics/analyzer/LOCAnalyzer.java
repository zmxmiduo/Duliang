package com.metrics.analyzer;

import com.metrics.model.MetricResult;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class LOCAnalyzer {

    /**
     * 计算代码行数，并将结果存入 MetricResult 对象中
     */
    public static void analyze(String sourceCode, MetricResult result) {
        int totalLines = 0;
        int blankLines = 0;
        int commentLines = 0;
        boolean inBlockComment = false; // 用于标记是否处于多行注释 /* ... */ 中

        try (BufferedReader reader = new BufferedReader(new StringReader(sourceCode))) {
            String line;
            while ((line = reader.readLine()) != null) {
                totalLines++;
                String trimmedLine = line.trim(); // 去除首尾空格

                // 1. 判断空行
                if (trimmedLine.isEmpty()) {
                    blankLines++;
                    continue;
                }

                // 2. 判断多行注释块的开始
                if (trimmedLine.startsWith("/*")) {
                    inBlockComment = true;
                }

                // 3. 处理多行注释内部
                if (inBlockComment) {
                    commentLines++;
                    // 如果这行包含 "*/"，说明多行注释结束
                    if (trimmedLine.endsWith("*/") || trimmedLine.contains("*/")) {
                        inBlockComment = false;
                    }
                    continue;
                }

                // 4. 判断单行注释
                if (trimmedLine.startsWith("//")) {
                    commentLines++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 计算有效代码行 = 总行数 - 空行 - 注释行
        int codeLines = totalLines - blankLines - commentLines;

        // 将结果保存到数据模型中
        result.setTotalLines(totalLines);
        result.setCodeLines(codeLines);

        System.out.println("LOC 分析完成：总行数=" + totalLines + ", 有效代码行=" + codeLines);
    }
}