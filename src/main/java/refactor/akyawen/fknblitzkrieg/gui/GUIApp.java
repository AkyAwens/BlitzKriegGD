package refactor.akyawen.fknblitzkrieg.gui;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.datatransfer.DataFlavor;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetDragEvent;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.dnd.DropTargetEvent;
import java.awt.dnd.DropTargetListener;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import refactor.akyawen.fknblitzkrieg.config.Configuration;
import refactor.akyawen.fknblitzkrieg.core.StartPosProcessor;
import refactor.akyawen.fknblitzkrieg.lang.LanguageManager;
import refactor.akyawen.fknblitzkrieg.theme.ThemeManager;

public class GUIApp {
    public static void launch(final Configuration config) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("BLITZKRIEG");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(600, 400);
                frame.setLocationRelativeTo(null);

                JMenuBar mb = new JMenuBar();
                JMenu settings = new JMenu(LanguageManager.tr("menu.settings"));
                JMenuItem themeItem = new JMenuItem(LanguageManager.tr("settings.change_theme"));
                themeItem.addActionListener(e -> {
                    String[] opts = {"auto", "light", "dark"};
                    int sel = JOptionPane.showOptionDialog(frame,
                        LanguageManager.tr("settings.choose_theme"),
                        LanguageManager.tr("settings.change_theme"),
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.PLAIN_MESSAGE,
                        null, opts, config.getTheme());
                    if (sel >= 0) {
                        config.setTheme(opts[sel]);
                        config.save();
                        ThemeManager.applyAutoTheme(config);
                        SwingUtilities.updateComponentTreeUI(frame);
                    }
                });
                settings.add(themeItem);

                JMenuItem langItem = new JMenuItem(LanguageManager.tr("settings.change_language"));
                langItem.addActionListener(e -> {
                    String[] langs = {"en", "ru"};
                    int sel = JOptionPane.showOptionDialog(frame,
                        LanguageManager.tr("settings.choose_language"),
                        LanguageManager.tr("settings.change_language"),
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.PLAIN_MESSAGE,
                        null, langs, config.getLanguage());
                    if (sel >= 0) {
                        config.setLanguage(langs[sel]);
                        config.save();
                        LanguageManager.setLocale(langs[sel]);
                        frame.dispose();
                        launch(config);
                    }
                });
                settings.add(langItem);
                mb.add(settings);
                frame.setJMenuBar(mb);

                final JTextArea area = new JTextArea();
                area.setFont(new Font("Arial", Font.PLAIN, 16));
                area.setBorder(new EmptyBorder(5,5,5,5));
                enableDragAndDrop(area);

                JButton btn = new JButton(LanguageManager.tr("button.process"));
                btn.addActionListener(e -> {
                    String out = StartPosProcessor.process(area.getText());
                    area.setText(out);
                });

                frame.getContentPane().setLayout(new BorderLayout(5,5));
                frame.getContentPane().add(new JScrollPane(area), BorderLayout.CENTER);
                frame.getContentPane().add(btn, BorderLayout.SOUTH);
                frame.setVisible(true);
            }
        });
    }

    @SuppressWarnings("unchecked")
    private static void enableDragAndDrop(JTextArea area) {
        new DropTarget(area, new DropTargetListener() {
            public void drop(DropTargetDropEvent evt) {
                try {
                    evt.acceptDrop(DnDConstants.ACTION_COPY);
                    List<File> files = (List<File>) evt.getTransferable()
                        .getTransferData(DataFlavor.javaFileListFlavor);
                    if (!files.isEmpty()) {
                        byte[] b = Files.readAllBytes(files.get(0).toPath());
                        area.setText(new String(b, StandardCharsets.UTF_8));
                    }
                } catch (Exception ex) { ex.printStackTrace(); }
            }
            public void dragEnter(DropTargetDragEvent dtde) {}
            public void dragOver(DropTargetDragEvent dtde) {}
            public void dropActionChanged(DropTargetDragEvent dtde) {}
            public void dragExit(DropTargetEvent dte) {}
        });
    }
}