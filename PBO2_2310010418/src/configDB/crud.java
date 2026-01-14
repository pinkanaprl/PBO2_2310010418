/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configDB;
import java.sql.*;
import java.io.File;
import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author ASUS
 */
public class crud {
    private String database       = "db_konsultasi_hukum";
    private String username       = "root";
    private String password       = "";
    private String url            = "jdbc:mysql://localhost/"+ database;
    public Connection koneksi_db;
    public boolean validasi = false;
    
    public crud() {
        try {
            // Gunakan driver CJ untuk MySQL Connector versi 8.0 ke atas
            Class.forName("com.mysql.cj.jdbc.Driver");
            koneksi_db = DriverManager.getConnection(url, username, password);

            if (koneksi_db != null) {
                System.out.println("Berhasil Terkoneksi ke database: " + database);
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver Tidak Ditemukan! Pastikan Library MySQL Connector sudah ada.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Koneksi Gagal! Pastikan XAMPP/MySQL sudah aktif dan nama database '" + database + "' benar.");
        }
    }
    
    // ======================== CRUD USERS ========================
    public void simpanUsers(int id, String nama, String email, String pass, String hp, String role) {
    try {
        String sql = "INSERT INTO users (id_user, nama_lengkap, email, password, nomor_handphone, role) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = koneksi_db.prepareStatement(sql);
        ps.setInt(1, id);
        ps.setString(2, nama);
        ps.setString(3, email);
        ps.setString(4, pass);
        ps.setString(5, hp);
        ps.setString(6, role);
        ps.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
        } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error Simpan: " + e.getMessage());
        }
    }

