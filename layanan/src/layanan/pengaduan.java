/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package layanan;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;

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

public class pengaduan extends javax.swing.JFrame {

  
   Connection conn = null;
ResultSet indihome = null;
PreparedStatement pst = null;

private final DateFormat dfl = new SimpleDateFormat("dd/MM/yyyy");
Calendar hariIni;

private DefaultTableModel model;

    public pengaduan() {
        initComponents();
          setAppIcon();
          setResizable(false);

       setSize(900, 600);
 setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setLocationRelativeTo(null);
     conn = Koneksi.Koneksi.KoneksiDB();


        model = new DefaultTableModel();
        jTable1.setModel(model);
        model.addColumn("id_pengaduan");
        model.addColumn("Nik");
        model.addColumn("tgl_pengaduan");
        model.addColumn("isi_laporan");
        model.addColumn("Status");
        getData();
    }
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
            String sql = "select * from pengaduan";
            pst = conn.prepareStatement(sql);
            indihome = pst.executeQuery();

            while (indihome.next()) {
                Object[] obj = new Object[5];
                obj[0] = indihome.getString("id_pengaduan");
                obj[1] = indihome.getString("Nik");
                obj[2] = indihome.getString("tgl_pengaduan");
                obj[3] = indihome.getString("isi_laporan");
                obj[4] = indihome.getString("status");
                model.addRow(obj);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    
    void pilihData() throws ParseException {
    int i = jTable1.getSelectedRow();
    txt_pengaduan.setText(model.getValueAt(i, 0).toString());
    txt_nik.setText(model.getValueAt(i, 1).toString());
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    Date date = sdf.parse(model.getValueAt(i, 2).toString());
    jd_tglpengaduan.setDate(date);
    txt_isi.setText(model.getValueAt(i, 3).toString());
    txt_status.setText(model.getValueAt(i, 4).toString());
}

void bersih() {
    txt_pengaduan.setText("");
    txt_nama.setText("");
    txt_isi.setText("");
    txt_status.setText("");
}

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txt_pengaduan = new javax.swing.JTextField();
        txt_nik = new javax.swing.JTextField();
        txt_nama = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_isi = new javax.swing.JTextArea();
        jButton3 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        txt_status = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jd_tglpengaduan = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        txt_cari = new javax.swing.JTextField();
        cmb_cari = new javax.swing.JComboBox<>();
        jButton6 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        txt_pengaduan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_pengaduanActionPerformed(evt);
            }
        });
        getContentPane().add(txt_pengaduan);
        txt_pengaduan.setBounds(220, 90, 380, 30);

        txt_nik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_nikActionPerformed(evt);
            }
        });
        getContentPane().add(txt_nik);
        txt_nik.setBounds(220, 150, 380, 30);

        txt_nama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaActionPerformed(evt);
            }
        });
        getContentPane().add(txt_nama);
        txt_nama.setBounds(220, 210, 380, 30);

        txt_isi.setColumns(20);
        txt_isi.setRows(5);
        jScrollPane2.setViewportView(txt_isi);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(220, 350, 380, 110);

        jButton3.setBackground(new java.awt.Color(204, 0, 0));
        jButton3.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3);
        jButton3.setBounds(410, 650, 80, 40);

        jButton2.setBackground(new java.awt.Color(0, 0, 204));
        jButton2.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton2.setText("Refersh");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(280, 650, 90, 40);

        jButton1.setBackground(new java.awt.Color(0, 204, 0));
        jButton1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton1.setText("Update");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(160, 650, 80, 40);

        jButton8.setBackground(new java.awt.Color(255, 255, 0));
        jButton8.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bebas.png"))); // NOI18N
        jButton8.setText("save");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton8);
        jButton8.setBounds(40, 670, 80, 50);

        jButton4.setBackground(new java.awt.Color(0, 204, 0));
        jButton4.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton4.setText("Cetak");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4);
        jButton4.setBounds(520, 650, 90, 40);

        jButton5.setBackground(new java.awt.Color(0, 0, 204));
        jButton5.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton5.setText("Exit");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5);
        jButton5.setBounds(640, 650, 90, 40);

        txt_status.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_statusActionPerformed(evt);
            }
        });
        getContentPane().add(txt_status);
        txt_status.setBounds(220, 500, 390, 30);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel7.setText("STATUS");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(40, 500, 110, 40);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel6.setText("ISI LAPORAN");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(30, 390, 170, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setText("TANGGAL PENGADUAN");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(10, 250, 280, 50);
        getContentPane().add(jd_tglpengaduan);
        jd_tglpengaduan.setBounds(230, 270, 230, 30);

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
        jScrollPane1.setBounds(770, 330, 490, 130);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setText("NAMA");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(40, 210, 120, 30);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setText("NIK");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(40, 160, 100, 30);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("ID pengaduan");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(30, 60, 170, 80);

        jButton7.setBackground(new java.awt.Color(255, 255, 255));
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
        jButton7.setBounds(640, 150, 100, 30);

        txt_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_cariActionPerformed(evt);
            }
        });
        getContentPane().add(txt_cari);
        txt_cari.setBounds(920, 260, 210, 30);

        cmb_cari.setBackground(new java.awt.Color(102, 102, 102));
        cmb_cari.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        cmb_cari.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ID", " ", " " }));
        cmb_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmb_cariActionPerformed(evt);
            }
        });
        getContentPane().add(cmb_cari);
        cmb_cari.setBounds(840, 260, 60, 30);

        jButton6.setBackground(new java.awt.Color(0, 153, 51));
        jButton6.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton6.setText("CARI");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton6);
        jButton6.setBounds(730, 260, 80, 30);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bebas.png"))); // NOI18N
        getContentPane().add(jLabel4);
        jLabel4.setBounds(0, 0, 1350, 1090);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
               // Ambil tanggal dari JDateChooser dan ubah ke format yyyy-MM-dd
