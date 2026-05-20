import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TransaksiView extends JFrame {
    // Komponen GUI dibuat publik/menyediakan getter agar bisa diakses oleh Controller
    public JTextField txtNamaBarang, txtHarga, txtJumlah, txtTotal, txtBayar, txtKembalian;
    private JButton btnHitungTotal, btnBayar, btnReset;

    public TransaksiView() {
        setTitle("Aplikasi Transaksi Kasir (MVC)");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblHeader = new JLabel("SISTEM KASIR MINI", JLabel.CENTER);
        lblHeader.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblHeader, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridLayout(6, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        panelForm.add(new JLabel("Nama Barang:"));
        txtNamaBarang = new JTextField();
        panelForm.add(txtNamaBarang);

        panelForm.add(new JLabel("Harga Satuan (Rp):"));
        txtHarga = new JTextField();
        panelForm.add(txtHarga);

        panelForm.add(new JLabel("Jumlah Beli:"));
        txtJumlah = new JTextField();
        panelForm.add(txtJumlah);

        panelForm.add(new JLabel("Total Belanja (Rp):"));
        txtTotal = new JTextField();
        txtTotal.setEditable(false);
        txtTotal.setBackground(Color.LIGHT_GRAY);
        panelForm.add(txtTotal);

        panelForm.add(new JLabel("Jumlah Bayar (Rp):"));
        txtBayar = new JTextField();
        panelForm.add(txtBayar);

        panelForm.add(new JLabel("Kembalian (Rp):"));
        txtKembalian = new JTextField();
        txtKembalian.setEditable(false);
        txtKembalian.setBackground(Color.LIGHT_GRAY);
        panelForm.add(txtKembalian);

        add(panelForm, BorderLayout.CENTER);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnHitungTotal = new JButton("Hitung Total");
        btnBayar = new JButton("Bayar");
        btnReset = new JButton("Clear");

        panelTombol.add(btnHitungTotal);
        panelTombol.add(btnBayar);
        panelTombol.add(btnReset);

        add(panelTombol, BorderLayout.SOUTH);
    }

    // Method untuk menghubungkan aksi tombol ke Controller
    public void addHitungTotalListener(ActionListener listener) { btnHitungTotal.addActionListener(listener); }
    public void addBayarListener(ActionListener listener) { btnBayar.addActionListener(listener); }
    public void addResetListener(ActionListener listener) { btnReset.addActionListener(listener); }

    public void tampilkanPesan(String pesan, String judul, int jenisPesan) {
        JOptionPane.showMessageDialog(this, pesan, judul, jenisPesan);
    }

    public void resetForm() {
        txtNamaBarang.setText("");
        txtHarga.setText("");
        txtJumlah.setText("");
        txtTotal.setText("");
        txtBayar.setText("");
        txtKembalian.setText("");
        txtNamaBarang.requestFocus();
    }
}
