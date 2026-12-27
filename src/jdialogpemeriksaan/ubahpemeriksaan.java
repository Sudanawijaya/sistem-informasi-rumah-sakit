/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jdialogpemeriksaan;

import Master.*;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import login.koneksi;

/**
 *
 * @author Sudana Wijaya
 */
public class ubahpemeriksaan extends java.awt.Dialog {
    Connection conn;
    /**
     * Creates new form pasien
     */
 public ubahpemeriksaan(java.awt.Frame parent, boolean modal,
    String idpemeriksaan,
    String iddokter, String namadokter,
    String idpasien, String namapasien,
    String diagnosa, String tanggal, String hasil) {

    super(parent, modal);
    initComponents();

    koneksi k = new koneksi();
    conn = k.getConnection();
    
    loadComboDiagnosa();
    loadComboDokter();
    tambahListenerDiagnosa();
    tambahActionListenerDokter();
    tambahActionListenerCariPasien();
    
    // Set field nilai ke form ubah
    id_pemeriksaan.setText(idpemeriksaan);
    combo_id_dokter.setSelectedItem(iddokter);
    text_nama_dokter.setText(namadokter);
    text_id_pasien.setText(idpasien);
    text_nama_pasien.setText(namapasien);
    combo_diagnosa.setSelectedItem(diagnosa);
    text_tanggal.setDate(java.sql.Date.valueOf(tanggal)); // pastikan format tanggal sesuai (yyyy-MM-dd)
    text_hasil.setText(hasil);
}


   
        public void updateDatapemeriksaan() {
    try {
        String sql = "UPDATE pemeriksaan SET id_dokter=?, nama_dokter=?, id_pasien=?, nama_pasien=?, diagnosa=?, tanggal_periksa=?, hasil=? WHERE id_pemeriksaan=?";
        PreparedStatement pst = conn.prepareStatement(sql);

        // Ambil data dari form
        String idpemeriksaan = id_pemeriksaan.getText().trim(); // pastikan kamu punya field ini
        String iddokter = combo_id_dokter.getSelectedItem().toString().trim();
        String namadokter = text_nama_dokter.getText().trim();
        String idpasien = text_id_pasien.getText().trim();
        String namapasien = text_nama_pasien.getText().trim();
        String diagnosa = combo_diagnosa.getSelectedItem().toString().trim();
        java.util.Date utilDate = text_tanggal.getDate(); // dari JDateChooser
        java.sql.Date tanggal = new java.sql.Date(utilDate.getTime());
        String hasil = text_hasil.getText().trim();

        // Set parameter ke prepared statement
        pst.setString(1, iddokter);
        pst.setString(2, namadokter);
        pst.setString(3, idpasien);
        pst.setString(4, namapasien);
        pst.setString(5, diagnosa);
        pst.setDate(6, tanggal);
        pst.setString(7, hasil);
        pst.setString(8, idpemeriksaan); // untuk WHERE

        pst.executeUpdate();

        JOptionPane.showMessageDialog(null, "Data pemeriksaan berhasil diperbarui!");
        dispose(); // Tutup dialog setelah berhasil update

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengubah data pemeriksaan: " + e.getMessage());
    }
}

    
    private void loadTabelPemeriksaan() {
    try {
        String sql = "SELECT * FROM pemeriksaan";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Pemeriksaan");
        model.addColumn("ID Dokter");
        model.addColumn("Nama Dokter");
        model.addColumn("ID Pasien");
        model.addColumn("Nama Pasien");
        model.addColumn("Diagnosa");
        model.addColumn("Tanggal Periksa");
        model.addColumn("Hasil");
        
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_pemeriksaan"),
                rs.getString("id_dokter"),
                rs.getString("nama_dokter"),
                rs.getString("id_pasien"),
                rs.getString("nama_pasien"),
                rs.getString("diagnosa"),
                rs.getString("tanggal_periksa"),
                rs.getString("hasil")
            });
        }


        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data Pemeriksaan: " + e.getMessage());
    }
}
    private void loadComboDokter() {
    try {
        combo_id_dokter.removeAllItems(); // Bersihkan isi combo box

        // Tambahkan placeholder sebagai pilihan default
        combo_id_dokter.addItem("-- Pilih ID Dokter --");

        String sql = "SELECT id_dokter FROM dokter";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        // Tambahkan setiap id_dokter yang ditemukan ke combo box
        while (rs.next()) {
            combo_id_dokter.addItem(rs.getString("id_dokter"));
        }

        combo_id_dokter.setSelectedIndex(0); // Set default ke placeholder
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat combo ID Dokter: " + e.getMessage());
    }
}
     private void loadComboDiagnosa() {
    try {
        combo_diagnosa.removeAllItems(); // Bersihkan isi combo box

        // Tambahkan pilihan tetap
        combo_diagnosa.addItem("-- Pilih Diagnosa --");
        combo_diagnosa.addItem("Ringan");
        combo_diagnosa.addItem("Berat");

        combo_diagnosa.setSelectedIndex(0); // Set default ke placeholder
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat combo Diagnosa: " + e.getMessage());
    }
}
    private String generateIDPemeriksaan() {
    // Contoh ID: PAS-YYYYMMDD-001 (misalnya PAS-20230511-001)
    // Ambil tanggal hari ini
    String sql = "SELECT id_pemeriksaan FROM pemeriksaan WHERE id_pemeriksaan LIKE 'PRS-%' ORDER BY id_pemeriksaan DESC LIMIT 1";
    try {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        if (rs.next()) {
            // Ambil angka terakhir
            String lastID = rs.getString("id_pemeriksaan"); // contoh: PAS-007
            int lastNumber = Integer.parseInt(lastID.substring(4)); // ambil angka setelah 'PAS-'
            lastNumber++; // tambah 1
            return "PRS-" + String.format("%03d", lastNumber);
        } else {
            return "PRS-001"; // jika belum ada data
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal menghasilkan ID: " + e.getMessage());
    }
    return null;
}
    private void clearForm() {
    id_pemeriksaan.setText("");
    combo_id_dokter.setSelectedIndex(0);
    text_nama_dokter.setText("");
    text_id_pasien.setText("");
    text_nama_pasien.setText(""); // atau ke 0 jika kamu mau default
    combo_diagnosa.setSelectedIndex(0);
    text_tanggal.setCalendar(null);
    text_hasil.setText("");
}
    private void setButtonState(boolean tambah, boolean simpan, boolean ubah, boolean hapus, boolean batal) {
    btn_tambah.setEnabled(tambah);
}
    private void setInputState(boolean aktif) {
    id_pemeriksaan.setEnabled(aktif);
    combo_id_dokter.setEnabled(aktif); // ID selalu tidak bisa diubah
    text_nama_dokter.setEnabled(aktif);
    text_id_pasien.setEnabled(aktif);
    text_nama_pasien.setEnabled(aktif);
    combo_diagnosa.setEnabled(aktif);
    text_tanggal.setEnabled(aktif);
    text_hasil.setEnabled(aktif);
}

    private void tambahActionListenerDokter() {
    combo_id_dokter.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            String idDokter = combo_id_dokter.getSelectedItem().toString();
            try {
                String sql = "SELECT nama_dokter FROM dokter WHERE id_dokter = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, idDokter);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    text_nama_dokter.setText(rs.getString("nama_dokter"));
                } else {
                    text_nama_dokter.setText("");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Gagal mengambil nama dokter: " + e.getMessage());
            }
        }
    });
}
    private void tambahActionListenerCariPasien() {
    btn_cari_pasien.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            String idPasien = text_id_pasien.getText();
            try {
                String sql = "SELECT nama_pasien FROM pasien WHERE id_pasien = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, idPasien);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    text_nama_pasien.setText(rs.getString("nama_pasien"));
                } else {
                    JOptionPane.showMessageDialog(null, "Pasien tidak ditemukan.");
                    text_nama_pasien.setText("");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error saat mencari pasien: " + e.getMessage());
            }
        }
    });
}

    private void tambahListenerDiagnosa() {
    combo_diagnosa.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            String diagnosa = combo_diagnosa.getSelectedItem().toString();
            if (diagnosa.equalsIgnoreCase("Ringan")) {
                text_hasil.setText("Rawat Jalan");
            } else if (diagnosa.equalsIgnoreCase("Berat")) {
                text_hasil.setText("Rawat Inap");
            } else {
                text_hasil.setText("");
            }
        }
    });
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
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        combo_id_dokter = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        id_pemeriksaan = new javax.swing.JTextField();
        btn_tambah = new javax.swing.JButton();
        btn_cari_pasien = new javax.swing.JButton();
        text_hasil = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        text_id_pasien = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        text_tanggal = new com.toedter.calendar.JDateChooser();
        text_nama_pasien = new javax.swing.JTextField();
        text_nama_dokter = new javax.swing.JTextField();
        combo_diagnosa = new javax.swing.JComboBox<>();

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
        jLabel13.setText("DATA PEMERIKSAAN");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 40, -1, -1));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1040, 130));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText(":");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 200, 10, 30));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("ID DOKTER");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 110, 30));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Nama Dokter");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 100, 30));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Nama Pasien");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, 120, 30));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText(":");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, 0, 30));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText(":");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 320, 10, 30));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText(":");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, -1, 30));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText(":");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, -1, 30));

        combo_id_dokter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo_id_dokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_id_dokterActionPerformed(evt);
            }
        });
        jPanel2.add(combo_id_dokter, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, 270, 30));

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setText("ID Pemeriksaan");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 130, 30));

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText(":");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 250, 10, 30));

        id_pemeriksaan.setEditable(false);
        id_pemeriksaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_pemeriksaanActionPerformed(evt);
            }
        });
        jPanel2.add(id_pemeriksaan, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, 270, 30));

        btn_tambah.setText("SIMPAN");
        btn_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tambahActionPerformed(evt);
            }
        });
        jPanel2.add(btn_tambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 90, 40));

        btn_cari_pasien.setText("Cari");
        btn_cari_pasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cari_pasienActionPerformed(evt);
            }
        });
        jPanel2.add(btn_cari_pasien, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 280, 80, 30));

        text_hasil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_hasilActionPerformed(evt);
            }
        });
        jPanel2.add(text_hasil, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 250, 280, 30));
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 480, 1040, -1));

        jLabel16.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel16.setText("ID Pasien");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 120, 30));

        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel17.setText(":");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, 10, 30));

        text_id_pasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_id_pasienActionPerformed(evt);
            }
        });
        jPanel2.add(text_id_pasien, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 180, 30));

        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel18.setText("ID Pemeriksaan");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 130, 30));

        jLabel20.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel20.setText("Diagnosa");
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 170, 130, 30));

        jLabel21.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel21.setText("Hasil");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 250, 130, 30));

        jLabel23.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel23.setText("Tanggal Periksa");
        jPanel2.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 210, 130, 30));

        jLabel19.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel19.setText(":");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 10, 30));

        jLabel22.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel22.setText(":");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 210, 10, 30));

        jLabel24.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel24.setText(":");
        jPanel2.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 170, 10, 30));
        jPanel2.add(text_tanggal, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 210, 280, 30));

        text_nama_pasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_nama_pasienActionPerformed(evt);
            }
        });
        jPanel2.add(text_nama_pasien, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 320, 270, 30));

        text_nama_dokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_nama_dokterActionPerformed(evt);
            }
        });
        jPanel2.add(text_nama_dokter, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 240, 270, 30));

        combo_diagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_diagnosaActionPerformed(evt);
            }
        });
        jPanel2.add(combo_diagnosa, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 170, 280, 30));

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

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
    try {
        // Validasi inputan
        if (combo_id_dokter.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "ID Dokter harus dipilih!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (text_nama_dokter.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Dokter tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (text_id_pasien.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID Pasien tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (text_nama_pasien.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Pasien tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (combo_diagnosa.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Diagnosa harus dipilih!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (text_tanggal.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Tanggal pemeriksaan tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (text_hasil.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hasil pemeriksaan tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Ambil data dari form
        String idpemeriksaan = id_pemeriksaan.getText(); // pastikan ada text field ini di form
        String iddokter = combo_id_dokter.getSelectedItem().toString();
        String namadokter = text_nama_dokter.getText();
        String idpasien = text_id_pasien.getText();
        String namapasien = text_nama_pasien.getText();
        String diagnosa = combo_diagnosa.getSelectedItem().toString();
        String tanggal = new SimpleDateFormat("yyyy-MM-dd").format(text_tanggal.getDate());
        String hasil = text_hasil.getText();
        updateDatapemeriksaan();

        // Query Update
        String sql = "UPDATE pemeriksaan SET id_dokter=?, nama_dokter=?, id_pasien=?, nama_pasien=?, diagnosa=?, tanggal_periksa=?, hasil=? WHERE id_pemeriksaan=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, iddokter);
        pst.setString(2, namadokter);
        pst.setString(3, idpasien);
        pst.setString(4, namapasien);
        pst.setString(5, diagnosa);
        pst.setString(6, tanggal);
        pst.setString(7, hasil);
        pst.setString(8, idpemeriksaan);

        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Data pemeriksaan berhasil diperbarui.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        this.dispose(); // Tutup form setelah update

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_btn_tambahActionPerformed

    private void combo_diagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_diagnosaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combo_diagnosaActionPerformed

    private void text_nama_dokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_nama_dokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_nama_dokterActionPerformed

    private void text_nama_pasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_nama_pasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_nama_pasienActionPerformed

    private void text_id_pasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_id_pasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_id_pasienActionPerformed

    private void text_hasilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_hasilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_hasilActionPerformed

    private void btn_cari_pasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cari_pasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_cari_pasienActionPerformed

    private void id_pemeriksaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_pemeriksaanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_id_pemeriksaanActionPerformed

    private void combo_id_dokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_id_dokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combo_id_dokterActionPerformed

    /**
     * @param args the command line arguments
     */
//    public static void main(String args[]) {
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                ubahpemeriksaan dialog = new ubahpemeriksaan(new java.awt.Frame(), true);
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
    private javax.swing.JButton btn_cari_pasien;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JComboBox<String> combo_diagnosa;
    private javax.swing.JComboBox<String> combo_id_dokter;
    private javax.swing.JTextField id_pemeriksaan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField text_hasil;
    private javax.swing.JTextField text_id_pasien;
    private javax.swing.JTextField text_nama_dokter;
    private javax.swing.JTextField text_nama_pasien;
    private com.toedter.calendar.JDateChooser text_tanggal;
    // End of variables declaration//GEN-END:variables
}
