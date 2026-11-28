import javax.swing.*;

public class McTaskInstall {
    public static void main(String[] args) {
        String folder = System.getProperty("user.dir");

        String scriptsFolder = folder + "\\Scripts";

        String MCPath = scriptsFolder + "\\McTask.ps1";
        String uninstallTask = scriptsFolder + "\\uninstallMcTask.ps1";

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Install PC Auto Restart");
            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JPanel panel = new JPanel();

            JButton install = new JButton("Install");
            JButton uninstall = new JButton("Uninstall");

            panel.add(install);
            panel.add(uninstall);

            frame.add(panel);

            install.addActionListener(e -> {
                ProcessBuilder pb = new ProcessBuilder(
                        "powershell.exe",
                        "-NoProfile",
                        "-Command",
                        "Start-Process powershell.exe -Verb RunAs -ArgumentList '-NoProfile -ExecutionPolicy Bypass -File \"" + MCPath + "\"'"
                );
                try {
                    pb.start();
                } catch (Exception ex) {
                    IO.println("Could not start command");
                }
            });

            uninstall.addActionListener(e -> {
                ProcessBuilder pb = new ProcessBuilder(
                        "powershell.exe",
                        "-NoProfile",
                        "-Command",
                        "Start-Process powershell.exe -Verb RunAs -ArgumentList '-NoProfile -ExecutionPolicy Bypass -File \"" + uninstallTask + "\"'"
                );
                try {
                    pb.start();
                } catch (Exception ex) {
                    IO.println("Could not start command");
                }
            });
            frame.setVisible(true);

        });

    }
}