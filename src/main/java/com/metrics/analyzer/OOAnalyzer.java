package com.metrics.analyzer;

import com.metrics.model.MetricResult;
import org.eclipse.jdt.core.dom.CompilationUnit;
import org.eclipse.jdt.core.dom.MethodDeclaration;
import org.eclipse.jdt.core.dom.TypeDeclaration;

public class OOAnalyzer {

    public static void analyze(CompilationUnit astRoot, MetricResult result) {
        // 遍历 AST 中的所有类型（通常一个文件就是一个 public class）
        for (Object typeObj : astRoot.types()) {
            if (typeObj instanceof TypeDeclaration) {
                TypeDeclaration type = (TypeDeclaration) typeObj;

                // 1. 计算 WMC (加权方法复杂度)
                int wmc = 0;
                MethodDeclaration[] methods = type.getMethods();
                for (MethodDeclaration method : methods) {
                    ComplexityVisitor visitor = new ComplexityVisitor();
                    method.accept(visitor);
                    wmc += visitor.getComplexity();
                }
                result.setWmc(wmc);

                // 2. 计算 DIT (继承树深度)
                // 默认所有 Java 类都继承自 Object (深度为 1)
                int dit = 1;
                // 如果代码中写了 "extends xxx"，我们在静态单文件分析时简略将其深度记为 2
                if (type.getSuperclassType() != null) {
                    dit = 2;
                }
                result.setDit(dit);

                System.out.println("OO 分析完成：类 [" + type.getName() + "] 的 WMC=" + wmc + ", DIT=" + dit);
            }
        }
    }
}