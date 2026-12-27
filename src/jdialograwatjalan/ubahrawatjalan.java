/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jdialograwatjalan;

import transaksi.*;
import Master.*;
import java.awt.event.ActionListener;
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
public class ubahrawatjalan extends java.awt.Dialog {
    Connection conn;
    /**
     * Creates new form pasien
     */
    public ubahrawatjalan(java.awt.Frame parent, boolean modal, String idRawatjalan) {
        super(parent, modal);
        initComponents();
        koneksi k = new koneksi(); // buat objek dari class koneksi
        conn = k.getConnection();  // ambil objek Connection-nya
        
        loadTabelRawatjalan(); 
        loadComboJenisPembayaran();
        
        loadDataRawatJalan(idRawatjalan);
        text_rawat_jalan.setText(idRawatjalan); // tampilkan ID
        text_rawat_jalan.setEditable(false); // disable edit
        
        try {
        Connection conn = koneksi.getKoneksi();
        String sql = "SELECT * FROM rawat_jalan WHERE id_rawat_jalan = ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, idRawatjalan);
        ResultSet rs = pst.executeQuery();

        if (!rs.next()) {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }

        text_pasien.setText(rs.getString("id_pasien"));
        text_obat.setText(rs.getString("kode_obat"));
  

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        text_tanggal_periksa.setDate(sdf.parse(rs.getString("tanggal_periksa")));
  


        text_total_biaya.setText(rs.getString("total_biaya"));

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
    }
    }
    
    private void loadComboJenisPembayaran() {
    try {
        combo_jenis_pembayaran.removeAllItems(); // Bersihkan isi combo box

        // Tambahkan pilihan tetap
        combo_jenis_pembayaran.addItem("-- Pilih Jenis Pembayaran --");
        combo_jenis_pembayaran.addItem("BPJS");
        combo_jenis_pembayaran.addItem("Umum");
        combo_jenis_pembayaran.addItem("Asuransi");

        combo_jenis_pembayaran.setSelectedIndex(0); // Set default ke placeholder
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat jenis pembayaran: " + e.getMessage());
    }
}
    public void loadDataRawatJalan(String idRawatJalan) {
    try {
        Connection conn = new koneksi().getConnection();
        String sql = "SELECT id_rawat_jalan, id_pasien, nama_pasien, " +
                     "id_dokter, nama_dokter, biaya_dokter, spesialis, " +
                     "kode_obat, nama_obat, harga_obat, " +
                     "tanggal_periksa, jenis_pembayaran, total_biaya " +
                     "FROM rawat_jalan " +
                     "WHERE id_rawat_jalan = ?";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, idRawatJalan);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            text_pasien.setText(rs.getString("id_pasien"));
            text_nama_pasien.setText(rs.getString("nama_pasien"));
            text_dokter.setText(rs.getString("id_dokter"));
            text_nama_dokter.setText(rs.getString("nama_dokter"));
            text_biaya_dokter.setText(rs.getString("biaya_dokter"));
            text_spesialis.setText(rs.getString("spesialis"));
            text_obat.setText(rs.getString("kode_obat"));
            text_nama_obat.setText(rs.getString("nama_obat"));
            text_harga_obat.setText(rs.getString("harga_obat"));
            text_total_biaya.setText(rs.getString("total_biaya"));
            combo_jenis_pembayaran.setSelectedItem(rs.getString("jenis_pembayaran"));

            // Tanggal periksa
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            text_tanggal_periksa.setDate(sdf.parse(rs.getString("tanggal_periksa")));
        } else {
            JOptionPane.showMessageDialog(this, "Data rawat jalan tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
            this.dispose();
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        e.printStackTrace();
    }
}

