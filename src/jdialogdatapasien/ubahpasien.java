/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jdialogdatapasien;
import Master.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import login.koneksi;
import login.menu_itama;

/**
 *
 * @author Sudana Wijaya
 */
public class ubahpasien extends java.awt.Dialog {
    Connection conn;


    /**
     * Creates new form 
     */
   public ubahpasien(java.awt.Frame parent, boolean modal,
                 String id, String nama , String umur,
                 String jk, String alamat) {
        super(parent, modal);
        initComponents();

        
        koneksi k = new koneksi(); // buat objek dari class koneksi
        conn = k.getConnection();  // ambil objek Connection-nya

        loadTabelPasien(); 
        loadComboPasien();
        
        text_pasien.setText(id);
        text_nama_pasien.setText(nama);
        text_umur.setText(umur);
        combo_jenis_kelamin.setSelectedItem(jk);
        text_alamat.setText(alamat);

        text_pasien.setEditable(false); // ID tidak boleh diubah
   }
   

    public void updateDataPasien() {
    try {
        String sql = "UPDATE pasien SET nama_pasien=?, umur=?, jenis_kelamin=?, alamat=? WHERE id_pasien=?";
        Statement stmt = conn.createStatement();
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, text_nama_pasien.getText());
        pst.setString(2, text_umur.getText());
        pst.setString(3, combo_jenis_kelamin.getSelectedItem().toString());
        pst.setString(4, text_alamat.getText());
        pst.setString(5, text_pasien.getText());

        pst.executeUpdate();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengubah data Pasien: " + e.getMessage());
    }
} 
   
    private void loadTabelPasien() {
    try {
        String sql = "SELECT * FROM pasien";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Pasien");
        model.addColumn("Nama Pasien");
        model.addColumn("Umur");
        model.addColumn("Jenis Kelamin");
        model.addColumn("Alamat");       

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_pasien"),
                rs.getString("nama_pasien"),
                rs.getString("umur"),
                rs.getString("jenis_kelamin"),
                rs.getString("alamat")
            });
        }

//        tabel_dokter.setModel(model);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data pasien: " + e.getMessage());
    }

}

