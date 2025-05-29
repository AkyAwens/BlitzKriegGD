package refactor.akyawen.fknblitzkrieg;

import refactor.akyawen.fknblitzkrieg.cli.CLIApp;
import refactor.akyawen.fknblitzkrieg.config.Configuration;
import refactor.akyawen.fknblitzkrieg.gui.GUIApp;
import refactor.akyawen.fknblitzkrieg.lang.LanguageManager;
import refactor.akyawen.fknblitzkrieg.theme.ThemeManager;

public class Main {
    public static void main(String[] args) {
        Configuration config = Configuration.loadOrDefault();

        LanguageManager.setLocale(config.getLanguage());

        ThemeManager.applyAutoTheme(config);

        if (System.console() == null) {
            GUIApp.launch(config);
        } else {
            CLIApp.run(config);
        }
    }
}