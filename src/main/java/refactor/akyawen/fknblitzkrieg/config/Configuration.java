package refactor.akyawen.fknblitzkrieg.config;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

public class Configuration {
    private String language; 
    private String theme; 

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }

    public static Configuration loadOrDefault() {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        File file = new File("config.yml");
        try {
            if (!file.exists()) {
                Configuration def = defaultConfig();
                mapper.writeValue(file, def);
                return def;
            }
            return mapper.readValue(file, Configuration.class);
        } catch (IOException e) {
            e.printStackTrace();
            return defaultConfig();
        }
    }

    public void save() {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        try {
            mapper.writeValue(new File("config.yml"), this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Configuration defaultConfig() {
        Configuration cfg = new Configuration();
        cfg.setLanguage("en");
        cfg.setTheme("auto");
        return cfg;
    }
}