package com.yanhao;

import javax.swing.*;
import com.yanhao.gui.MatrixFrame;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MatrixFrame().setVisible(true));
    }
}
