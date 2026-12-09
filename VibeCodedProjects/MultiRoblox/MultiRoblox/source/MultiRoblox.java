import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

/**
 * MultiRoblox - lets you open more than one Roblox game client on Windows.
 *
 * How it works:
 *   When the Roblox client starts, it looks for a system-wide named "lock"
 *   (a Windows mutex called ROBLOX_singletonMutex, plus an event called
 *   ROBLOX_singletonEvent). If another Roblox already owns it, the new copy
 *   closes the old one or refuses to start. This app grabs those objects
 *   FIRST and holds onto them, so no Roblox client ever becomes the "single"
 *   instance, and each new client starts normally.
 *
 * Java can't create Windows mutexes by itself, so the app starts a hidden
 * PowerShell helper (built into Windows) that creates and holds them.
 * Closing this window closes the helper and releases the lock.
 *
 * Usage: close ALL Roblox windows, start this app, then open Roblox as many
 * times as you like (app on one account, website on another, etc.).
 */
public class MultiRoblox {

    private static final String MUTEX_NAME = "ROBLOX_singletonMutex";
    private static final String EVENT_NAME = "ROBLOX_singletonEvent";

    // PowerShell script run by the helper process.
    // It reports CREATED or EXISTS, then waits until we close its input.
    private static final String HELPER_SCRIPT = String.join("; ",
            "$created = $false",
            "$m = New-Object System.Threading.Mutex($true, '" + MUTEX_NAME + "', [ref]$created)",
            "$e = New-Object System.Threading.EventWaitHandle($false, "
                    + "[System.Threading.EventResetMode]::ManualReset, '" + EVENT_NAME + "')",
            "if ($created) { [Console]::Out.WriteLine('CREATED') } else { [Console]::Out.WriteLine('EXISTS') }",
            "[Console]::Out.Flush()",
            "[void][Console]::In.ReadLine()",
            "$m.Dispose()",
            "$e.Dispose()");

    private Process helper;
    private Writer helperInput;
    private final JLabel status = new JLabel("", SwingConstants.CENTER);
    private final JButton toggle = new JButton("Enable");

    public static void main(String[] args) {
        if (!System.getProperty("os.name", "").toLowerCase().contains("win")) {
            JOptionPane.showMessageDialog(null,
                    "MultiRoblox only works on Windows.", "MultiRoblox", JOptionPane.ERROR_MESSAGE);
            return;
        }
        SwingUtilities.invokeLater(() -> new MultiRoblox().show());
    }

    private void show() {
        JFrame frame = new JFrame("MultiRoblox");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                disable();
                System.exit(0);
            }
        });

        JLabel help = new JLabel("<html><div style='text-align:center;width:260px'>"
                + "1. Close every Roblox window.<br>"
                + "2. Click Enable.<br>"
                + "3. Open Roblox as many times as you want.<br><br>"
                + "Keep this window open while you play.</div></html>", SwingConstants.CENTER);

        status.setFont(status.getFont().deriveFont(Font.BOLD, 14f));
        toggle.addActionListener(e -> {
            if (helper == null) enable(); else disable();
        });

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.add(help, BorderLayout.NORTH);
        panel.add(status, BorderLayout.CENTER);
        panel.add(toggle, BorderLayout.SOUTH);

        frame.setContentPane(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        setStatus("Off", Color.GRAY);
        enable(); // try to turn on right away
    }

    private void enable() {
        if (helper != null) return;
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "powershell.exe", "-NoProfile", "-NonInteractive",
                    "-ExecutionPolicy", "Bypass", "-WindowStyle", "Hidden",
                    "-Command", HELPER_SCRIPT);
            pb.redirectErrorStream(true);
            Process p = pb.start();

            BufferedReader out = new BufferedReader(
                    new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8));
            String line = out.readLine(); // CREATED, EXISTS, or an error

            if ("CREATED".equals(line)) {
                helper = p;
                helperInput = new OutputStreamWriter(p.getOutputStream(), StandardCharsets.UTF_8);
                setStatus("ON - you can open multiple Roblox games", new Color(0, 140, 0));
                toggle.setText("Disable");
            } else if ("EXISTS".equals(line)) {
                p.destroy();
                setStatus("Roblox is already running - close it, then click Enable", new Color(200, 100, 0));
                toggle.setText("Enable");
            } else {
                p.destroy();
                setStatus("Couldn't start helper: " + line, Color.RED);
                toggle.setText("Enable");
            }
        } catch (Exception ex) {
            setStatus("Error: " + ex.getMessage(), Color.RED);
        }
    }

    private void disable() {
        if (helper == null) return;
        try {
            helperInput.write("\n"); // tells the helper to release and exit
            helperInput.flush();
        } catch (Exception ignored) {
        }
        helper.destroy();
        helper = null;
        setStatus("Off", Color.GRAY);
        toggle.setText("Enable");
    }

    private void setStatus(String text, Color color) {
        status.setText(text);
        status.setForeground(color);
    }
}
