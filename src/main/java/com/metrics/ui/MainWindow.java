package com.metrics.ui;

import com.metrics.analyzer.ASTGenerator;
import com.metrics.analyzer.LOCAnalyzer;
import com.metrics.analyzer.OOAnalyzer;
import com.metrics.model.MetricResult;
import org.eclipse.jdt.core.dom.CompilationUnit;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private JTextArea codeInputArea;
    private JTextArea resultOutputArea;

    public MainWindow() {
        // 设置窗口基础属性
        setTitle("软件质量自动化度量工具 - by [你的名字]");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // 居中显示

        // 使用选项卡布局
        JTabbedPane tabbedPane = new JTabbedPane();

        // 第一页：代码自动分析
        tabbedPane.addTab("代码分析 (LOC/面向对象/控制流)", createCodeAnalysisPanel());
        // 第二页：设计阶段度量(用例点度量)
        tabbedPane.addTab("用例点/功能点度量", createDesignMetricsPanel());

        add(tabbedPane);
    }

    // --- 构建第一页：代码分析面板 ---
    private JPanel createCodeAnalysisPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 输入区
        codeInputArea = new JTextArea();
        codeInputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane inputScroll = new JScrollPane(codeInputArea);
        inputScroll.setBorder(BorderFactory.createTitledBorder("在此粘贴 Java 源代码"));

        // 输出区
        resultOutputArea = new JTextArea();
        resultOutputArea.setEditable(false);
        resultOutputArea.setFont(new Font("Monospaced", Font.BOLD, 14));
        resultOutputArea.setForeground(new Color(0, 102, 51)); // 墨绿色文字
        JScrollPane outputScroll = new JScrollPane(resultOutputArea);
        outputScroll.setBorder(BorderFactory.createTitledBorder("自动度量结果"));

        // 按钮
        JButton analyzeBtn = new JButton("一键执行分析");
        analyzeBtn.setFont(new Font("黑体", Font.BOLD, 16));
        analyzeBtn.setPreferredSize(new Dimension(0, 40));
        analyzeBtn.addActionListener(e -> runAnalysis());

        // 上下分割布局
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, inputScroll, outputScroll);
        splitPane.setDividerLocation(250);

        panel.add(splitPane, BorderLayout.CENTER);
        panel.add(analyzeBtn, BorderLayout.SOUTH);
        return panel;
    }

    // --- 构建第二页：用例点估算面板 ---
    private JPanel createDesignMetricsPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 200, 50));

        panel.add(new JLabel("未调整用例权重 (UUCW):"));
        JTextField uucwField = new JTextField("0");
        panel.add(uucwField);

        panel.add(new JLabel("未调整参与者权重 (UAW):"));
        JTextField uawField = new JTextField("0");
        panel.add(uawField);

        panel.add(new JLabel("技术复杂性因子 (TCF):"));
        JTextField tcfField = new JTextField("1.0");
        panel.add(tcfField);

        panel.add(new JLabel("环境因子 (EF):"));
        JTextField efField = new JTextField("1.0");
        panel.add(efField);

        JButton calcBtn = new JButton("计算用例点 (UCP)");
        JLabel resultLabel = new JLabel("计算结果: ");
        resultLabel.setFont(new Font("黑体", Font.BOLD, 16));
        resultLabel.setForeground(Color.RED);

        // 计算逻辑：UCP = (UUCW + UAW) * TCF * EF
        calcBtn.addActionListener(e -> {
            try {
                double uucw = Double.parseDouble(uucwField.getText());
                double uaw = Double.parseDouble(uawField.getText());
                double tcf = Double.parseDouble(tcfField.getText());
                double ef = Double.parseDouble(efField.getText());
                double ucp = (uucw + uaw) * tcf * ef;
                resultLabel.setText(String.format("计算结果: UCP = %.2f", ucp));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "请输入有效数字！");
            }
        });

        panel.add(calcBtn);
        panel.add(resultLabel);
        return panel;
    }

    // --- 点击按钮后的执行逻辑 ---
    private void runAnalysis() {
        String code = codeInputArea.getText();
        if (code.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "源代码不能为空，请先粘贴代码！");
            return;
        }

        MetricResult result = new MetricResult("UserInput.java");

        try {
            // 1. 执行度量
            LOCAnalyzer.analyze(code, result);
            CompilationUnit ast = ASTGenerator.parse(code);
            OOAnalyzer.analyze(ast, result);

            // 2. 将结果打印到界面上
            StringBuilder sb = new StringBuilder();
            sb.append("===== 静态代码度量报告 =====\n\n");
            sb.append("【一、 规模度量 (代码行)】\n");
            sb.append("总行数: ").append(result.getTotalLines()).append("\n");
            sb.append("有效代码行 (LOC): ").append(result.getCodeLines()).append("\n\n");

            sb.append("【二、 面向对象与控制流度量 (CK模型)】\n");
            sb.append("加权方法复杂度 (WMC / 圈复杂度之和): ").append(result.getWmc()).append("\n");
            sb.append("继承树深度 (DIT): ").append(result.getDit()).append("\n");

            resultOutputArea.setText(sb.toString());
        } catch (Exception e) {
            resultOutputArea.setText("解析失败，请检查代码语法是否正确。\n错误信息: " + e.getMessage());
        }
    }
}