String tampilan= "yyyy-MM-dd";
SimpleDateFormat fm = new SimpleDateFormat(tampilan);
String tanggal = String.valueOf(fm.format(jd_tglpengaduan.getDate()));
try {
    String id_pengaduan = txt_pengaduan.getText();
    String nik = txt_nik.getText();
    String tgl = tanggal;
    String isi = txt_isi.getText();
    String status = txt_status.getText();

    String sql = "UPDATE pengaduan set id_pengaduan = '" + id_pengaduan + "', Nik = '" + nik + "', tgl_pengaduan = '" + tgl + "', isi_laporan = '" + isi + "', status = '" + status + "' Where id_pengaduan = '" + id_pengaduan + "'";
    pst = conn.prepareStatement(sql);
    pst.execute();
    JOptionPane.showMessageDialog(null, "UPDATE SUKSES");
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
      getData();
      bersih();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
     this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void cmb_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmb_cariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmb_cariActionPerformed

    private void txt_pengaduanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_pengaduanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_pengaduanActionPerformed

    private void txt_namaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaActionPerformed

    private void jButton7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton7MouseClicked
       String sql = "select * from masyarakat where nik='" + txt_nik.getText() + "'";
try {

    pst = conn.prepareStatement(sql);
    indihome = pst.executeQuery();

    if (indihome.next()) {
        String add1 = indihome.getString("Nama");
        txt_nama.setText(add1);
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}
    }//GEN-LAST:event_jButton7MouseClicked

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
    // Ambil tanggal dari JDateChooser dan ubah ke format yyyy-MM-dd
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
String tanggal = sdf.format(jd_tglpengaduan.getDate());
       try {
        String sql = "insert into pengaduan (id_pengaduan ,Nik ,tgl_pengaduan,isi_laporan,status)value(?,?,?,?,?)";
        pst = conn.prepareStatement(sql);
        pst.setString(1, txt_pengaduan.getText());
        pst.setString(2, (String) txt_nik.getText());
        pst.setString(3, tanggal);
        pst.setString(4, txt_isi.getText());
        pst.setString(5, txt_status.getText());
        
        
        pst.execute();
        JOptionPane.showMessageDialog(null, "saved");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e);
    }
            getData();
            bersih();  
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       int row = jTable1.getSelectedRow(); // ambil baris yang dipilih
if (row == -1) {
    JOptionPane.showMessageDialog(this, "Pilih dulu data yang mau dihapus!");
    return;
}

