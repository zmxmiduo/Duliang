package com.metrics.analyzer;

import org.eclipse.jdt.core.dom.*;

public class ComplexityVisitor extends ASTVisitor {
    // 基础复杂度为 1（正常顺序执行的方法路径）
    private int complexity = 1;

    // 遇到 if 语句，复杂度 +1
    @Override
    public boolean visit(IfStatement node) {
        complexity++;
        return super.visit(node);
    }

    // 遇到 for 循环，复杂度 +1
    @Override
    public boolean visit(ForStatement node) {
        complexity++;
        return super.visit(node);
    }

    // 遇到增强型 for 循环 (for-each)，复杂度 +1
    @Override
    public boolean visit(EnhancedForStatement node) {
        complexity++;
        return super.visit(node);
    }

    // 遇到 while 循环，复杂度 +1
    @Override
    public boolean visit(WhileStatement node) {
        complexity++;
        return super.visit(node);
    }

    // 遇到 switch 里的 case 语句 (排除 default)，复杂度 +1
    @Override
    public boolean visit(SwitchCase node) {
        if (!node.isDefault()) {
            complexity++;
        }
        return super.visit(node);
    }

    // 遇到 catch 捕获异常，复杂度 +1
    @Override
    public boolean visit(CatchClause node) {
        complexity++;
        return super.visit(node);
    }

    // 遇到三元运算符 (如 a ? b : c)，复杂度 +1
    @Override
    public boolean visit(ConditionalExpression node) {
        complexity++;
        return super.visit(node);
    }

    public int getComplexity() {
        return complexity;
    }
}