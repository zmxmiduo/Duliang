package com.metrics.model;

public class MetricResult {
    private String fileName;
    private int totalLines;
    private int codeLines;
    private int complexity;

    // 新增：面向对象度量指标
    private int wmc;  // 类的加权方法复杂度
    private int dit;  // 继承树深度

    public MetricResult(String fileName) {
        this.fileName = fileName;
    }

    // --- 下面是所有的 Getter 和 Setter ---
    public int getTotalLines() { return totalLines; }
    public void setTotalLines(int totalLines) { this.totalLines = totalLines; }
    public int getCodeLines() { return codeLines; }
    public void setCodeLines(int codeLines) { this.codeLines = codeLines; }
    public int getComplexity() { return complexity; }
    public void setComplexity(int complexity) { this.complexity = complexity; }

    public int getWmc() { return wmc; }
    public void setWmc(int wmc) { this.wmc = wmc; }
    public int getDit() { return dit; }
    public void setDit(int dit) { this.dit = dit; }
}