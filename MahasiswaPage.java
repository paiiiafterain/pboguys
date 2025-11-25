import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MahasiswaPage extends JFrame {

    public static boolean jadwalAktif = false; 
    public static ArrayList<String[]> dataMatkul = new ArrayList<>();

    private JPanel contentPanel;

    public MahasiswaPage() {
        setTitle("Portal Mahasiswa");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

// ==================== LEFT MENU ====================
JPanel leftMenu = new JPanel();
leftMenu.setPreferredSize(new Dimension(250, 0));
leftMenu.setBackground(new Color(30, 150, 150));
leftMenu.setLayout(new BoxLayout(leftMenu, BoxLayout.Y_AXIS));

leftMenu.add(button("Beranda"));
leftMenu.add(Box.createVerticalStrut(10));

JButton btnMatkul = button("Matakuliah");
btnMatkul.addActionListener(e -> showMatakuliah());
leftMenu.add(btnMatkul);
leftMenu.add(Box.createVerticalStrut(10));

leftMenu.add(button("Jadwal kuliah"));
leftMenu.add(Box.createVerticalStrut(10));

leftMenu.add(button("Hasil Studi"));
leftMenu.add(Box.createVerticalStrut(10));

leftMenu.add(button("Transkrip nilai"));
leftMenu.add(Box.createVerticalStrut(10));

JButton logout = new JButton("Log out");
logout.setBackground(Color.RED);
logout.setForeground(Color.WHITE);
leftMenu.add(logout);

add(leftMenu, BorderLayout.WEST);



        // ==================== CONTENT AREA ====================
        contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        add(contentPanel, BorderLayout.CENTER);

        showMatakuliah(); 
    }

    private JButton button(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(0, 200, 180));
        b.setForeground(Color.WHITE);
        return b;
    }

    // ==================== MATKUL PAGE LOGIC ====================
    private void showMatakuliah() {
        contentPanel.removeAll();

        if (!jadwalAktif) {
            JLabel label = new JLabel("XXX Jadwal ambil matakuliah anda masih lama XXX", SwingConstants.CENTER);
            label.setForeground(Color.RED);
            label.setFont(new Font("Arial", Font.BOLD, 16));
            contentPanel.add(label, BorderLayout.CENTER);
        } else {
            // Show table
            String[] kolom = {"Kode", "Nama Matakuliah", "SKS"};
            DefaultTableModel model = new DefaultTableModel(kolom, 0);

            for (String[] row : dataMatkul) {
                model.addRow(row);
            }

            JTable table = new JTable(model);
            contentPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        }

        revalidate();
        repaint();
    }

    // ==================== MAIN ====================
    public static void main(String[] args) {
        new MahasiswaPage().setVisible(true);
    }
}
