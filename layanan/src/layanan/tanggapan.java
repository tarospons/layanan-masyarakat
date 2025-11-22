/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package layanan;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JRResultSetDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.swing.JRViewer;
import net.sf.jasperreports.view.JasperViewer;


public class tanggapan extends javax.swing.JFrame {

     Connection conn = null;
ResultSet indihome = null;
PreparedStatement pst = null;

private final DateFormat dfl = new SimpleDateFormat("dd/MM/yyyy");
Calendar hariIni;

private DefaultTableModel model;

    public tanggapan() {
    initComponents();
      setAppIcon();
   setSize(900, 600);

    setLocationRelativeTo(null);
    conn = Koneksi.Koneksi.KoneksiDB();
    

    model = new DefaultTableModel();
    jTable1.setModel(model);
    model.addColumn("id_tanggapan");
    model.addColumn("id_pengaduan ");
    model.addColumn("tgl_pengaduan");
    model.addColumn("tanggapan");
    model.addColumn("id_petugas ");
            getData();
    }//javaConnect = nama file
     private void setAppIcon() {
    try {
        // Gunakan path absolut di classpath (diawali dengan "/")
        java.net.URL iconURL = getClass().getResource("/layanan/logo.png");
        if (iconURL != null) {
            // Ambil gambar dan pasang ke jendela utama
            setIconImage(new javax.swing.ImageIcon(iconURL).getImage());
        } else {
            System.err.println("Icon tidak ditemukan di path: /layanan/logo.png");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    void getData() {
    model.getDataVector().removeAllElements();
    model.fireTableDataChanged();

        
    try {
        //membuat statemen pemanggilan data pada table surat_masuk dari database
        String sql = "select * from tanggapan";
        pst = conn.prepareStatement(sql);
        indihome = pst.executeQuery();

        //penelusuran baris pada tabel surat_masuk dari database
        while (indihome.next()) {
            Object[] obj = new Object[5];
            obj[0] = indihome.getString("id_tanggapan");
            obj[1] = indihome.getString("id_pengaduan");
            obj[2] = indihome.getString("tgl_pengaduan");
            obj[3] = indihome.getString("tanggapan");
            obj[4] = indihome.getString("id_petugas");
            model.addRow(obj);
  }  
        }catch (Exception e) {
        JOptionPane.showMessageDialog(null, e);
    }
        }
    
    
void pilihData() throws ParseException {
    int i = jTable1.getSelectedRow();
    txt_tanggapan.setText(model.getValueAt(i, 0).toString());
    txt_pengaduan.setText(model.getValueAt(i, 1).toString());
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    Date date = sdf.parse(model.getValueAt(i, 2).toString());
    jd_tanggaltanggapan.setDate(date);
    txt_isi_tanggapan.setText(model.getValueAt(i, 3).toString());
    txt_idpetugas.setText(model.getValueAt(i, 4).toString());
}

void bersih() {
    txt_tanggapan.setText("");
    txt_pengaduan.setText("");
    txt_nama.setText("");
    txt_isi_tanggapan.setText("");
    txt_idpetugas.setText("");
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmb_cari = new javax.swing.JComboBox<>();
        jButton6 = new javax.swing.JButton();
        txt_cari = new javax.swing.JTextField();
        jButton9 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txt_tanggapan = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txt_pengaduan = new javax.swing.JTextField();
        jButton7 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        txt_isi_pengaduan = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        jd_tanggaltanggapan = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txt_isi_tanggapan = new javax.swing.JTextArea();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txt_nama = new javax.swing.JTextField();
        txt_idpetugas = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton8 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        cmb_cari.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        cmb_cari.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ID TANGGAPAN", "ID PENGADUAN", " " }));
        cmb_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmb_cariActionPerformed(evt);
            }
        });
        getContentPane().add(cmb_cari);
        cmb_cari.setBounds(850, 250, 110, 27);

        jButton6.setBackground(new java.awt.Color(102, 102, 102));
        jButton6.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton6.setText("CARI");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton6);
        jButton6.setBounds(720, 250, 100, 29);

