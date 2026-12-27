/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jdialogdokter;

import Master.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import login.koneksi;

/**
 *
 * @author Sudana Wijaya
 */
public class ubahdokter extends javax.swing.JDialog {
    Connection conn;
    /**
     * Creates new form p
     */
    public ubahdokter(java.awt.Frame parent, boolean modal,
                  String id, String nama , String telepon,
                  String jk, String alamat, String spesialis, String biaya) {
    super(parent, modal);
    initComponents();

    // Koneksi database
    koneksi k = new koneksi();
    conn = k.getConnection();

    // Load isi combo box (kalau perlu)
    loadComboDokter();

    // Isi field dengan data lama
    text_dokter.setText(id);
    text_nama_dokter.setText(nama);
    text_no_telepon.setText(telepon);
    combo_jenis_kelamin.setSelectedItem(jk);
    text_alamat.setText(alamat);
    combo_spesialis.setSelectedItem(spesialis);
    text_biaya.setText(biaya);

    text_dokter.setEditable(false); // ID tidak boleh diubah

    // Tombol simpan
    
}


    public ubahdokter(Object object, boolean b, String id, String nama, String biaya, String tipe) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void updateDataDokter() {
    try {
        String sql = "UPDATE dokter SET nama_dokter=?, telepon=?, jenis_kelamin=?, alamat=?, spesialis=?, biaya=? WHERE id_dokter=?";
        Statement stmt = conn.createStatement();
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, text_nama_dokter.getText());
        pst.setString(2, text_no_telepon.getText());
        pst.setString(3, combo_jenis_kelamin.getSelectedItem().toString());
        pst.setString(4, text_alamat.getText());
        pst.setString(5, combo_spesialis.getSelectedItem().toString());
        pst.setString(6, text_biaya.getText());
        pst.setString(7, text_dokter.getText());

        pst.executeUpdate();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengubah data dokter: " + e.getMessage());
    }
}

    private void loadTabelDokter() {
    try {
        String sql = "SELECT * FROM dokter";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Dokter");
        model.addColumn("Nama Dokter");
        model.addColumn("Telepon");
        model.addColumn("Jenis Kelamin");
        model.addColumn("Alamat");
        model.addColumn("Spesialis");
        model.addColumn("Biaya");
        

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_dokter"),
                rs.getString("nama_dokter"),
                rs.getString("telepon"),
                rs.getString("jenis_kelamin"),
                rs.getString("alamat"),
                rs.getString("spesialis"),
                rs.getString("biaya")
            });
        }