String id = model.getValueAt(row, 0).toString(); // kolom 0 biasanya id_pengaduan

int p = JOptionPane.showConfirmDialog(this,
        "Apakah yakin ingin menghapus data dengan ID: " + id + "?",
        "Konfirmasi Hapus",
        JOptionPane.YES_NO_OPTION);

if (p == JOptionPane.YES_OPTION) {
    try {
        String sql = "DELETE FROM pengaduan WHERE id_pengaduan = ?";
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

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
      String sql = "";

model.getDataVector().removeAllElements();
model.fireTableDataChanged();
try {
    if (cmb_cari.getSelectedIndex() == 0) {
        sql = "SELECT * FROM pengaduan WHERE id_pengaduan LIKE '%" + txt_cari.getText() + "%'";
    }
    if (cmb_cari.getSelectedIndex() == 1) {
        sql = "SELECT * FROM pengaduan WHERE Nik LIKE '%" + txt_cari.getText() + "%'";
    }

    pst = conn.prepareStatement(sql);
    indihome = pst.executeQuery();

    while (indihome.next()) {
        Object[] obj = new Object[5];
        obj[0] = indihome.getString("id_pengaduan");
        obj[1] = indihome.getString("Nik");
        obj[2] = indihome.getString("tgl_pengaduan");
        obj[3] = indihome.getString("isi_laporan");
        obj[4] = indihome.getString("status");

        model.addRow(obj);
    }
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}

    }//GEN-LAST:event_jButton6ActionPerformed

    private void txt_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_cariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_cariActionPerformed

    private void txt_statusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_statusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_statusActionPerformed

    private void txt_nikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_nikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_nikActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
String sql = "SELECT\n" +
"     pengaduan.`id_pengaduan` AS pengaduan_id_pengaduan,\n" +
"     pengaduan.`Nik` AS pengaduan_Nik,\n" +
"     pengaduan.`tgl_pengaduan` AS pengaduan_tgl_pengaduan,\n" +
"     pengaduan.`isi_laporan` AS pengaduan_isi_laporan,\n" +
"     pengaduan.`status` AS pengaduan_status,\n" +
"     masyarakat.`Nik` AS masyarakat_Nik,\n" +
"     masyarakat.`Nama` AS masyarakat_Nama,\n" +
"     masyarakat.`Ussername` AS masyarakat_Ussername,\n" +
"     masyarakat.`Password` AS masyarakat_Password,\n" +
"     masyarakat.`telp` AS masyarakat_telp,\n" +
"     masyarakat.`level` AS masyarakat_level\n" +
"FROM\n" +
"     `masyarakat` masyarakat INNER JOIN `pengaduan` pengaduan ON masyarakat.`Nik` = pengaduan.`Nik`]]>";
        
    try {
      
    String file = "/ireport/Pengaduan.jasper";
    JasperPrint print = JasperFillManager.fillReport(getClass().getResourceAsStream(file), null, conn);
    JasperViewer.viewReport(print, false);



    }  catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}
    }//GEN-LAST:event_jButton4ActionPerformed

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
            java.util.logging.Logger.getLogger(pengaduan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(pengaduan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(pengaduan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(pengaduan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new pengaduan().setVisible(true);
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
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private com.toedter.calendar.JDateChooser jd_tglpengaduan;
    private javax.swing.JTextField txt_cari;
    private javax.swing.JTextArea txt_isi;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_nik;
    private javax.swing.JTextField txt_pengaduan;
    private javax.swing.JTextField txt_status;
    // End of variables declaration//GEN-END:variables

  
}
