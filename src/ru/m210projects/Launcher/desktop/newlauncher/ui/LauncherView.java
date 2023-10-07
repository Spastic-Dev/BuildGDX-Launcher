package ru.m210projects.Launcher.desktop.newlauncher.ui;

import ru.m210projects.Launcher.desktop.Components.DirectoryBrowser;
import ru.m210projects.Launcher.desktop.Components.ImagePanel;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.newlauncher.Controller;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;
import ru.m210projects.Launcher.desktop.newlauncher.Utils;
import ru.m210projects.Launcher.desktop.newlauncher.View;
import ru.m210projects.Launcher.desktop.newlauncher.entries.GameEntry;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameLabel;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameStoreService;

import javax.swing.*;
import javax.swing.border.EtchedBorder;
import java.awt.*;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static ru.m210projects.Launcher.desktop.Main.headerPath;
import static ru.m210projects.Launcher.desktop.Main.iconPath;

public class LauncherView extends JFrame implements View {

    private Controller controller;
    private JPanel root;
    private JButton bloodButton;
    private JButton duke3DButton;
    private JPanel logoPanel;
    private JPanel contextPanel;
    private JPanel buttonPanel;
    private JButton openFolderButton;
    private JButton setPathButton;
    private JButton startButton;
    private final GameStoreService gameStoreService;
    private Game game;
    private final CardLayout logoManager;
    private final CardLayout contextManager;

    public LauncherView(String[] args, Set<GameEntry> entrySet) {
        this.gameStoreService = new GameStoreService(Utils.getPlatform());

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Throwable ignored) {}

        logoManager = new CardLayout();
        contextManager = new CardLayout();

        logoPanel.setLayout(logoManager);
        logoPanel.add(new ImagePanel(this.getClass().getResource("/" + headerPath + "/headerbuild.png")), "logoBuild");
        for (GameEntry entry : entrySet) {
            entry.registerStorePath(gameStoreService);
            logoPanel.add(new ImagePanel(ClassLoader.getSystemResource(entry.getLogo().toString())), "logo" + entry.getGame().getName());
        }
        logoPanel.setPreferredSize(new Dimension(380, 100));

        contextPanel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
        contextPanel.setPreferredSize(new Dimension(380, 100));

        setContentPane(root);
        setTitle("BuildGDX " + Main.appversion);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setIconImage(Toolkit.getDefaultToolkit().getImage(this.getClass().getResource("/" + iconPath + "/build32.png")));

        bloodButton.addActionListener(e -> controller.onChooseGame(Game.BLOOD));
        duke3DButton.addActionListener(e -> controller.onChooseGame(Game.DUKE_NUKEM_3D));
//        openFolderButton.addActionListener(e -> controller.onOpenFolder());
//        setPathButton.addActionListener(e -> controller.onChoosePath());
//        startButton.addActionListener(e -> controller.onStartGame(args));

        openAbout();
    }

    public void start() {
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void setController(Controller controller) {
        this.controller = controller;
    }

    @Override
    public Path showDirectoryChooser(Path path, GameEntry entry) {
        return DirectoryBrowser.showDirectoryChooser(this, path, entry.getGame().getName(), ClassLoader.getSystemResource(entry.getIcons()[0]));
    }

    @Override
    public void startGame(Runnable launchCallback) {
        startButton.setText("Loading...");
        startButton.setEnabled(false);

        SwingUtilities.invokeLater(() -> {
            dispose();
            launchCallback.run();
        });
    }

    @Override
    public void chooseGame(Game game, Path path) {
        // change panel to game panel
        this.game = game;

        // create combobox
        List<GameLabel> labels = gameStoreService.getGameLabels(game);
        for (GameLabel l : labels) {


        }

        // change logo
        logoManager.show(logoPanel, "logo" + game.getName());

//        openFolderButton.setEnabled(true);
//        setPathButton.setEnabled(true);
    }

    @Override
    public void openSettings(EntryConfig config) {
        // Change panel to settings panel for current game (EntrySettings)
    }

    @Override
    public void setGamePath(Path path) {
        //  set in comboBox and set start button text
        startButton.setText("Play " + game.getShortName());
        startButton.setEnabled(true);

        System.out.println("Set path: " + path);
    }

    @Override
    public void openAbout() {
//        openFolderButton.setEnabled(false);
//        setPathButton.setEnabled(false);
//        startButton.setEnabled(false);
        logoManager.show(logoPanel, "logoBuild");
    }

    @Override
    public void openWebpage(String address) {
        Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
        if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
            try {
                desktop.browse(new URL(address).toURI());
            } catch (Exception ignore) {
            }
        }
    }

    @Override
    public void openFolder(Path path) {
        try {
            if (Main.isWindows) {
                Runtime.getRuntime().exec("explorer " + path);
            } else {
                Desktop.getDesktop().open(path.toFile());
            }
        } catch (IOException ignore) {
        }
    }

    @Override
    public void showMissingFiles(List<String> missingFiles) {
        startButton.setEnabled(false);
        startButton.setText(game.getShortName() + " resources not found!");
        String missingFilesMessage = "<html>";
        for(String name : missingFiles) {
            missingFilesMessage = missingFilesMessage + name.toUpperCase() + " is missing<br>";
        }
        missingFilesMessage += "</html>";

        System.out.println(missingFilesMessage);
    }

    @Override
    public void showMessage(String title, String message) {
        JOptionPane frame = new JOptionPane();
        frame.setMessage(message);
        frame.setMessageType(JOptionPane.INFORMATION_MESSAGE);
        JDialog dlog = frame.createDialog(this, title);
        frame.setBackground(dlog.getBackground());
        dlog.setAlwaysOnTop(true);
        dlog.setVisible(true);
    }
}