    public void ubahUsers(int id, String nama, String email, String hp, String role) {
        try {
            String sql = "UPDATE users SET nama_lengkap=?, email=?, nomor_handphone=?, role=? WHERE id_user=?";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setString(1, nama); ps.setString(2, email); ps.setString(3, hp); ps.setString(4, role); ps.setInt(5, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "User Berhasil Diubah");
        } catch (SQLException e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }

     // ======================== CRUD KONSULTASI ========================
    public void simpanKonsultasi(String id, String idKlien, String idAdvokat, String jenis, String deskripsi, String tglAju, String tglKon, String jam, String status) {
    try {
        // Query disesuaikan dengan 9 kolom yang ada di database
        // Pastikan nama kolom (id_klien vs id_client) sesuai dengan database kamu
        String sql = "INSERT INTO konsultasi (id_konsultasi, id_client, id_advokat, jenis_kasus, deskripsi_masalah, tanggal_pengajuan, tanggal_konsultasi, jam_konsultasi, status_pengajuan) VALUES (?,?,?,?,?,?,?,?,?)";
        
        PreparedStatement ps = koneksi_db.prepareStatement(sql);
        
        ps.setString(1, id);
        ps.setString(2, idKlien);
        ps.setString(3, idAdvokat); // Data advokat yang dipilih dari combobox
        ps.setString(4, jenis);
        ps.setString(5, deskripsi);
        ps.setString(6, tglAju);    // Format yyyy-MM-dd
        ps.setString(7, tglKon);    // Format yyyy-MM-dd
        ps.setString(8, jam);
        ps.setString(9, status);
        
        ps.executeUpdate();
        JOptionPane.showMessageDialog(null, "Konsultasi Berhasil Disimpan");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Gagal Simpan: " + e.getMessage());
    }
}

    public void ubahStatusKonsultasi(int id, String status) {
        try {
            String sql = "UPDATE konsultasi SET status_pengajuan=? WHERE id_konsultasi=?";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setString(1, status); ps.setInt(2, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Status Konsultasi Diperbarui");
        } catch (SQLException e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
    
    public void ubahKonsultasi(String id, String idClient, String idAdvokat, String jenis, String deskripsi, String tglAju, String tglKon, String jam, String status) {
        try {
            // Query SQL Update
            String sql = "UPDATE konsultasi SET id_client=?, id_advokat=?, jenis_kasus=?, deskripsi_masalah=?, tanggal_pengajuan=?, tanggal_konsultasi=?, jam_konsultasi=?, status_pengajuan=? WHERE id_konsultasi=?";
            
            // Menggunakan PreparedStatement agar lebih aman dan rapi
            PreparedStatement perintah = koneksi_db.prepareStatement(sql);
            
            // Mengisi parameter (?) sesuai urutan di query SQL
            perintah.setString(1, idClient);
            perintah.setString(2, idAdvokat);
            perintah.setString(3, jenis);
            perintah.setString(4, deskripsi);
            perintah.setString(5, tglAju);
            perintah.setString(6, tglKon);
            perintah.setString(7, jam);
            perintah.setString(8, status);
            perintah.setString(9, id); // Parameter terakhir untuk WHERE id_konsultasi
            
            // Eksekusi
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Konsultasi Berhasil Diubah");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah: " + e.getMessage());
        }
    }
    
    public void hapusKonsultasi(String id) {
        try {
            String sql = "DELETE FROM konsultasi WHERE id_konsultasi=?";
            PreparedStatement perintah = koneksi_db.prepareStatement(sql);
            perintah.setString(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Konsultasi Berhasil Dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // ======================== CRUD JADWAL ADVOKAT ========================
    public void simpanJadwal(String idJadwal, String idAdvokat, String tanggal, int kuota) {
        try {
            String sql = "INSERT INTO jadwal_advokat (id_jadwal, id_advokat, tanggal, kuota_harian) VALUES (?, ?, ?, ?)";
            PreparedStatement perintah = koneksi_db.prepareStatement(sql);
            perintah.setString(1, idJadwal);
            perintah.setString(2, idAdvokat);
            perintah.setString(3, tanggal);
            perintah.setInt(4, kuota);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Jadwal Berhasil Disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // Method Ubah Jadwal
    public void ubahJadwal(String idJadwal, String idAdvokat, String tanggal, int kuota) {
        try {
            String sql = "UPDATE jadwal_advokat SET id_advokat=?, tanggal=?, kuota_harian=? WHERE id_jadwal=?";
            PreparedStatement perintah = koneksi_db.prepareStatement(sql);
            perintah.setString(1, idAdvokat);
            perintah.setString(2, tanggal);
            perintah.setInt(3, kuota);
            perintah.setString(4, idJadwal);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Jadwal Berhasil Diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // Method Hapus Jadwal
    public void hapusJadwal(String idJadwal) {
        try {
            String sql = "DELETE FROM jadwal_advokat WHERE id_jadwal=?";
            PreparedStatement perintah = koneksi_db.prepareStatement(sql);
            perintah.setString(1, idJadwal);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Jadwal Berhasil Dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // ======================== CRUD ADVOKAT ========================
    public void simpanAdvokat(String id, String nama, String hp) {
        try {
            // Cek apakah ID Advokat sudah ada
            String sqlCek = "SELECT * FROM advokat WHERE id_advokat = ?";
            PreparedStatement perintahCek = koneksi_db.prepareStatement(sqlCek);
            perintahCek.setString(1, id);
            ResultSet data = perintahCek.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "ID Advokat sudah terdaftar!");
            } else {
                // Jika belum ada, simpan data baru
                String sqlSimpan = "INSERT INTO advokat (id_advokat, nama_advokat, nomor_handphone) VALUES (?, ?, ?)";
                PreparedStatement perintahSimpan = koneksi_db.prepareStatement(sqlSimpan);
                perintahSimpan.setString(1, id);
                perintahSimpan.setString(2, nama);
                perintahSimpan.setString(3, hp);
                perintahSimpan.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data Advokat Berhasil Disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahAdvokat(String id, String nama, String hp){
        try {
            // Sesuaikan nama tabel dan kolom dengan database kamu
            String sqlUbah = "UPDATE advokat SET nama_advokat = '"+nama+"', nomor_handphone = '"+hp+"' WHERE id_advokat = '"+id+"'";
            
            // Pastikan variabel 'koneksi' sesuai dengan deklarasi di atas (bisa 'koneksi' atau 'koneksi_db')
            Statement ubah = koneksi_db.createStatement();
            ubah.execute(sqlUbah);
            
            JOptionPane.showMessageDialog(null, "Data Advokat berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusAdvokat(String id){
        try {
            // Sesuaikan nama tabel dan kolom dengan database kamu
            String sqlHapus = "DELETE FROM advokat WHERE id_advokat = '"+id+"'";
            
            Statement hapus = koneksi_db.createStatement();
            hapus.execute(sqlHapus);
            
            JOptionPane.showMessageDialog(null, "Data Advokat berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // ==========================================
    //           CRUD PEMBAYARAN
    // ==========================================
    
    public void simpanPembayaran(String id, String idKonsul, int jumlah, String metode, String tgl, String status) {
        try {
            String sql = "INSERT INTO pembayaran (id_pembayaran, id_konsultasi, jumlah_bayar, metode_pembayaran, tanggal_pembayaran, status_pembayaran) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, idKonsul);
            ps.setInt(3, jumlah);
            ps.setString(4, metode);
            ps.setString(5, tgl);
            ps.setString(6, status);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Pembayaran Berhasil Disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Simpan Pembayaran: " + e.getMessage());
        }
    }

    public void ubahPembayaran(String id, String idKonsul, int jumlah, String metode, String tgl, String status) {
        try {
            String sql = "UPDATE pembayaran SET id_konsultasi=?, jumlah_bayar=?, metode_pembayaran=?, tanggal_pembayaran=?, status_pembayaran=? WHERE id_pembayaran=?";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setString(1, idKonsul);
            ps.setInt(2, jumlah);
            ps.setString(3, metode);
            ps.setString(4, tgl);
            ps.setString(5, status);
            ps.setString(6, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Pembayaran Berhasil Diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah Pembayaran: " + e.getMessage());
        }
    }

    public void hapusPembayaran(String id) {
        try {
            String sql = "DELETE FROM pembayaran WHERE id_pembayaran=?";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setString(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Pembayaran Berhasil Dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Hapus Pembayaran: " + e.getMessage());
        }
    }

    // ==========================================
    //        CRUD ARSIP KONSULTASI
    // ==========================================

    public void simpanArsip(String id, String idKonsul, String ringkasan, String tgl, String dokumen) {
        try {
            String sql = "INSERT INTO arsip_konsultasi (id_arsip, id_konsultasi, ringkasan_hasil, tanggal_arsip, dokumen_pendukung) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, idKonsul);
            ps.setString(3, ringkasan);
            ps.setString(4, tgl);
            ps.setString(5, dokumen);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Arsip Berhasil Disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Simpan Arsip: " + e.getMessage());
        }
    }

    public void ubahArsip(String id, String idKonsul, String ringkasan, String tgl, String dokumen) {
        try {
            String sql = "UPDATE arsip_konsultasi SET id_konsultasi=?, ringkasan_hasil=?, tanggal_arsip=?, dokumen_pendukung=? WHERE id_arsip=?";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setString(1, idKonsul);
            ps.setString(2, ringkasan);
            ps.setString(3, tgl);
            ps.setString(4, dokumen);
            ps.setString(5, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Arsip Berhasil Diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah Arsip: " + e.getMessage());
        }
    }

    public void hapusArsip(String id) {
        try {
            String sql = "DELETE FROM arsip_konsultasi WHERE id_arsip=?";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setString(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Arsip Berhasil Dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Hapus Arsip: " + e.getMessage());
        }
    }
    // ======================== METHOD UMUM (LOAD & HAPUS) ========================
    
    public void loadData(JTable table, String sql){
//        , Map<String, String> headerMap
        try {
            Statement perintah = koneksi_db.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();
            
            for(int i=1; i <= kolom; i++){
                model.addColumn(data.getColumnName(i));
            }

//            for(int i=1; i <= kolom; i++){
//                String namaKolom = data.getColumnName(i);
//                if(headerMap.containsKey(namaKolom)){
//                    model.addColumn(data.getColumnName(i));
//                }else{
//                    model.addColumn(namaKolom);
//                }
//                
//            }
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            while(ds.next()){
                Object[] baris = new Object[kolom];
                for(int j = 1; j <= kolom; j++){
                    baris[j-1] = ds.getObject(j);
                }
                model.addRow(baris);
            }
            table.setModel(model);         
        } catch (Exception e) {
        }
    }

    public void hapusData(String tabel, String pk, int id) {
        try {
            String sql = "DELETE FROM " + tabel + " WHERE " + pk + " = ?";
            PreparedStatement ps = koneksi_db.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
        } catch (SQLException e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }

    public void cetakLaporan(String fileLaporan, String sql) {
        try {
            File laporan = new File(fileLaporan);
            JasperDesign designLaporan = JRXmlLoader.load(laporan);
            JRDesignQuery queryLaporan = new JRDesignQuery();
            queryLaporan.setText(sql);
            designLaporan.setQuery(queryLaporan);
            JasperReport objekLaporan = JasperCompileManager.compileReport(designLaporan);
            JasperPrint objekPrint = JasperFillManager.fillReport(objekLaporan, null, this.koneksi_db);
            JasperViewer.viewReport(objekPrint, false);
        } catch (Exception e) {
             JOptionPane.showMessageDialog(null, "Gagal Cetak:\n" + e.getMessage());
        }
    }
}
