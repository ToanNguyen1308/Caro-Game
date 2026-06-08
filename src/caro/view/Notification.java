package caro.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;
import java.awt.Toolkit;
import java.io.File;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Notification extends JFrame {

    private final JLabel lblTitle;
    private final JTextArea view;

    public Notification() {
        setTitle("Thong bao");
        setResizable(false);
        setIconImage(Toolkit.getDefaultToolkit().getImage(
                "file" + File.separator + "img" + File.separator + "icon.png"));
        setBounds(100, 100, 517, 397);

        JPanel contentPane = new JPanel();
        contentPane.setBackground(new Color(31, 31, 51));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        lblTitle = new JLabel("Thong Bao");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(245, 245, 220));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setBounds(10, 11, 491, 35);
        contentPane.add(lblTitle);

        view = new JTextArea();
        view.setMargin(new Insets(10, 10, 10, 10));
        view.setForeground(new Color(0, 139, 139));
        view.setFont(new Font("Consolas", Font.PLAIN, 16));
        view.setLineWrap(true);
        view.setWrapStyleWord(true);
        view.setOpaque(false);
        view.setEditable(false);
        view.setTabSize(4);

        JScrollPane scrollPane = new JScrollPane(view);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);
        scrollPane.setBounds(10, 57, 491, 300);
        contentPane.add(scrollPane);
    }

    public void show(String title, String notificationTitle, String info) {
        setTitle(title);
        lblTitle.setText(notificationTitle);
        view.setText(info);
        view.setCaretPosition(0);
        setVisible(true);
        setLocationRelativeTo(null);
    }
}
