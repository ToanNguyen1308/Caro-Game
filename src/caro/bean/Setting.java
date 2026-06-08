package caro.bean;

import caro.dao.SettingDao;

import java.awt.Color;

public class Setting {
    private Color backgroundColor;
    private Color cellColor;
    private Color xColor;
    private Color oColor;
    private int mode;

    public Setting(Color backgroundColor, Color cellColor, Color xColor, Color oColor, int mode) {
        this.backgroundColor = backgroundColor;
        this.cellColor = cellColor;
        this.xColor = xColor;
        this.oColor = oColor;
        this.mode = mode;
    }

    public Color getBackgroundColor() {
        return backgroundColor;
    }

    public String getStringBackgroundColor() {
        return backgroundColor.getRed() + "," + backgroundColor.getGreen() + "," + backgroundColor.getBlue();
    }

    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        SettingDao.saveSettingInfo(this);
    }

    public Color getCellColor() {
        return cellColor;
    }

    public String getStringCellColor() {
        return cellColor.getRed() + "," + cellColor.getGreen() + "," + cellColor.getBlue();
    }

    public void setCellColor(Color cellColor) {
        this.cellColor = cellColor;
        SettingDao.saveSettingInfo(this);
    }

    public Color getxColor() {
        return xColor;
    }

    public String getStringXColor() {
        return xColor.getRed() + "," + xColor.getGreen() + "," + xColor.getBlue();
    }

    public void setxColor(Color xColor) {
        this.xColor = xColor;
        SettingDao.saveSettingInfo(this);
    }

    public Color getoColor() {
        return oColor;
    }

    public String getStringOColor() {
        return oColor.getRed() + "," + oColor.getGreen() + "," + oColor.getBlue();
    }

    public void setoColor(Color oColor) {
        this.oColor = oColor;
        SettingDao.saveSettingInfo(this);
    }

    public int getMode() {
        return mode;
    }

    public void setMode(int mode) {
        this.mode = mode;
        SettingDao.saveSettingInfo(this);
    }
}