        txt_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_cariActionPerformed(evt);
            }
        });
        getContentPane().add(txt_cari);
        txt_cari.setBounds(1000, 250, 210, 26);

        jButton9.setBackground(new java.awt.Color(255, 255, 0));
        jButton9.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton9.setText("save");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton9);
        jButton9.setBounds(70, 550, 100, 29);

        jButton1.setBackground(new java.awt.Color(0, 204, 0));
        jButton1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton1.setText("Update");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(180, 550, 100, 29);

        jButton2.setBackground(new java.awt.Color(51, 255, 51));
        jButton2.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton2.setText("Refersh");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(310, 550, 110, 29);

        jButton3.setBackground(new java.awt.Color(255, 51, 0));
        jButton3.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3);
        jButton3.setBounds(560, 550, 100, 29);

        jButton4.setBackground(new java.awt.Color(0, 0, 255));
        jButton4.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton4.setText("Cetak");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4);
        jButton4.setBounds(440, 550, 100, 29);

        jButton5.setBackground(new java.awt.Color(255, 0, 0));
        jButton5.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton5.setText("Exit");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5);
        jButton5.setBounds(670, 550, 110, 29);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("ID TANGGAPAN");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(80, 40, 150, 22);

        txt_tanggapan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_tanggapanActionPerformed(evt);
            }
        });
        getContentPane().add(txt_tanggapan);
        txt_tanggapan.setBounds(250, 40, 360, 26);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setText("ID PENGADUAN");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(70, 100, 150, 22);

        txt_pengaduan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_pengaduanActionPerformed(evt);
            }
        });
        getContentPane().add(txt_pengaduan);
        txt_pengaduan.setBounds(250, 100, 360, 26);

        jButton7.setBackground(new java.awt.Color(255, 255, 0));
        jButton7.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton7.setText("Cek");
        jButton7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton7MouseClicked(evt);
            }
        });
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton7);
        jButton7.setBounds(620, 430, 90, 29);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("ISI LAPORAN PENGADUAN");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(10, 140, 230, 22);

        txt_isi_pengaduan.setColumns(20);
        txt_isi_pengaduan.setRows(5);
        jScrollPane5.setViewportView(txt_isi_pengaduan);

        getContentPane().add(jScrollPane5);
        jScrollPane5.setBounds(250, 140, 360, 96);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setText("TANGGAL TANGGAPAN");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(10, 260, 210, 22);
        getContentPane().add(jd_tanggaltanggapan);
        jd_tanggaltanggapan.setBounds(250, 260, 190, 26);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setText("ISI LAPORAN TANGGAPAN");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(10, 320, 230, 22);

        txt_isi_tanggapan.setColumns(20);
        txt_isi_tanggapan.setRows(5);
        jScrollPane4.setViewportView(txt_isi_tanggapan);

        getContentPane().add(jScrollPane4);
        jScrollPane4.setBounds(240, 310, 360, 96);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel7.setText("ID petugas");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(20, 420, 110, 22);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel8.setText("NAMA PETUGAS");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(20, 490, 150, 22);

        txt_nama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaActionPerformed(evt);
            }
        });
        getContentPane().add(txt_nama);
        txt_nama.setBounds(240, 490, 360, 26);
        getContentPane().add(txt_idpetugas);
        txt_idpetugas.setBounds(240, 430, 360, 26);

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

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(860, 320, 430, 160);

        jButton8.setBackground(new java.awt.Color(255, 255, 0));
        jButton8.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton8.setText("Cek");
        jButton8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton8MouseClicked(evt);
            }
        });
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton8);
        jButton8.setBounds(630, 100, 90, 29);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bebas.png"))); // NOI18N
        getContentPane().add(jLabel4);
        jLabel4.setBounds(0, -30, 1370, 1190);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
 String tampilan="yyyy-MM-dd";
