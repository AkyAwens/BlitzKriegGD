package refactor.akyawen.fknblitzkrieg.theme;

import java.time.LocalTime;

import javax.swing.UIManager;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

import refactor.akyawen.fknblitzkrieg.config.Configuration;

public class ThemeManager {
    /**
     * Применяет тему в зависимости от настроек:
     * - "dark" или "light" — принудительно;
     * - "auto" — по времени (с 20:00 до 06:00 тёмная).
     */
    public static void applyAutoTheme(Configuration config) {
        String theme = config.getTheme();
        boolean dark;
        if ("dark".equalsIgnoreCase(theme)) {
            dark = true;
        } else if ("light".equalsIgnoreCase(theme)) {
            dark = false;
        } else {
            LocalTime now = LocalTime.now();
            dark = now.isAfter(LocalTime.of(20,0)) || now.isBefore(LocalTime.of(6,0));
        }
        try {
            if (dark) {
                FlatDarkLaf.setup();
                UIManager.setLookAndFeel(new FlatDarkLaf());
            } else {
                FlatLightLaf.setup();
                UIManager.setLookAndFeel(new FlatLightLaf());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}