    private void loadTabelRawatjalan() {
    try {
        String sql = "SELECT * FROM rawat_jalan";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Rawat Jalan");
        model.addColumn("Nama Pasien");
        model.addColumn("Nama Dokter");
        model.addColumn("Biaya Dokter");
        model.addColumn("Nama Obat");
        model.addColumn("Harga Obat");
        model.addColumn("Tanggal Periksa");
        model.addColumn("Total Biaya");
        
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_rawat_jalan"),
                rs.getString("nama_pasien"),
                rs.getString("nama_dokter"),
                rs.getString("biaya_dokter"),
                rs.getString("nama_obat"),
                rs.getString("harga_obat"),
                rs.getString("tanggal_periksa"),
                rs.getString("total_biaya")
            });
        }

       
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data Rawat Jalan: " + e.getMessage());
    }
}
    
    private String generateIDRawatjalan() {
    // Contoh ID: PAS-YYYYMMDD-001 (misalnya PAS-20230511-001)
    // Ambil tanggal hari ini
    String sql = "SELECT id_rawat_jalan FROM rawat_jalan WHERE id_rawat_jalan LIKE 'RJL-%' ORDER BY id_rawat_jalan DESC LIMIT 1";
    try {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        if (rs.next()) {
            // Ambil angka terakhir
            String lastID = rs.getString("id_rawat_jalan"); // contoh: PAS-007
            int lastNumber = Integer.parseInt(lastID.substring(4)); // ambil angka setelah 'PAS-'
            lastNumber++; // tambah 1
            return "RJL-" + String.format("%03d", lastNumber);
        } else {
            return "RJL-001"; // jika belum ada data
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal menghasilkan ID: " + e.getMessage());
    }
    return null;
}
    private void clearForm() {
    text_rawat_jalan.setText("");
    text_pasien.setText("");
    text_nama_pasien.setText("");
    text_dokter.setText("");
    text_nama_dokter.setText("");
    text_biaya_dokter.setText("");
    text_spesialis.setText("");
    text_obat.setText("");
    text_nama_obat.setText("");
    text_harga_obat.setText("");
    text_tanggal_periksa.setDate(null);
    combo_jenis_pembayaran.setSelectedIndex(0); // reset ke opsi awal
    text_total_biaya.setText("");
    

    // Optional: kembalikan fokus ke field awal
    text_pasien.requestFocus();
}

   
    private void cariPasien() {
    String idPasien = text_pasien.getText();
    try {
        String sql = "SELECT p.nama_pasien, d.id_dokter, d.nama_dokter, d.biaya, d.spesialis, pm.tanggal_periksa " +
                     "FROM pemeriksaan pm " +
                     "JOIN pasien p ON pm.id_pasien = p.id_pasien " +
                     "JOIN dokter d ON pm.id_dokter = d.id_dokter " +
                     "WHERE pm.id_pasien = ? AND pm.hasil = 'Rawat Jalan'";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, idPasien);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            text_nama_pasien.setText(rs.getString("nama_pasien"));
            text_dokter.setText(rs.getString("id_dokter"));
            text_nama_dokter.setText(rs.getString("nama_dokter"));
            text_biaya_dokter.setText(rs.getString("biaya"));
            text_spesialis.setText(rs.getString("spesialis"));
            text_tanggal_periksa.setDate(rs.getDate("tanggal_periksa")); // asumsi kamu pakai JDateChooser
        } else {
            JOptionPane.showMessageDialog(null, "Pasien belum punya hasil Rawat Jalan!");
        }

        rs.close();
        ps.close();
        // Jangan tutup conn di sini kalau masih dipakai
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    
    private void hitungTotalBiaya() {
    try {
        double biayaDokter = Double.parseDouble(text_biaya_dokter.getText());
        double biayaobat = Double.parseDouble(text_harga_obat.getText());
        String jenisBayar = combo_jenis_pembayaran.getSelectedItem().toString();

        double total = 0;
        if (jenisBayar.equalsIgnoreCase("BPJS")) {
            total = 0;
        } else if (jenisBayar.equalsIgnoreCase("Umum") || jenisBayar.equalsIgnoreCase("Asuransi")) {
            total = biayaDokter + biayaobat;
        }

        text_total_biaya.setText(String.valueOf(total));
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Pastikan biaya dokter dan obat terisi!");
    }
}
    private void cariObat() {
    String idobat = text_obat.getText();
    try {
        String sql = "SELECT nama_obat, harga_obat FROM obat WHERE kode_obat = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, idobat);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            text_nama_obat.setText(rs.getString("nama_obat"));
            text_harga_obat.setText(rs.getString("harga_obat"));
        } else {
            JOptionPane.showMessageDialog(null, "Data ruangan tidak ditemukan.");
        }

        rs.close();
        ps.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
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
        text_pasien = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        text_rawat_jalan = new javax.swing.JTextField();
        btn_tambah = new javax.swing.JButton();
        text_nama_obat = new javax.swing.JTextField();
        btn_hitung = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        text_nama_pasien = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        text_spesialis = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        text_dokter = new javax.swing.JTextField();
        text_biaya_dokter = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jTextField11 = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        text_nama_dokter = new javax.swing.JTextField();
        btn_cari_obat = new javax.swing.JButton();
        text_obat = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        text_tanggal_periksa = new com.toedter.calendar.JDateChooser();
        jLabel29 = new javax.swing.JLabel();
        btn_cari_pasien = new javax.swing.JButton();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        text_harga_obat = new javax.swing.JTextField();
        text_total_biaya = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        combo_jenis_pembayaran = new javax.swing.JComboBox<>();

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
        jLabel13.setText("UBAH RAWAT JALAN");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 40, -1, -1));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1410, 130));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText(":");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 200, 10, 30));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("ID Pasien");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 110, 30));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Nama Pasien");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 100, 30));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Spesialis");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 400, 120, 30));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText(":");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, 0, 30));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText(":");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 400, 10, 30));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText(":");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, -1, 30));

        text_pasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_pasienActionPerformed(evt);
            }
        });
        jPanel2.add(text_pasien, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, 180, 30));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText(":");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, -1, 30));

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText(":");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(1170, 280, 10, 30));

        text_rawat_jalan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_rawat_jalanActionPerformed(evt);
            }
        });
        jPanel2.add(text_rawat_jalan, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, 270, 30));

        btn_tambah.setText("SIMPAN");
        btn_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tambahActionPerformed(evt);
            }
        });
        jPanel2.add(btn_tambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 480, 90, 40));

        text_nama_obat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_nama_obatActionPerformed(evt);
            }
        });
        jPanel2.add(text_nama_obat, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 200, 280, 30));

        btn_hitung.setText("Hitung");
        btn_hitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_hitungActionPerformed(evt);
            }
        });
        jPanel2.add(btn_hitung, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 330, 90, 40));
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 520, 1040, -1));

        jLabel16.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel16.setText("ID Dokter");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 120, 30));

        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel17.setText(":");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, 10, 30));

        text_nama_pasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_nama_pasienActionPerformed(evt);
            }
        });
        jPanel2.add(text_nama_pasien, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 240, 270, 30));

        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel18.setText("ID Rawat Jalan");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 130, 30));

        jLabel20.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel20.setText("Kode Obat");
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 160, 100, 30));

        jLabel21.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel21.setText("Tanggal Periksa");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 280, 110, 30));

        jLabel23.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel23.setText("Total Biaya");
        jPanel2.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 280, 110, 30));

        jLabel19.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel19.setText(":");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 10, 30));

        jLabel22.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel22.setText(":");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 200, 10, 30));

        jLabel24.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel24.setText(":");
        jPanel2.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 160, 10, 30));

        text_spesialis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_spesialisActionPerformed(evt);
            }
        });
        jPanel2.add(text_spesialis, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 400, 270, 30));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText("Nama Dokter");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, 120, 30));

        jLabel25.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel25.setText(":");
        jPanel2.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 320, 10, 30));

        text_dokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_dokterActionPerformed(evt);
            }
        });
        jPanel2.add(text_dokter, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 270, 30));

        text_biaya_dokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_biaya_dokterActionPerformed(evt);
            }
        });
        jPanel2.add(text_biaya_dokter, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 360, 270, 30));

        jLabel26.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel26.setText("Biaya Dokter");
        jPanel2.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 120, 30));

        jTextField11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField11ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField11, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 360, 270, 30));

        jLabel27.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel27.setText(":");
        jPanel2.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 360, 10, 30));

        text_nama_dokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_nama_dokterActionPerformed(evt);
            }
        });
        jPanel2.add(text_nama_dokter, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 320, 270, 30));

        btn_cari_obat.setText("CARI");
        btn_cari_obat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cari_obatActionPerformed(evt);
            }
        });
        jPanel2.add(btn_cari_obat, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 160, 80, 30));

        text_obat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_obatActionPerformed(evt);
            }
        });
        jPanel2.add(text_obat, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 160, 190, 30));

        jLabel28.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel28.setText("Harga Obat");
        jPanel2.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 240, 110, 30));
        jPanel2.add(text_tanggal_periksa, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 280, 280, 30));

        jLabel29.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel29.setText(":");
        jPanel2.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 240, 10, 30));

        btn_cari_pasien.setText("CARI");
        btn_cari_pasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cari_pasienActionPerformed(evt);
            }
        });
        jPanel2.add(btn_cari_pasien, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 200, 80, 30));

        jLabel30.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel30.setText("Nama Obat");
        jPanel2.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 200, 110, 30));

        jLabel31.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel31.setText("Jenis Pembayaran");
        jPanel2.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 240, 130, 30));

        text_harga_obat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_harga_obatActionPerformed(evt);
            }
        });
        jPanel2.add(text_harga_obat, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 240, 280, 30));
        jPanel2.add(text_total_biaya, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 280, 160, 30));

        jLabel32.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel32.setText(":");
        jPanel2.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 280, 10, 30));

        jLabel33.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel33.setText(":");
        jPanel2.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(1170, 240, 10, 30));

        jPanel2.add(combo_jenis_pembayaran, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 240, 160, 30));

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

    private void text_pasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_pasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_pasienActionPerformed

    private void text_rawat_jalanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_rawat_jalanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_rawat_jalanActionPerformed

    private void text_nama_obatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_nama_obatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_nama_obatActionPerformed

    private void text_nama_pasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_nama_pasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_nama_pasienActionPerformed

    private void text_spesialisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_spesialisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_spesialisActionPerformed

    private void text_dokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_dokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_dokterActionPerformed

    private void text_biaya_dokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_biaya_dokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_biaya_dokterActionPerformed

    private void jTextField11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField11ActionPerformed

    private void text_nama_dokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_nama_dokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_nama_dokterActionPerformed

    private void text_obatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_obatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_obatActionPerformed

    private void text_harga_obatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_harga_obatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_harga_obatActionPerformed

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
        // TODO add your handling code here:
       try {
    // Validasi input
    if (text_pasien.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "ID Pasien tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (text_dokter.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "ID Dokter tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (text_obat.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Kode Obat tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (text_total_biaya.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Total Biaya harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (text_tanggal_periksa.getDate() == null) {
        JOptionPane.showMessageDialog(this, "Tanggal Periksa harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (combo_jenis_pembayaran.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Jenis Pembayaran harus dipilih!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Format tanggal
    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
    String tanggalPeriksa = sdf.format(text_tanggal_periksa.getDate());

    // Koneksi
    Connection conn = new koneksi().getConnection();
    String sql = "UPDATE rawat_jalan SET id_pasien=?, nama_pasien=?, id_dokter=?, nama_dokter=?, " +
                 "biaya_dokter=?, spesialis=?, kode_obat=?, nama_obat=?, harga_obat=?, " +
                 "tanggal_periksa=?, total_biaya=?, jenis_pembayaran=? " +
                 "WHERE id_rawat_jalan=?";

    PreparedStatement pst = conn.prepareStatement(sql);

    pst.setString(1, text_pasien.getText());
    pst.setString(2, text_nama_pasien.getText());
    pst.setString(3, text_dokter.getText());
    pst.setString(4, text_nama_dokter.getText());
    pst.setString(5, text_biaya_dokter.getText());
    pst.setString(6, text_spesialis.getText());
    pst.setString(7, text_obat.getText());
    pst.setString(8, text_nama_obat.getText());
    pst.setString(9, text_harga_obat.getText());
    pst.setString(10, tanggalPeriksa);
    pst.setString(11, text_total_biaya.getText());
    pst.setString(12, combo_jenis_pembayaran.getSelectedItem().toString());
    pst.setString(13, text_rawat_jalan.getText()); // id_rawat_jalan

    pst.executeUpdate();

    JOptionPane.showMessageDialog(this, "Data rawat jalan berhasil diperbarui.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
    this.dispose(); // Tutup form

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    e.printStackTrace();
}

    }//GEN-LAST:event_btn_tambahActionPerformed

    private void btn_cari_pasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cari_pasienActionPerformed
        // TODO add your handling code here:
        cariPasien();
    }//GEN-LAST:event_btn_cari_pasienActionPerformed

    private void btn_cari_obatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cari_obatActionPerformed
        // TODO add your handling code here:
        cariObat();
    }//GEN-LAST:event_btn_cari_obatActionPerformed

    private void btn_hitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_hitungActionPerformed
        // TODO add your handling code here:
        hitungTotalBiaya();
    }//GEN-LAST:event_btn_hitungActionPerformed

    /**
     * @param args the command line arguments
     */


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cari_obat;
    private javax.swing.JButton btn_cari_pasien;
    private javax.swing.JButton btn_hitung;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JComboBox<String> combo_jenis_pembayaran;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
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
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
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
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField text_biaya_dokter;
    private javax.swing.JTextField text_dokter;
    private javax.swing.JTextField text_harga_obat;
    private javax.swing.JTextField text_nama_dokter;
    private javax.swing.JTextField text_nama_obat;
    private javax.swing.JTextField text_nama_pasien;
    private javax.swing.JTextField text_obat;
    private javax.swing.JTextField text_pasien;
    private javax.swing.JTextField text_rawat_jalan;
    private javax.swing.JTextField text_spesialis;
    private com.toedter.calendar.JDateChooser text_tanggal_periksa;
    private javax.swing.JTextField text_total_biaya;
    // End of variables declaration//GEN-END:variables
}
