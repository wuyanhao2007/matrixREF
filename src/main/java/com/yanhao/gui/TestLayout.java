package com.yanhao.gui;

import com.yanhao.logic.MatrixPrinter;

import javax.swing.*;
import java.awt.*;

public class TestLayout {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MatrixFrame frame = new MatrixFrame();
            frame.setVisible(true);
        });
    }
}
