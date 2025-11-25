import javax.swing.*;
import java.awt.*;

public class AdminPage extends JFrame {

    public AdminPage() {
        setTitle("Admin Control");
        setSize(400, 300);
        setLayout(new GridLayout(7, 1, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Kontrol Admin", SwingConstants.CENTER);
        add(title);

        JButton aktifkanJadwal = new JButton("Aktifkan Jadwal Registrasi");
        aktifkanJadwal.addActionListener(e -> {
            MahasiswaPage.jadwalAktif = true;
            JOptionPane.showMessageDialog(this, "Jadwal registrasi diaktifkan!");
        });
        add(aktifkanJadwal);

        JButton tambahMatkul = new JButton("Tambah Matakuliah");
        tambahMatkul.addActionListener(e -> tambahMatkul());
        add(tambahMatkul);
    }

    private void tambahMatkul() {
        String kode = JOptionPane.showInputDialog("Kode Matakuliah:");
        String nama = JOptionPane.showInputDialog("Nama Matakuliah:");
        String sks = JOptionPane.showInputDialog("Jumlah SKS:");

        if (kode != null && nama != null && sks != null) {
            MahasiswaPage.dataMatkul.add(new String[]{kode, nama, sks});
            JOptionPane.showMessageDialog(this, "Matakuliah ditambahkan!");
        }
    }

    public static void main(String[] args) {
        new AdminPage().setVisible(true);
    }
}
