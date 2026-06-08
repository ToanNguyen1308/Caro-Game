package caro.bo;

import java.util.ArrayList;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import caro.bean.Cell;
import caro.bean.EvalCell;
import caro.bean.State;
import caro.values.Value;

public class Heuristic {
    private final int[][] evalState;

    private final int[] point = {
            4, 4, 4,
            8, 8, 8,
            8, 8, 8, 8, 8, 8,
            8,
            500, 500, 500, 500, 500, 500, 500,
            1000, 1000, 1000, 1000, 1000, 1000,
            100000
    };

    private final String[] caseUser = {
            "11001", "10101", "10011",
            "00110", "01010", "01100",
            "11100", "11010", "10110", "01101", "01011", "00111",
            "01110",
            "011100", "011010", "010110", "001110", "1010101", "1011001", "1001101",
            "01111", "10111", "11011", "11101", "11101", "11110",
            "11111"
    };

    private final String[] caseAI = {
            "22002", "20202", "20022",
            "00220", "02020", "02200",
            "22200", "22020", "20220", "02202", "02022", "00222",
            "02220",
            "022200", "022020", "020220", "002220", "2020202", "2022002", "2002202",
            "02222", "20222", "22022", "22202", "22202", "22220",
            "22222"
    };

    private final int[] defenseScore = {0, 1, 9, 81, 729, 6534};
    private final int[] attackScore = {0, 3, 24, 192, 1536, 12288};

    public Heuristic() {
        this.evalState = new int[Value.SIZE][Value.SIZE];
    }

