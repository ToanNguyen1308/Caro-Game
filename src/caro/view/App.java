package caro.view;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.nio.file.Paths;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import caro.bean.RoundedBorder;
import caro.bean.Setting;
import caro.bo.CaroAI;
import caro.dao.SettingDao;
import caro.values.Value;

public class App extends JFrame implements MouseListener {

    private JPanel contentPane;
    private JPanel tableCells;
    private Border cellBorder;
    private JLabel[][] cell;
    private JLabel userClickedCell;
    private JLabel aiClickedCell;
    private JLabel lblUserScore;
    private JLabel lblAIScore;

    private CaroAI caro;
    private Setting setting;
    private Notification notification;

    public static final int TEXT_CELL_SIZE = Value.TEXT_CELL_SIZE;

    private final String iconPath;

    private final ButtonGroup buttonGroup = new ButtonGroup();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                App frame = new App();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public App() {
        setResizable(false);
        String currentPath = Paths.get(".").toAbsolutePath().normalize().toString();
        iconPath = currentPath + File.separator + "file" + File.separator + "img" + File.separator + "icon.png";
        setIconImage(Toolkit.getDefaultToolkit().getImage(iconPath));
        setTitle("Co Caro - Caro Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(Value.SIZE * Value.CELL_WIDTH + 3 * Value.MARGIN + 280, Value.SIZE * Value.CELL_WIDTH + 50);
        setLocationRelativeTo(null);

        setting = SettingDao.loadSettingInfo();
        caro = new CaroAI(setting.getMode());
        cellBorder = new LineBorder(Color.black, 1);

        contentPane = new JPanel();
        contentPane.setBackground(setting.getBackgroundColor());
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        tableCells = new JPanel();
        tableCells.setBackground(Color.WHITE);
        tableCells.setLayout(new GridLayout(Value.SIZE, Value.SIZE, 0, 0));
        tableCells.setFont(new Font("Tahoma", Font.PLAIN, 14));
        tableCells.setBounds(Value.MARGIN, Value.MARGIN, Value.SIZE * Value.CELL_WIDTH, Value.SIZE * Value.CELL_WIDTH);
        contentPane.add(tableCells);

        cell = new JLabel[Value.SIZE][Value.SIZE];
        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                cell[i][j] = new JLabel();
                cell[i][j].setSize(Value.CELL_WIDTH, Value.CELL_WIDTH);
                cell[i][j].setOpaque(true);
                cell[i][j].setBorder(cellBorder);
                cell[i][j].setFont(new Font("Comic Sans MS", Font.BOLD, TEXT_CELL_SIZE));
                cell[i][j].setBackground(setting.getCellColor());
                cell[i][j].setForeground(setting.getxColor());
                cell[i][j].setHorizontalAlignment(SwingConstants.CENTER);
                cell[i][j].addMouseListener(this);
                tableCells.add(cell[i][j]);
            }
        }

        if (setting.getMode() == 1) {
            updateTableCells(caro.getNextX(), caro.getNextY(), Value.AI_VALUE);
        }

