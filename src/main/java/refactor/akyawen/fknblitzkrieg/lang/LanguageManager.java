package refactor.akyawen.fknblitzkrieg.lang;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Properties;

public class LanguageManager {
	 private static Properties lang = new Properties();
    private static String currentLang = "en"; 

    public static void setLocale(String langCode) {
        try {
            currentLang = langCode.toLowerCase(Locale.ROOT);
//			ПИЗДЕЦ ДАУНСТВО СУККААААААААААААААААААААААААААААААААААААААААААААААААААААААААА
//            String path = String.format("/lang/Messages_%s.properties", currentLang);
            String path = String.format("/resources/lang/Messages_%s.properties", currentLang);
            InputStream is = LanguageManager.class.getResourceAsStream(path);
            if (is == null) {
                System.err.println("Language file not found: " + path);
                return;
            }
            lang.clear();
            lang.load(new InputStreamReader(is, StandardCharsets.UTF_8));
        } catch (Exception e) {
            System.err.println("Failed to load language: " + e.getMessage());
        }
    }

    public static String tr(String key) {
        return lang.getProperty(key, "!" + key + "!");
    }

    public static String getCurrentLang() {
        return currentLang;
    }
}