SimpleDateFormat fm = new SimpleDateFormat(tampilan);
String tanggal=String.valueOf(fm.format(jd_tanggaltanggapan.getDate()));
try {

    String id_tanggapan = txt_tanggapan.getText();
    String id_pengaduan = txt_pengaduan.getText();
    String tgl = tanggal;
    String isi = txt_isi_tanggapan.getText();
    String id_petugas = txt_idpetugas.getText();

  String sql = "UPDATE tanggapan SET "
        + "id_pengaduan='" + id_pengaduan + "', "
        + "tgl_pengaduan='" + tgl + "', "
        + "tanggapan='" + isi + "', "
        + "id_petugas='" + id_petugas + "' "
        + "WHERE id_tanggapan='" + id_tanggapan + "'";

pst = conn.prepareStatement(sql);
pst.execute();
JOptionPane.showMessageDialog(null, "UPDATE SUKSES");
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}
getData();
bersih();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       
    bersih();
    getData();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
this.dispose();     
    }//GEN-LAST:event_jButton5ActionPerformed

    private void cmb_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmb_cariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmb_cariActionPerformed

    private void txt_tanggapanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_tanggapanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_tanggapanActionPerformed

    private void jButton7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton7MouseClicked
   String sql = "select * from petugas where id_petugas='" + txt_idpetugas.getText() + "'";
try {
    pst = conn.prepareStatement(sql);
    indihome = pst.executeQuery();

    if (indihome.next()) {
        String add1 = indihome.getString("nama_petugas");
        txt_nama.setText(add1);
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}
// TODO add your handling code here:

        
    }//GEN-LAST:event_jButton7MouseClicked

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void txt_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_cariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_cariActionPerformed

    private void jButton8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton8MouseClicked
        String sql = "select * from pengaduan where id_pengaduan ='" + txt_pengaduan.getText() + "'";
try {
    pst = conn.prepareStatement(sql);
    indihome = pst.executeQuery();

    if (indihome.next()) {
        String add1 = indihome.getString("isi_laporan");
        txt_isi_pengaduan.setText(add1);
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}

    }//GEN-LAST:event_jButton8MouseClicked

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
       // Ambil tanggal dari JDateChooser dan ubah ke format yyyy-MM-dd
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
String tanggal = sdf.format(jd_tanggaltanggapan.getDate());
       try {
        String sql = "insert into tanggapan (id_tanggapan  ,id_pengaduan  ,tgl_pengaduan,tanggapan,id_petugas )value(?,?,?,?,?)";
        pst = conn.prepareStatement(sql);
        pst.setString(1, txt_tanggapan.getText());
        pst.setString(2,  txt_pengaduan.getText());
        pst.setString(3, tanggal);
        pst.setString(4, txt_isi_tanggapan.getText());
        pst.setString(5, txt_idpetugas.getText());
        
        
        pst.execute();
        JOptionPane.showMessageDialog(null, "saved");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e);
    }
            getData();
            bersih();  
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       int row = jTable1.getSelectedRow(); // ambil baris yang dipilih
if (row == -1) {
    JOptionPane.showMessageDialog(this, "Pilih dulu data yang mau dihapus!");
    return;
}

String id = model.getValueAt(row, 0).toString(); // kolom 0 biasanya id_tanggapan

int p = JOptionPane.showConfirmDialog(this,
        "Apakah yakin ingin menghapus data dengan ID: " + id + "?",
        "Konfirmasi Hapus",
        JOptionPane.YES_NO_OPTION);

if (p == JOptionPane.YES_OPTION) {
    try {
        String sql = "DELETE FROM tanggapan WHERE id_tanggapan = ?";
        pst = conn.prepareStatement(sql);
        pst.setString(1, id);

        int deleted = pst.executeUpdate();
        if (deleted > 0) {
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
            getData(); // refresh tabel
            bersih();  // kosongkan inputan
        } else {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan!");
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage());
    }
}

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
  String sql = "";
