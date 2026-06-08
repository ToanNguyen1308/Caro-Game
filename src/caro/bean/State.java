package caro.bean;

import java.util.ArrayList;

import caro.values.Value;

public class State {
    private final int[][] cell;
    private final ArrayList<Cell> moveSteps;
    private int steps;

    public State() {
        this.steps = 0;
        this.moveSteps = new ArrayList<>();
        this.cell = new int[Value.SIZE][Value.SIZE];
    }

    public State(int[][] cell) {
        this.steps = 0;
        this.moveSteps = new ArrayList<>();
        this.cell = new int[Value.SIZE][Value.SIZE];
        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                this.cell[i][j] = cell[i][j];
                if (cell[i][j] != 0) {
                    this.moveSteps.add(new Cell(i, j, cell[i][j]));
                    this.steps++;
                }
            }
        }
    }

    public void update(int x, int y, int player) {
        this.cell[x][y] = player;
        this.moveSteps.add(new Cell(x, y, player));
        this.steps++;
    }

    public int[][] getState() {
        return this.cell;
    }

    public void setState(int[][] cell) {
        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                this.cell[i][j] = cell[i][j];
            }
        }
    }

    public void printState() {
        for (int i = 0; i < Value.SIZE; i++) {
            for (int j = 0; j < Value.SIZE; j++) {
                if (cell[i][j] == Value.AI_VALUE) {
                    System.out.print("- ");
                } else if (cell[i][j] == Value.USER_VALUE) {
                    System.out.print("+ ");
                } else {
                    System.out.print(cell[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public boolean checkWinner(int player) {
        int[] lineX = {1, 1, 0, 1};
        int[] lineY = {0, 1, 1, -1};
        for (int x = 0; x < Value.SIZE; x++) {
            for (int y = 0; y < Value.SIZE; y++) {
                if (cell[x][y] == player) {
                    for (int i = 0; i < 4; i++) {
                        int count = 1;
                        for (int j = 1; j <= 4; j++) {
                            int vtx = x + lineX[i] * j;
                            int vty = y + lineY[i] * j;
                            if (vtx < 0 || vty < 0 || vtx >= Value.SIZE || vty >= Value.SIZE) {
                                break;
                            }
                            if (cell[vtx][vty] == player) {
                                count++;
                            } else {
                                break;
                            }
                        }
                        if (count == 5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean isClickable(int x, int y) {
        return x >= 0 && x < Value.SIZE && y >= 0 && y < Value.SIZE && cell[x][y] == 0;
    }

    public boolean isOver() {
        return this.steps == Value.SIZE * Value.SIZE;
    }
}
