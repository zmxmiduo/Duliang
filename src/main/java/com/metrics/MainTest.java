package com.metrics;

import com.metrics.ui.MainWindow;
import javax.swing.SwingUtilities;

public class MainTest {
    public static void main(String[] args) {
        // 使用 SwingUtilities 确保界面在事件调度线程中创建，这是 Java GUI 的标准写法
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true); // 让窗口显示出来
        });
    }
}