private void loadComboPasien() {
    try {
        combo_jenis_kelamin.removeAllItems(); // Bersihkan isi combo box

        // Tambahkan pilihan tetap
        combo_jenis_kelamin.addItem("-- Pilih Jenis Kelamin --");
        combo_jenis_kelamin.addItem("Laki-laki");
        combo_jenis_kelamin.addItem("Perempuan");

        combo_jenis_kelamin.setSelectedIndex(0); // Set default ke placeholder
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat combo pasien: " + e.getMessage());
    }
}


   private String generateIDPasien() {
    // Contoh ID: PAS-YYYYMMDD-001 (misalnya PAS-20230511-001)
    // Ambil tanggal hari ini
    String sql = "SELECT id_pasien FROM pasien WHERE id_pasien LIKE 'PAS-%' ORDER BY id_pasien DESC LIMIT 1";
    try {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        if (rs.next()) {
            // Ambil angka terakhir
            String lastID = rs.getString("id_pasien"); // contoh: PAS-007
            int lastNumber = Integer.parseInt(lastID.substring(4)); // ambil angka setelah 'PAS-'
            lastNumber++; // tambah 1
            return "PAS-" + String.format("%03d", lastNumber);
        } else {
            return "PAS-001"; // jika belum ada data
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal menghasilkan ID: " + e.getMessage());
    }
    return null;
}
   private void clearForm() {
    text_pasien.setText("");
    text_nama_pasien.setText("");
    text_umur.setText("");
    combo_jenis_kelamin.setSelectedIndex(0); // atau ke 0 jika kamu mau default
    text_alamat.setText("");
}
   private void setButtonState(boolean tambah, boolean simpan, boolean ubah, boolean hapus, boolean batal) {
    btn_simpan.setEnabled(simpan);
}
private void setInputState(boolean aktif) {
    text_pasien.setEnabled(false); // ID selalu tidak bisa diubah
    text_nama_pasien.setEnabled(aktif);
    text_umur.setEnabled(aktif);
    text_alamat.setEnabled(aktif);
    combo_jenis_kelamin.setEnabled(aktif);
}

public void setData(String id, String nama, String telepon, String jk, String alamat, String spesialis, String biaya) {
    text_pasien.setText("");
    text_nama_pasien.setText("");
    text_umur.setText("");
    combo_jenis_kelamin.setSelectedIndex(0); // atau ke 0 jika kamu mau default
    text_alamat.setText("");
}



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        text_nama_pasien = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        text_pasien = new javax.swing.JTextField();
        btn_simpan = new javax.swing.JButton();
        text_umur = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        text_alamat = new javax.swing.JTextArea();
        combo_jenis_kelamin = new javax.swing.JComboBox<>();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                closeDialog(evt);
            }
        });

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 255, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("jLabel1");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 310, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Gambar/logo_rumahsakit.png"))); // NOI18N
        jLabel2.setText("jLabel2");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 110, -1));

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel13.setText("UBAH DATA PASIEN");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 40, -1, -1));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1040, 130));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText(":");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 200, 10, 30));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("ALAMAT");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 160, 80, 30));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Nama Pasien");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 110, 30));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("UMUR");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 80, 30));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("JENIS KELAMIN");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 120, 30));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText(":");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, 0, 30));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText(":");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, 10, 30));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText(":");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, -1, 30));

        text_nama_pasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_nama_pasienActionPerformed(evt);
            }
        });
        jPanel2.add(text_nama_pasien, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, 270, 30));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText(":");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, -1, 30));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText(":");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 160, 10, 30));

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setText("ID Pasien");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 80, 30));

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText(":");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 10, 30));

        text_pasien.setEnabled(false);
        text_pasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_pasienActionPerformed(evt);
            }
        });
        jPanel2.add(text_pasien, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, 270, 30));

        btn_simpan.setText("SIMPAN");
        btn_simpan.setToolTipText("");
        btn_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_simpanActionPerformed(evt);
            }
        });
        jPanel2.add(btn_simpan, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, 90, 40));

        text_umur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_umurActionPerformed(evt);
            }
        });
        jPanel2.add(text_umur, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 240, 270, 30));
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 660, 1040, -1));

        text_alamat.setColumns(20);
        text_alamat.setRows(5);
        jScrollPane3.setViewportView(text_alamat);

        jPanel2.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 170, 270, 150));

        jPanel2.add(combo_jenis_kelamin, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 270, 30));

        add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Closes the dialog
     */
    private void closeDialog(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_closeDialog
        setVisible(false);
        dispose();
    }//GEN-LAST:event_closeDialog

    private void text_nama_pasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_nama_pasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_nama_pasienActionPerformed

    private void text_pasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_pasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_pasienActionPerformed

    private void text_umurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_umurActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_umurActionPerformed

    private void btn_simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_simpanActionPerformed
        // TODO add your handling code here:
    try {
    // Validasi satu per satu
    if (text_nama_pasien.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nama pasien tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (text_umur.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Umur tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (combo_jenis_kelamin.getSelectedIndex() == 0) {
    JOptionPane.showMessageDialog(this, "Jenis kelamin harus dipilih!", "Peringatan", JOptionPane.WARNING_MESSAGE);
    return;
}
    if (text_alamat.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Alamat tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    if (text_pasien.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "ID dokter tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Jika semua validasi lolos, lanjut update
    String sql = "UPDATE pasien SET nama_pasien=?, umur=?, jenis_kelamin=?, alamat=? WHERE id_pasien=?";
    PreparedStatement pst = conn.prepareStatement(sql);
    pst.setString(1, text_nama_pasien.getText());
    pst.setString(2, text_umur.getText());
    pst.setString(3, combo_jenis_kelamin.getSelectedItem().toString());
    pst.setString(4, text_alamat.getText());
    pst.setString(5, text_pasien.getText());

    pst.executeUpdate();

    JOptionPane.showMessageDialog(this, "Data berhasil diperbarui.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
    this.dispose(); // tutup dialog setelah update

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}

    }                                          

    private void btn_keluarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        // TODO add your handling code here:
    int response = JOptionPane.showConfirmDialog(
        this, 
        "Apakah Anda yakin ingin keluar?", 
        "Konfirmasi Keluar", 
        JOptionPane.YES_NO_OPTION, 
        JOptionPane.QUESTION_MESSAGE
    );

    if (response == JOptionPane.YES_OPTION) {
        // Jika pengguna memilih 'Yes', tutup JDialog
        this.dispose();
    }
    }//GEN-LAST:event_btn_simpanActionPerformed

    // Event handler untuk ubah data pasien
                                                                                      

//    private void btn_cariActionPerformed(java.awt.event.ActionEvent evt) {                                         
//        // TODO add your handling code here:
//    }                                        
//
    /**
     * @param args the command line arguments
     */
//    public static void main(String args[]) {
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                ubahpasien dialog = new ubahpasien(new java.awt.Frame(), true);
//                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
//                    public void windowClosing(java.awt.event.WindowEvent e) {
//                        System.exit(0);
//                    }
//                });
//                dialog.setVisible(true);
//            }
//        });
//    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_simpan;
    private javax.swing.JComboBox<String> combo_jenis_kelamin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea text_alamat;
    private javax.swing.JTextField text_nama_pasien;
    private javax.swing.JTextField text_pasien;
    private javax.swing.JTextField text_umur;
    // End of variables declaration//GEN-END:variables

    private void refreshTable() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    private void refreshCombo() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    private void refreshComboJenisKelamin() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
