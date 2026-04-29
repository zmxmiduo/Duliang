package com.metrics.analyzer;

import org.eclipse.jdt.core.dom.AST;
import org.eclipse.jdt.core.dom.ASTParser;
import org.eclipse.jdt.core.dom.CompilationUnit;

import java.util.Map;
import org.eclipse.jdt.core.JavaCore;

public class ASTGenerator {
    /**
     * 将源代码字符串解析为 AST 树
     * @param sourceCode 源代码内容
     * @return CompilationUnit (AST的根节点)
     */
    public static CompilationUnit parse(String sourceCode) {
        // 1. 创建解析器，指定支持最新的 Java 规范
        ASTParser parser = ASTParser.newParser(AST.JLS17);

        // 2. 设置源代码
        parser.setSource(sourceCode.toCharArray());

        // 3. 设置解析类型为“编译单元”（即整个 .java 文件）
        parser.setKind(ASTParser.K_COMPILATION_UNIT);

        // 4. 配置环境（防止解析时出现版本不兼容）
        Map<String, String> options = JavaCore.getOptions();
        JavaCore.setComplianceOptions(JavaCore.VERSION_17, options);
        parser.setCompilerOptions(options);

        // 5. 执行解析并返回根节点
        return (CompilationUnit) parser.createAST(null);
    }
}