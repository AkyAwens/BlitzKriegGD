package refactor.akyawen.fknblitzkrieg.cli;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

import refactor.akyawen.fknblitzkrieg.config.Configuration;
import refactor.akyawen.fknblitzkrieg.core.StartPosProcessor;
import refactor.akyawen.fknblitzkrieg.lang.LanguageManager;

public class CLIApp {
    public static void run(Configuration config) {
        LanguageManager.setLocale(config.getLanguage());
        try (Scanner sc = new Scanner(System.in)) {
			System.out.print(LanguageManager.tr("cli.prompt.file_in"));
			String in = sc.nextLine().replaceAll("^\"|\"$", "");
			try {
			    List<String> lines = Files.readAllLines(Paths.get(in));
			    String result = StartPosProcessor.process(lines);
			    System.out.print(LanguageManager.tr("cli.prompt.file_out"));
			    String out = sc.nextLine().replaceAll("^\"|\"$", "");
			    Files.write(Paths.get(out), result.getBytes());
			    System.out.println(LanguageManager.tr("cli.msg.done"));
			} catch (Exception e) {
			    System.err.println(LanguageManager.tr("cli.error") + e.getMessage());
			}
		}
    }
}