        buildSidePanel();
    }

    private void buildSidePanel() {
        JPanel view = new JPanel();
        view.setBackground(new Color(250, 235, 215));
        view.setForeground(Color.BLACK);
        view.setBounds(Value.SIZE * Value.CELL_WIDTH + 2 * Value.MARGIN, Value.MARGIN, 274, Value.SIZE * Value.CELL_WIDTH);
        contentPane.add(view);
        view.setLayout(null);

        JLabel lblTitle = new JLabel("CARO GAME");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 36));
        lblTitle.setBounds(10, 11, 254, 50);
        view.add(lblTitle);

        JLabel lblMode = new JLabel("Mode:");
        lblMode.setHorizontalAlignment(SwingConstants.LEFT);
        lblMode.setForeground(new Color(0, 0, 139));
        lblMode.setFont(new Font("Comic Sans MS", Font.PLAIN, 16));
        lblMode.setBounds(10, 162, 254, 20);
        view.add(lblMode);

        JButton btnNewGame = new JButton("New Game");
        btnNewGame.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(null, "Ban co muon choi moi?", "Xac nhan", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                newGame();
            }
        });
        styleButton(btnNewGame);
        btnNewGame.setBounds(30, 390, 89, 37);
        view.add(btnNewGame);

        JButton btnExitGame = new JButton("Exit Game");
        btnExitGame.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(null, "Ban co muon dong tro choi?", "Xac nhan", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        styleButton(btnExitGame);
        btnExitGame.setBounds(156, 390, 89, 37);
        view.add(btnExitGame);

        JRadioButton rdbtnUserPlaysFirst = new JRadioButton("User plays first");
        JRadioButton rdbtnAiPlaysFirst = new JRadioButton("AI plays first");
        if (setting.getMode() == 0) {
            rdbtnUserPlaysFirst.setSelected(true);
        } else {
            rdbtnAiPlaysFirst.setSelected(true);
        }

        rdbtnUserPlaysFirst.setForeground(new Color(107, 142, 35));
        rdbtnUserPlaysFirst.addActionListener(e -> switchMode(0, rdbtnUserPlaysFirst, rdbtnAiPlaysFirst));
        rdbtnUserPlaysFirst.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        buttonGroup.add(rdbtnUserPlaysFirst);
        rdbtnUserPlaysFirst.setOpaque(false);
        rdbtnUserPlaysFirst.setBounds(26, 192, 232, 23);
        view.add(rdbtnUserPlaysFirst);

        rdbtnAiPlaysFirst.setForeground(new Color(107, 142, 35));
        rdbtnAiPlaysFirst.addActionListener(e -> switchMode(1, rdbtnUserPlaysFirst, rdbtnAiPlaysFirst));
        rdbtnAiPlaysFirst.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        buttonGroup.add(rdbtnAiPlaysFirst);
        rdbtnAiPlaysFirst.setOpaque(false);
        rdbtnAiPlaysFirst.setBounds(26, 218, 232, 23);
        view.add(rdbtnAiPlaysFirst);

        JLabel lblSetting = new JLabel("Color:");
        lblSetting.setHorizontalAlignment(SwingConstants.LEFT);
        lblSetting.setForeground(new Color(0, 0, 139));
        lblSetting.setFont(new Font("Comic Sans MS", Font.PLAIN, 16));
        lblSetting.setBounds(10, 254, 254, 20);
        view.add(lblSetting);

        JSeparator separator = new JSeparator();
        separator.setBackground(Color.GRAY);
        separator.setForeground(Color.DARK_GRAY);
        separator.setBounds(10, 369, 254, 2);
        view.add(separator);

        JSeparator separator1 = new JSeparator();
        separator1.setForeground(Color.DARK_GRAY);
        separator1.setBackground(Color.GRAY);
        separator1.setBounds(10, 149, 254, 2);
        view.add(separator1);

        JLabel lblUser = new JLabel("USER");
        lblUser.setForeground(new Color(220, 20, 60));
        lblUser.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        lblUser.setHorizontalAlignment(SwingConstants.CENTER);
        lblUser.setBounds(10, 91, 122, 20);
        view.add(lblUser);

        JLabel lblAI = new JLabel("AI");
        lblAI.setForeground(new Color(0, 139, 139));
        lblAI.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        lblAI.setHorizontalAlignment(SwingConstants.CENTER);
        lblAI.setBounds(142, 91, 122, 20);
        view.add(lblAI);

        lblUserScore = new JLabel("0");
        lblUserScore.setForeground(new Color(65, 105, 225));
        lblUserScore.setFont(new Font("Comic Sans MS", Font.BOLD, 11));
        lblUserScore.setHorizontalAlignment(SwingConstants.CENTER);
        lblUserScore.setBounds(10, 122, 122, 20);
        view.add(lblUserScore);

        lblAIScore = new JLabel("0");
        lblAIScore.setForeground(new Color(0, 128, 0));
        lblAIScore.setFont(new Font("Comic Sans MS", Font.BOLD, 11));
        lblAIScore.setHorizontalAlignment(SwingConstants.CENTER);
        lblAIScore.setBounds(142, 122, 122, 20);
        view.add(lblAIScore);

        JButton btnInfo = new JButton("Info");
        btnInfo.addActionListener(e -> {
            notification = getNotificationInstance();
            notification.show("Thong tin", "Thong Tin Du An", Value.INFO_MESSAGE);
        });
        styleButton(btnInfo);
        btnInfo.setBounds(156, 438, 89, 37);
        view.add(btnInfo);

        JButton btnIntroduce = new JButton("Introduce");
        btnIntroduce.addActionListener(e -> {
            notification = getNotificationInstance();
            notification.show("Thong tin", "Gioi Thieu Co Caro", Value.INTRODUCE_MESSAGE);
        });
        styleButton(btnIntroduce);
        btnIntroduce.setBounds(30, 438, 89, 37);
        view.add(btnIntroduce);

        JButton btnXColor = new JButton("Mau X");
        btnXColor.addActionListener(e -> pickColor("Chon mau chu cua User", setting.getxColor(), color -> {
            setting.setxColor(color);
            newGame();
        }));
        styleSmallButton(btnXColor);
        btnXColor.setBounds(30, 289, 89, 28);
        view.add(btnXColor);

        JButton btnBackgroundColor = new JButton("Mau Nen");
        btnBackgroundColor.addActionListener(e -> pickColor("Chon mau nen", setting.getBackgroundColor(), color -> {
            setting.setBackgroundColor(color);
            contentPane.setBackground(color);
        }));
        styleSmallButton(btnBackgroundColor);
        btnBackgroundColor.setBounds(30, 328, 89, 28);
        view.add(btnBackgroundColor);

        JButton btnOColor = new JButton("Mau O");
        btnOColor.addActionListener(e -> pickColor("Chon mau chu cua AI", setting.getoColor(), color -> {
            setting.setoColor(color);
            newGame();
        }));
        styleSmallButton(btnOColor);
        btnOColor.setBounds(156, 289, 89, 28);
        view.add(btnOColor);

        JButton btnCellColor = new JButton("Mau O Vuong");
        btnCellColor.addActionListener(e -> pickColor("Chon mau cua moi o vuong", setting.getCellColor(), color -> {
            setting.setCellColor(color);
            newGame();
        }));
        styleSmallButton(btnCellColor);
        btnCellColor.setBounds(156, 328, 89, 28);
        view.add(btnCellColor);
    }

    private interface ColorConsumer {
        void accept(Color color);
    }

    private void pickColor(String title, Color current, ColorConsumer onPick) {
        Color color = JColorChooser.showDialog(App.this, title, current);
        if (color != null) {
            onPick.accept(color);
        }
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
        button.setBackground(new Color(255, 20, 147));
        button.setForeground(new Color(85, 107, 47));
        button.setOpaque(false);
        button.setBorder(new RoundedBorder(10));
    }

    private void styleSmallButton(JButton button) {
        button.setFont(new Font("Tahoma", Font.BOLD, 12));
        button.setBackground(new Color(255, 20, 147));
        button.setForeground(new Color(85, 107, 47));
        button.setOpaque(false);
        button.setBorder(new RoundedBorder(10));
    }

    private void switchMode(int mode, JRadioButton userFirst, JRadioButton aiFirst) {
        if (setting.getMode() == mode) {
            return;
        }

        int result = JOptionPane.showConfirmDialog(null, "Xac nhan doi che do choi?", "Xac nhan", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            setting.setMode(mode);
            newGame();
        } else {
            userFirst.setSelected(mode == 0);
            aiFirst.setSelected(mode == 1);
        }
    }

    public void newGame() {
        setting = SettingDao.loadSettingInfo();
        caro = new CaroAI(setting.getMode());
        userClickedCell = null;
        aiClickedCell = null;

        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                cell[i][j].setBackground(setting.getCellColor());
                cell[i][j].setForeground(setting.getxColor());
                cell[i][j].setText("");
            }
        }

        if (setting.getMode() == 1) {
            updateTableCells(caro.getNextX(), caro.getNextY(), Value.AI_VALUE);
        }
    }

    public void updateTableCells(int x, int y, int player) {
        if (player == Value.AI_VALUE) {
            if (aiClickedCell != null) {
                aiClickedCell.setBackground(setting.getCellColor());
            }
            aiClickedCell = cell[x][y];
            aiClickedCell.setForeground(setting.getoColor());
            aiClickedCell.setText("O");
            aiClickedCell.setBackground(Value.CLICK_CELL_COLOR);
        } else {
            cell[x][y].setBackground(setting.getCellColor());
            cell[x][y].setText("X");
        }
    }

    public Notification getNotificationInstance() {
        if (notification == null) {
            notification = new Notification();
        }
        return notification;
    }

    @Override
    public void mouseClicked(MouseEvent element) {
        int x = -1;
        int y = -1;

        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                if (cell[i][j] == element.getSource()) {
                    x = i;
                    y = j;
                    break;
                }
            }
            if (x != -1) {
                break;
            }
        }

        if (x == -1) {
            return;
        }

        if (element.getClickCount() == 1) {
            if (userClickedCell != null && userClickedCell != aiClickedCell) {
                userClickedCell.setBackground(setting.getCellColor());
            }
            userClickedCell = cell[x][y];
            userClickedCell.setBackground(Value.CLICK_CELL_COLOR);
        } else if (element.getClickCount() == 2) {
            if (caro.isClickable(x, y)) {
                caro.update(x, y, Value.USER_VALUE);
                System.out.println("\n----------------------------------------------------------------------");
                System.out.println("Nuoc di cua User: " + x + " " + y);

                updateTableCells(x, y, Value.USER_VALUE);
                if (checkResult(Value.USER_VALUE)) {
                    return;
                }

                caro.nextStep();
                updateTableCells(caro.getNextX(), caro.getNextY(), Value.AI_VALUE);
                checkResult(Value.AI_VALUE);
            }
        }
    }

    private boolean checkResult(int player) {
        if (player == Value.USER_VALUE && caro.checkWinner(Value.USER_VALUE)) {
            System.out.println("User thang!");
            JOptionPane.showMessageDialog(null, "Ban da thang!");
            lblUserScore.setText(String.valueOf(Integer.parseInt(lblUserScore.getText()) + 1));
            newGame();
            return true;
        }

        if (player == Value.AI_VALUE && caro.checkWinner(Value.AI_VALUE)) {
            System.out.println("AI thang!");
            JOptionPane.showMessageDialog(null, "AI da thang!");
            lblAIScore.setText(String.valueOf(Integer.parseInt(lblAIScore.getText()) + 1));
            newGame();
            return true;
        }

        if (caro.isOver()) {
            System.out.println("Hoa!");
            JOptionPane.showMessageDialog(null, "Hoa!");
            newGame();
            return true;
        }

        return false;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }
}
