package caro.bo;

import java.util.ArrayList;
import java.util.Random;

import caro.bean.Cell;
import caro.bean.EvalCell;
import caro.bean.State;
import caro.values.Value;

public class CaroAI {
    private final Random rand;
    private int nextX;
    private int nextY;
    private final int mode;
    private State root;
    private final Heuristic heuristic;

    public CaroAI(int mode) {
        rand = new Random();
        this.mode = mode;
        root = new State();
        if (this.mode == 1) {
            root.update(Value.SIZE / 2, Value.SIZE / 2, Value.AI_VALUE);
            nextX = Value.SIZE / 2;
            nextY = Value.SIZE / 2;
        }
        heuristic = new Heuristic();
    }

    public int getNextX() {
        return nextX;
    }

    public int getNextY() {
        return nextY;
    }

    public boolean checkWinner(int player) {
        return root.checkWinner(player);
    }

    public void update(int x, int y, int value) {
        root.update(x, y, value);
    }

    public boolean isClickable(int x, int y) {
        return root.isClickable(x, y);
    }

    public boolean isOver() {
        return root.isOver();
    }

    public void nextStep() {
        Cell choice = alphaBeta(root);
        if (choice == null) {
            System.out.println("Khong tim thay nuoc di hop le!");
            return;
        }

        this.nextX = choice.getX();
        this.nextY = choice.getY();
        System.out.println("=> Nuoc di cua AI: " + this.nextX + " " + this.nextY);
        if (!isClickable(this.nextX, this.nextY)) {
            System.out.println("Loi: nuoc di bi trung!");
        } else {
            update(nextX, nextY, Value.AI_VALUE);
        }
    }

    public Cell alphaBeta(State state) {
        State remState = new State(state.getState());
        heuristic.evaluateEachCell(remState, Value.AI_VALUE);
        System.out.println("Bang luong gia cac o:");
        heuristic.printEvalState();

        ArrayList<EvalCell> list = heuristic.getOptimalList();
        System.out.println("List buoc di toi uu (Max:" + Value.MAX_NUM_OF_HIGHEST_CELL_LIST + "):");
        for (EvalCell evalCell : list) {
            System.out.println(evalCell.getX() + " " + evalCell.getY() + ":" + evalCell.getValue());
        }

        int maxValue = Integer.MIN_VALUE;
        ArrayList<EvalCell> listChoose = new ArrayList<>();
        for (EvalCell evalCell : list) {
            remState.getState()[evalCell.getX()][evalCell.getY()] = Value.AI_VALUE;
            System.out.println("Voi nuoc di " + evalCell.getX() + " " + evalCell.getY() + ":");
            int value = minValue(remState, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
            System.out.println("Luong gia trang thai cua buoc di nay: " + value);

            if (maxValue < value) {
                maxValue = value;
                listChoose.clear();
                listChoose.add(evalCell);
            } else if (maxValue == value) {
                listChoose.add(evalCell);
            }
            remState.getState()[evalCell.getX()][evalCell.getY()] = 0;
        }

        int index = rand.nextInt(listChoose.size());
        return listChoose.get(index).getCell();
    }

    private int maxValue(State state, int alpha, int beta, int depth) {
        if (depth >= Value.MAX_DEPTH || state.checkWinner(Value.AI_VALUE) || state.isOver()) {
            return heuristic.evaluateState(state);
        }

        heuristic.evaluateEachCell(state, Value.AI_VALUE);
        ArrayList<EvalCell> list = heuristic.getOptimalList();
        for (EvalCell evalCell : list) {
            state.getState()[evalCell.getCell().getX()][evalCell.getCell().getY()] = Value.AI_VALUE;
            alpha = Math.max(alpha, minValue(state, alpha, beta, depth + 1));
            state.getState()[evalCell.getCell().getX()][evalCell.getCell().getY()] = 0;
            if (alpha >= beta) {
                break;
            }
        }
        return alpha;
    }

    private int minValue(State state, int alpha, int beta, int depth) {
        if (depth >= Value.MAX_DEPTH || state.checkWinner(Value.USER_VALUE) || state.isOver()) {
            return heuristic.evaluateState(state);
        }

        heuristic.evaluateEachCell(state, Value.USER_VALUE);
        ArrayList<EvalCell> list = heuristic.getOptimalList();
        for (EvalCell evalCell : list) {
            state.getState()[evalCell.getCell().getX()][evalCell.getCell().getY()] = Value.USER_VALUE;
            beta = Math.min(beta, maxValue(state, alpha, beta, depth + 1));
            state.getState()[evalCell.getCell().getX()][evalCell.getCell().getY()] = 0;
            if (alpha >= beta) {
                break;
            }
        }
        return beta;
    }
}