String cari = txt_cari.getText().trim();

model.setRowCount(0); // hapus semua isi tabel sebelum menampilkan hasil baru

try {
    int index = cmb_cari.getSelectedIndex();

    if (index == 0) {
        // cari berdasarkan ID tanggapan
        sql = "SELECT * FROM tanggapan WHERE id_tanggapan LIKE '%" + cari + "%'";
    } else if (index == 1) {
        // cari berdasarkan ID pengaduan
        sql = "SELECT * FROM tanggapan WHERE CAST(id_pengaduan AS CHAR) LIKE '%" + cari + "%'";
    } else if (index == 2) {
        // cari berdasarkan isi tanggapan
        sql = "SELECT * FROM tanggapan WHERE tanggapan LIKE '%" + cari + "%'";
    }

    pst = conn.prepareStatement(sql);
    indihome = pst.executeQuery();

    while (indihome.next()) {
        Object[] obj = new Object[5];
        obj[0] = indihome.getString("id_tanggapan");
        obj[1] = indihome.getString("id_pengaduan");
        obj[2] = indihome.getString("tgl_pengaduan"); // pastikan nama kolom benar
        obj[3] = indihome.getString("tanggapan");     // pastikan nama kolom benar
        obj[4] = indihome.getString("id_petugas");
        model.addRow(obj);
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
}



    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
      String sql = "SELECT\n" +
"     tanggapan.`id_tanggapan` AS tanggapan_id_tanggapan,\n" +
"     tanggapan.`id_pengaduan` AS tanggapan_id_pengaduan,\n" +
"     tanggapan.`tgl_pengaduan` AS tanggapan_tgl_pengaduan,\n" +
"     tanggapan.`tanggapan` AS tanggapan_tanggapan,\n" +
"     tanggapan.`id_petugas` AS tanggapan_id_petugas,\n" +
"     pengaduan.`id_pengaduan` AS pengaduan_id_pengaduan,\n" +
"     pengaduan.`Nik` AS pengaduan_Nik,\n" +
"     pengaduan.`tgl_pengaduan` AS pengaduan_tgl_pengaduan,\n" +
"     pengaduan.`isi_laporan` AS pengaduan_isi_laporan,\n" +
"     pengaduan.`status` AS pengaduan_status,\n" +
"     petugas.`id_petugas` AS petugas_id_petugas,\n" +
"     petugas.`nama_petugas` AS petugas_nama_petugas,\n" +
"     petugas.`ussername` AS petugas_ussername,\n" +
"     petugas.`password` AS petugas_password,\n" +
"     petugas.`telp` AS petugas_telp,\n" +
"     petugas.`level` AS petugas_level\n" +
"FROM\n" +
"     `pengaduan` pengaduan INNER JOIN `tanggapan` tanggapan ON pengaduan.`id_pengaduan` = tanggapan.`id_pengaduan`\n" +
"     INNER JOIN `petugas` petugas ON tanggapan.`id_petugas` = petugas.`id_petugas`]]>";

 try {
      
    String file = "/ireport/Tanggapan.jasper";
    JasperPrint print = JasperFillManager.fillReport(getClass().getResourceAsStream(file), null, conn);
    JasperViewer.viewReport(print, false);



    }  catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}
    }//GEN-LAST:event_jButton4ActionPerformed

    private void txt_namaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaActionPerformed

    private void txt_pengaduanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_pengaduanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_pengaduanActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(tanggapan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(tanggapan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(tanggapan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(tanggapan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new tanggapan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmb_cari;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable1;
    private com.toedter.calendar.JDateChooser jd_tanggaltanggapan;
    private javax.swing.JTextField txt_cari;
    private javax.swing.JTextField txt_idpetugas;
    private javax.swing.JTextArea txt_isi_pengaduan;
    private javax.swing.JTextArea txt_isi_tanggapan;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_pengaduan;
    private javax.swing.JTextField txt_tanggapan;
    // End of variables declaration//GEN-END:variables
}