    public int evaluateState(State state) {
        StringBuilder rem = new StringBuilder(";");
        int[][] cell = state.getState();

        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                rem.append(cell[i][j]);
            }
            rem.append(";");
            for (int j = 0; j < Value.SIZE; j++) {
                rem.append(cell[j][i]);
            }
            rem.append(";");
        }

        for (int i = 0; i < Value.SIZE - 4; i++) {
            for (int j = 0; j < Value.SIZE - i; j++) {
                rem.append(cell[j][i + j]);
            }
            rem.append(";");
        }

        for (int i = Value.SIZE - 5; i > 0; i--) {
            for (int j = 0; j < Value.SIZE - i; j++) {
                rem.append(cell[i + j][j]);
            }
            rem.append(";");
        }

        for (int i = 4; i < Value.SIZE; i++) {
            for (int j = 0; j <= i; j++) {
                rem.append(cell[i - j][j]);
            }
            rem.append(";");
        }

        for (int i = Value.SIZE - 5; i > 0; i--) {
            for (int j = Value.SIZE - 1; j >= i; j--) {
                rem.append(cell[j][i + Value.SIZE - j - 1]);
            }
            rem.append(";\n");
        }

        String boardText = rem.toString();
        int score = 0;
        for (int i = 0; i < caseUser.length; i++) {
            score += point[i] * count(boardText, caseAI[i]);
            score -= point[i] * count(boardText, caseUser[i]);
        }
        return score;
    }

    public int count(String text, String find) {
        Pattern pattern = Pattern.compile(find);
        Matcher matcher = pattern.matcher(text);
        int matches = 0;
        while (matcher.find()) {
            matches++;
        }
        return matches;
    }

    private void resetValue() {
        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                evalState[i][j] = 0;
            }
        }
    }

    public void evaluateEachCell(State state, int player) {
        resetValue();
        int[][] cell = state.getState();

        evaluateDirection(cell, player, true);
        evaluateDirection(cell, player, false);
        evaluateMainDiagonal(cell, player);
        evaluateAntiDiagonal(cell, player);
    }

    private void evaluateDirection(int[][] cell, int player, boolean horizontal) {
        if (horizontal) {
            for (int x = 0; x < Value.SIZE; x++) {
                for (int y = 0; y < Value.SIZE - 4; y++) {
                    scoreWindow(cell, player, x, y, 0, 1);
                }
            }
        } else {
            for (int x = 0; x < Value.SIZE - 4; x++) {
                for (int y = 0; y < Value.SIZE; y++) {
                    scoreWindow(cell, player, x, y, 1, 0);
                }
            }
        }
    }

    private void evaluateMainDiagonal(int[][] cell, int player) {
        for (int x = 0; x < Value.SIZE - 4; x++) {
            for (int y = 0; y < Value.SIZE - 4; y++) {
                scoreWindow(cell, player, x, y, 1, 1);
            }
        }
    }

    private void evaluateAntiDiagonal(int[][] cell, int player) {
        for (int x = 4; x < Value.SIZE; x++) {
            for (int y = 0; y < Value.SIZE - 4; y++) {
                scoreWindow(cell, player, x, y, -1, 1);
            }
        }
    }

    private void scoreWindow(int[][] cell, int player, int startX, int startY, int stepX, int stepY) {
        int countAI = 0;
        int countUser = 0;

        for (int i = 0; i < 5; i++) {
            int x = startX + stepX * i;
            int y = startY + stepY * i;
            if (cell[x][y] == Value.AI_VALUE) {
                countAI++;
            } else if (cell[x][y] == Value.USER_VALUE) {
                countUser++;
            }
        }

        if (countAI * countUser != 0 || countAI == countUser) {
            return;
        }

        for (int i = 0; i < 5; i++) {
            int x = startX + stepX * i;
            int y = startY + stepY * i;
            if (cell[x][y] != 0) {
                continue;
            }

            if (countAI == 0) {
                if (player == Value.AI_VALUE) {
                    evalState[x][y] += defenseScore[countUser];
                } else {
                    evalState[x][y] += attackScore[countUser];
                }
            } else if (countUser == 0) {
                if (player == Value.USER_VALUE) {
                    evalState[x][y] += defenseScore[countAI];
                } else {
                    evalState[x][y] += attackScore[countAI];
                }
            }

            if (countAI == 4 || countUser == 4) {
                evalState[x][y] *= 2;
            }
        }
    }

    public ArrayList<EvalCell> getOptimalList() {
        int size = Value.MAX_NUM_OF_HIGHEST_CELL_LIST;
        int[] maxValueList = new int[size];
        Cell[] maxCellList = new Cell[size];

        for (int i = 0; i < size; i++) {
            maxValueList[i] = Integer.MIN_VALUE;
            maxCellList[i] = new Cell();
        }

        for (int x = 0; x < Value.SIZE; x++) {
            for (int y = 0; y < Value.SIZE; y++) {
                int value = getEvalCellValue(x, y);
                for (int i = size - 1; i >= 0; i--) {
                    if (maxValueList[i] <= value && value != 0) {
                        for (int j = 0; j < i; j++) {
                            maxValueList[j] = maxValueList[j + 1];
                            maxCellList[j].setLocation(maxCellList[j + 1].getX(), maxCellList[j + 1].getY());
                        }
                        maxValueList[i] = value;
                        maxCellList[i].setLocation(x, y);
                        break;
                    }
                }
            }
        }

        int maxLength = lengthNum(maxValueList[size - 1]);
        int[] difference = {0, 2, 8, 32, 128, 512};

        ArrayList<EvalCell> list = new ArrayList<>();
        list.add(new EvalCell(maxCellList[size - 1], maxValueList[size - 1]));
        for (int i = size - 2; i >= 0; i--) {
            if (maxValueList[size - 1] - maxValueList[i] <= difference[maxLength]) {
                list.add(new EvalCell(maxCellList[i], maxValueList[i]));
            } else {
                break;
            }
        }
        return list;
    }

    public int getEvalCellValue(int x, int y) {
        return this.evalState[x][y];
    }

    private int lengthNum(int value) {
        if (value == 0) {
            return 1;
        }
        int absolute = Math.abs(value);
        int digits = 0;
        while (absolute > 0) {
            absolute /= 10;
            digits++;
        }
        return digits;
    }

    public void printEvalState() {
        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                int len = lengthNum(evalState[i][j]);
                String rem = String.valueOf(evalState[i][j]);
                if (len == 1) {
                    System.out.print(rem + "    ");
                } else if (len == 2) {
                    System.out.print(rem + "   ");
                } else if (len == 3) {
                    System.out.print(rem + "  ");
                } else {
                    System.out.print(rem + " ");
                }
            }
            System.out.println();
        }
    }
}
