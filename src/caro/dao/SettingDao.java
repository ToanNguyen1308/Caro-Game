package caro.dao;

import java.awt.Color;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

import caro.bean.Setting;
import caro.values.Value;

public class SettingDao {

    private static final String SETTINGS_PATH = "file" + File.separator + "setting.txt";

    private SettingDao() {
    }

    public static Setting loadSettingInfo() {
        File file = new File(SETTINGS_PATH);
        if (!file.exists()) {
            Setting defaults = createDefaultSetting();
            saveSettingInfo(defaults);
            return defaults;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String[] rem = reader.readLine().split(",");
            Color backgroundColor = new Color(
                    Integer.parseInt(rem[0]), Integer.parseInt(rem[1]), Integer.parseInt(rem[2]));
            rem = reader.readLine().split(",");
            Color cellColor = new Color(
                    Integer.parseInt(rem[0]), Integer.parseInt(rem[1]), Integer.parseInt(rem[2]));
            rem = reader.readLine().split(",");
            Color xColor = new Color(
                    Integer.parseInt(rem[0]), Integer.parseInt(rem[1]), Integer.parseInt(rem[2]));
            rem = reader.readLine().split(",");
            Color oColor = new Color(
                    Integer.parseInt(rem[0]), Integer.parseInt(rem[1]), Integer.parseInt(rem[2]));
            int mode = Integer.parseInt(reader.readLine());
            return new Setting(backgroundColor, cellColor, xColor, oColor, mode);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Loi khi doc file setting.txt. Su dung cau hinh mac dinh.");
            return createDefaultSetting();
        }
    }

    public static void saveSettingInfo(Setting setting) {
        File file = new File(SETTINGS_PATH);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(file, false), StandardCharsets.UTF_8)) {
            writer.write(setting.getStringBackgroundColor() + "\n");
            writer.write(setting.getStringCellColor() + "\n");
            writer.write(setting.getStringXColor() + "\n");
            writer.write(setting.getStringOColor() + "\n");
            writer.write(String.valueOf(setting.getMode()) + "\n");
        } catch (Exception e) {
            System.out.println("Loi khi luu file setting.txt!");
        }
    }

    private static Setting createDefaultSetting() {
        return new Setting(
                Value.BACKGROUND_COLOR,
                Value.CELL_COLOR,
                Value.USER_TEXT_COLOR,
                Value.AI_TEXT_COLOR,
                Value.DEFAULT_MODE);
    }
}