//        tabel_dokter.setModel(model);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data pasien: " + e.getMessage());
    }

}
    private void loadComboDokter() {
    try {
        // =======================
        // Jenis Kelamin
        // =======================
        combo_jenis_kelamin.removeAllItems(); // Bersihkan isi combo box
        combo_jenis_kelamin.addItem("-- Pilih Jenis Kelamin --");
        combo_jenis_kelamin.addItem("Laki-laki");
        combo_jenis_kelamin.addItem("Perempuan");
        combo_jenis_kelamin.setSelectedIndex(0);

        // =======================
        // Spesialis
        // =======================
        combo_spesialis.removeAllItems(); // Bersihkan isi combo box
        combo_spesialis.addItem("-- Pilih Spesialis --");
        combo_spesialis.addItem("Umum");
        combo_spesialis.addItem("Gigi");
        combo_spesialis.addItem("Anak");
        combo_spesialis.addItem("Kandungan");
        combo_spesialis.addItem("Saraf");
        combo_spesialis.addItem("Mata");
        // Tambahkan spesialis lainnya sesuai kebutuhan
        combo_spesialis.setSelectedIndex(0);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data combo dokter: " + e.getMessage());
    }
}
    private String generateIDokter() {
    // Contoh ID: PAS-YYYYMMDD-001 (misalnya PAS-20230511-001)
    // Ambil tanggal hari ini
    String sql = "SELECT id_dokter FROM dokter WHERE id_dokter LIKE 'DR-%' ORDER BY id_dokter DESC LIMIT 1";
    try {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        if (rs.next()) {
            // Ambil angka terakhir
            String lastID = rs.getString("id_dokter"); // contoh: PAS-007
            int lastNumber = Integer.parseInt(lastID.substring(4)); // ambil angka setelah 'PAS-'
            lastNumber++; // tambah 1
            return "DR-" + String.format("%03d", lastNumber);
        } else {
            return "DR-001"; // jika belum ada data
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal menghasilkan ID: " + e.getMessage());
    }
    return null;
}
    private void clearForm() {
    text_dokter.setText("");
    text_nama_dokter.setText("");
    text_no_telepon.setText("");
    combo_jenis_kelamin.setSelectedIndex(0); // atau ke 0 jika kamu mau default
    text_alamat.setText("");
    combo_spesialis.setSelectedIndex(0);
    text_biaya.setText("");
}
   private void setButtonState(boolean tambah, boolean simpan, boolean ubah, boolean hapus, boolean batal) {
    btn_simpan.setEnabled(simpan);
}
private void setInputState(boolean aktif) {
    text_dokter.setEnabled(false); // ID selalu tidak bisa diubah
    text_nama_dokter.setEnabled(aktif);
    text_no_telepon.setEnabled(aktif);
    combo_jenis_kelamin.setEnabled(aktif);
    text_alamat.setEnabled(aktif);
    combo_spesialis.setEnabled(aktif);
    text_biaya.setEnabled(aktif);
}
public void setData(String id, String nama, String telepon, String jk, String alamat, String spesialis, String biaya) {
    text_dokter.setText("");
    text_nama_dokter.setText("");
    text_no_telepon.setText("");
    combo_jenis_kelamin.setSelectedIndex(0); // atau ke 0 jika kamu mau default
    text_alamat.setText("");
    combo_spesialis.setSelectedIndex(0);
    text_biaya.setText("");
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
        jSeparator1 = new javax.swing.JSeparator();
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
        text_nama_dokter = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        combo_spesialis = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        text_dokter = new javax.swing.JTextField();
        btn_simpan = new javax.swing.JButton();
        text_biaya = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        text_alamat = new javax.swing.JTextArea();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        combo_jenis_kelamin = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        text_no_telepon = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();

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
        jLabel13.setText("UBAH DATA DOKTER");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 40, -1, -1));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1040, 130));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText(":");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 200, 10, 30));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Biaya");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 300, 80, 30));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Nama Dokter");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 110, 30));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Telepon");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 80, 30));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Jenis Kelamin");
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

        text_nama_dokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_nama_dokterActionPerformed(evt);
            }
        });
        jPanel2.add(text_nama_dokter, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, 270, 30));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText(":");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, -1, 30));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText(":");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 300, 10, 30));

        combo_spesialis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_spesialisActionPerformed(evt);
            }
        });
        jPanel2.add(combo_spesialis, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 250, 260, 30));

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setText("ID Dokter");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 80, 30));

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText(":");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 10, 30));

        text_dokter.setEnabled(false);
        text_dokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_dokterActionPerformed(evt);
            }
        });
        jPanel2.add(text_dokter, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, 270, 30));

        btn_simpan.setText("SIMPAN");
        btn_simpan.setToolTipText("");
        btn_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_simpanActionPerformed(evt);
            }
        });
        jPanel2.add(btn_simpan, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, 90, 40));

        text_biaya.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_biayaActionPerformed(evt);
            }
        });
        jPanel2.add(text_biaya, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 300, 260, 30));

        text_alamat.setColumns(20);
        text_alamat.setRows(5);
        jScrollPane3.setViewportView(text_alamat);

        jPanel2.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 160, 260, 80));

        jLabel16.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel16.setText("Alamat");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 160, 80, 30));

        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel17.setText(":");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 160, 10, 30));

        combo_jenis_kelamin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_jenis_kelaminActionPerformed(evt);
            }
        });
        jPanel2.add(combo_jenis_kelamin, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 270, 30));

        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel18.setText("Spesialis");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 250, 80, 30));

        jLabel19.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel19.setText(":");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 250, 10, 30));

        text_no_telepon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_no_teleponActionPerformed(evt);
            }
        });
        jPanel2.add(text_no_telepon, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 240, 270, 30));
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 1040, -1));

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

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

    private void text_nama_dokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_nama_dokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_nama_dokterActionPerformed

    private void combo_spesialisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_spesialisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combo_spesialisActionPerformed

    private void text_dokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_dokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_dokterActionPerformed

    private void text_biayaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_biayaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_biayaActionPerformed

    private void combo_jenis_kelaminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_jenis_kelaminActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combo_jenis_kelaminActionPerformed

    private void text_no_teleponActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_no_teleponActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_no_teleponActionPerformed

    private void btn_simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_simpanActionPerformed
        // TODO add your handling code here:
    try {
    // Validasi satu per satu
    if (text_nama_dokter.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nama dokter tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (text_no_telepon.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nomor telepon tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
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
    if (combo_spesialis.getSelectedIndex() == 0) {
    JOptionPane.showMessageDialog(this, "Spesialis harus dipilih!", "Peringatan", JOptionPane.WARNING_MESSAGE);
    return;
}

    if (text_biaya.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Biaya tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (text_dokter.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "ID dokter tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Jika semua validasi lolos, lanjut update
    String sql = "UPDATE dokter SET nama_dokter=?, telepon=?, jenis_kelamin=?, alamat=?, spesialis=?, biaya=? WHERE id_dokter=?";
    PreparedStatement pst = conn.prepareStatement(sql);
    pst.setString(1, text_nama_dokter.getText());
    pst.setString(2, text_no_telepon.getText());
    pst.setString(3, combo_jenis_kelamin.getSelectedItem().toString());
    pst.setString(4, text_alamat.getText());
    pst.setString(5, combo_spesialis.getSelectedItem().toString());
    pst.setString(6, text_biaya.getText());
    pst.setString(7, text_dokter.getText());

    pst.executeUpdate();

    JOptionPane.showMessageDialog(this, "Data berhasil diperbarui.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
    this.dispose(); // tutup dialog setelah update

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}

    }//GEN-LAST:event_btn_simpanActionPerformed

    /**
     * @param args the command line arguments
     */
 


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_simpan;
    private javax.swing.JComboBox<String> combo_jenis_kelamin;
    private javax.swing.JComboBox<String> combo_spesialis;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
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
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea text_alamat;
    private javax.swing.JTextField text_biaya;
    private javax.swing.JTextField text_dokter;
    private javax.swing.JTextField text_nama_dokter;
    private javax.swing.JTextField text_no_telepon;
    // End of variables declaration//GEN-END:variables

    public void setFormData(String id, String nama, String telepon, String jk, String alamat, String spesialis, String biaya) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
