package caro.values;

import java.awt.Color;

public class Value {

    public static final String INFO_MESSAGE =
            "Caro Game - Gomoku AI\n"
                    + "\n"
                    + "Du an: Ung dung desktop choi co Caro (Gomoku) voi AI\n"
                    + "Cong nghe: Java Swing\n"
                    + "Thuat toan AI: Alpha-Beta Pruning + Heuristic Evaluation\n"
                    + "\n"
                    + "Tinh nang chinh:\n"
                    + " - Ban co 19x19, thang khi tao 5 quan lien tiep\n"
                    + " - AI tu dong danh sau luot nguoi choi\n"
                    + " - Chon che do: nguoi danh truoc hoac AI danh truoc\n"
                    + " - Tuy chinh mau sac giao dien\n"
                    + " - Luu cau hinh vao file setting.txt\n"
                    + "\n"
                    + "Kien truc:\n"
                    + " view  -> Giao dien Swing\n"
                    + " bo    -> Logic game va AI\n"
                    + " bean  -> Model du lieu\n"
                    + " dao   -> Luu tru cau hinh\n"
                    + " values-> Hang so va thong diep";

    public static final String INTRODUCE_MESSAGE =
            "Nguon Goc va Luat Choi Co Caro"
                    + "\r\n\r\n"
                    + "Co caro la tro choi pho bien o Viet Nam, thuong choi tren giay ke o"
                    + " voi hai ky hieu X va O. Ben nao tao duoc 5 quan lien tiep tren hang,"
                    + " cot hoac duong cheo se thang cuoc."
                    + "\r\n\r\n"
                    + "Luat choi trong ung dung nay:\r\n"
                    + " - Ban co 19x19 o (theo chuan Gomoku)\r\n"
                    + " - Nguoi choi danh X, AI danh O\r\n"
                    + " - Click 1 lan de xem truoc o, double-click de danh quan\r\n"
                    + " - Thang: 5 quan lien tiep\r\n"
                    + " - Hoa: ban co day o ma khong ai thang\r\n"
                    + "\r\n"
                    + "Ve AI:\r\n"
                    + " AI su dung thuat toan tim kiem Alpha-Beta voi ham luong gia heuristic."
                    + " He thong danh gia cac mau quan (2, 3, 4 quan lien tiep) de chon nuoc di"
                    + " vua tan cong vua phong thu hieu qua.";

    public static final int SIZE = 19;
    public static final int DEFAULT_MODE = 0;
    public static final int CELL_WIDTH = 30;
    public static final int MARGIN = 10;
    public static final int TEXT_CELL_SIZE = 20;

    public static final Color USER_TEXT_COLOR = Color.magenta;
    public static final Color AI_TEXT_COLOR = Color.GREEN;
    public static final Color CELL_COLOR = Color.white;
    public static final Color CLICK_CELL_COLOR = new Color(0, 139, 139);
    public static final Color BACKGROUND_COLOR = new Color(31, 31, 51);

    public static final int USER_VALUE = 1;
    public static final int AI_VALUE = 2;

    public static final int MAX_DEPTH = 3;
    public static final int MAX_NUM_OF_HIGHEST_CELL_LIST = 8;
}
