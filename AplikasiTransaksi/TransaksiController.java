import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class TransaksiController {
    private TransaksiView view;
    private TransaksiModel model;

    public TransaksiController(TransaksiView view, TransaksiModel model) {
        this.view = view;
        this.model = model;

        // Pasang listener dari View ke logika di Controller
        this.view.addHitungTotalListener(new HitungTotalAction());
        this.view.addBayarListener(new BayarAction());
        this.view.addResetListener(new ResetAction());
    }

    // Logika Tombol Hitung Total
    class HitungTotalAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                model.setHarga(Double.parseDouble(view.txtHarga.getText()));
                model.setJumlah(Integer.parseInt(view.txtJumlah.getText()));
                
                double total = model.hitungTotal();
                view.txtTotal.setText(String.valueOf(total));
            } catch (NumberFormatException ex) {
                view.tampilkanPesan("Input Harga atau Jumlah harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Logika Tombol Bayar
    class BayarAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                model.setNamaBarang(view.txtNamaBarang.getText());
                model.setBayar(Double.parseDouble(view.txtBayar.getText()));
                
                double total = model.hitungTotal();
                double bayar = model.getBayar();

                if (bayar < total) {
                    view.tampilkanPesan("Uang pembayaran kurang!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    view.txtKembalian.setText("");
                } else {
                    double kembalian = model.hitungKembalian();
                    view.txtKembalian.setText(String.valueOf(kembalian));
                    
                    String struk = "Transaksi Sukses!\n" +
                                   "Barang: " + model.getNamaBarang() + "\n" +
                                   "Total: Rp " + total + "\n" +
                                   "Bayar: Rp " + bayar + "\n" +
                                   "Kembalian: Rp " + kembalian;
                    view.tampilkanPesan(struk, "Struk Pembelian", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                view.tampilkanPesan("Hitung total belanja dulu dan pastikan input bayar berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Logika Tombol Reset
    class ResetAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.resetForm();
        }
    }

    // Main method untuk menjalankan aplikasi
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                TransaksiView view = new TransaksiView();
                TransaksiModel model = new TransaksiModel();
                new TransaksiController(view, model);
                
                view.setVisible(true);
            }
        });
    }
}
