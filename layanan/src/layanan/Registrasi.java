/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package layanan;
  
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author fathan
 */
public class Registrasi extends javax.swing.JFrame {

    Connection conn = null;
ResultSet indihome = null;
PreparedStatement pst = null;

private final DateFormat dfl = new SimpleDateFormat("dd/MM/yyyy");
Calendar hariIni;

private DefaultTableModel model;

    public Registrasi() {
    initComponents();
  setExtendedState(JFrame.MAXIMIZED_BOTH);
setLocationRelativeTo(null);


    setAppIcon();
 
  // *Fullscreen*

    
    conn = Koneksi.Koneksi.KoneksiDB(); //javaConnect = nama file koneksi
    
    //memberi penamaan pada judul kolom ;
model = new DefaultTableModel();
jTable1.setModel(model);
model.addColumn("NIK / ID Petugas");
model.addColumn("ussername");
model.addColumn("Nama Lengkap");
model.addColumn("Telpone");
model.addColumn("Hak Akses");
 getData(); // memanggil method getdata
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
        //membuat statemen pemanggilan data pada table surat_masuk dari database
        String sql = "select * from petugas";
        pst = conn.prepareStatement(sql);
        indihome = pst.executeQuery();

        //penelusuran baris pada tabel surat_masuk dari database
        while (indihome.next()) {
            Object[] obj = new Object[5];
            obj[0] = indihome.getString("id_petugas");
            obj[1] = indihome.getString("ussername");
            obj[2] = indihome.getString("nama_petugas");
            obj[3] = indihome.getString("telp");
            obj[4] = indihome.getString("level");
            model.addRow(obj);
  }  
    }catch (Exception e) {
        JOptionPane.showMessageDialog(null, e);
    }
    
  }
    //menampilkan data dr tabel ke masing-masing komponen cara 2
void pilihData() {
    int i = jTable1.getSelectedRow();
    txt_idpetugas.setText(model.getValueAt(i, 0).toString());
    txt_username.setText(model.getValueAt(i, 1).toString());
    txt_nama.setText(model.getValueAt(i, 2).toString());
    txt_telp.setText(model.getValueAt(i, 3).toString());
    cmb_level.setSelectedItem(model.getValueAt(i, 4).toString());
}  

 void bersih() {
    txt_idpetugas.setText("");
    txt_username.setText("");
    txt_password.setText("");
    txt_nama.setText("");
    txt_telp.setText("");
    cmb_level.setSelectedItem("");
    cmb_cari.setSelectedItem("");
}
           
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton6 = new javax.swing.JButton();
        cmb_cari = new javax.swing.JComboBox<>();
        txt_cari = new javax.swing.JTextField();
        txt_idpetugas = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txt_username = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        txt_nama = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txt_telp = new javax.swing.JTextField();
        cmb_level = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton6.setText("CARI");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 30, -1, -1));

        cmb_cari.setBackground(new java.awt.Color(102, 102, 102));
        cmb_cari.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        cmb_cari.setForeground(new java.awt.Color(255, 255, 255));
        cmb_cari.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ID", "NAMA", " " }));
        cmb_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmb_cariActionPerformed(evt);
            }
        });
        getContentPane().add(cmb_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 30, 80, 30));

        txt_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_cariActionPerformed(evt);
            }
        });
        getContentPane().add(txt_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 30, 330, -1));

        txt_idpetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_idpetugasActionPerformed(evt);
            }
        });
        getContentPane().add(txt_idpetugas, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 90, 570, -1));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("NIK/id petugas");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 190, 30));
        getContentPane().add(txt_username, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 140, 570, 30));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setText("Ussername");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, 140, 30));
        getContentPane().add(txt_password, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 190, 570, 30));

        txt_nama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaActionPerformed(evt);
            }
        });
        getContentPane().add(txt_nama, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 300, 570, 30));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setText("Password");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 190, -1, 30));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel5.setText("Nama");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 310, -1, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel6.setText("Telp");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 250, 70, 40));

        txt_telp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_telpActionPerformed(evt);
            }
        });
        getContentPane().add(txt_telp, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 250, 570, 30));

        cmb_level.setBackground(new java.awt.Color(102, 102, 102));
        cmb_level.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        cmb_level.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "admin" }));
        getContentPane().add(cmb_level, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 370, 250, 30));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel7.setText("Hak akses");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, -1, -1));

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

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 100, 420, 170));

        jButton1.setBackground(new java.awt.Color(102, 255, 102));
        jButton1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton1.setText("save");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 520, 90, 40));

        jButton2.setBackground(new java.awt.Color(51, 51, 255));
        jButton2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 520, 100, 40));

        jButton3.setBackground(new java.awt.Color(255, 255, 51));
        jButton3.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jButton3.setText("Refersh");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 520, -1, 40));

        jButton4.setBackground(new java.awt.Color(255, 0, 51));
        jButton4.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Delete");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 520, 110, 40));

        jButton5.setBackground(new java.awt.Color(204, 204, 204));
        jButton5.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Exit");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 520, 90, 40));
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 170, -1, -1));

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Dekstop - 2.jpg"))); // NOI18N
        jLabel8.setText("jLabel8");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1360, 760));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 860));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   try {
            String sql = "UPDATE petugas SET nama_petugas=?, ussername=?, password=?, telp=?, level=? WHERE id_petugas=?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, txt_nama.getText());
            pst.setString(2, txt_username.getText());
            pst.setString(3, txt_password.getText());
            pst.setString(4, txt_telp.getText());
            pst.setString(5, cmb_level.getSelectedItem().toString());
            pst.setString(6, txt_idpetugas.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diperbarui");
            getData();
            bersih();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Gagal update: " + ex.getMessage());
        }
       getData();
       bersih();
    
    
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
      bersih();
      getData();// TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
      this.dispose(); 
    }//GEN-LAST:event_jButton5ActionPerformed

    private void cmb_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmb_cariActionPerformed
      
         
         
    }//GEN-LAST:event_cmb_cariActionPerformed

    private void txt_idpetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_idpetugasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_idpetugasActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         
    try {
        String sql = "insert into petugas (id_petugas,nama_petugas,ussername,password,telp,level)value(?,?,?,?,?,?)";
        pst = conn.prepareStatement(sql);
        pst.setString(1, txt_idpetugas.getText());
        pst.setString(2, txt_nama.getText());
        pst.setString(3, txt_username.getText());
        pst.setString(4, txt_password.getText());
        pst.setString(5, txt_telp.getText());
        pst.setString(6, (String) cmb_level.getItemAt(cmb_level.getSelectedIndex()));
        pst.execute();
        JOptionPane.showMessageDialog(null, "saved");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e);
    }
            getData();
            bersih();  
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txt_telpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_telpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_telpActionPerformed

    private void txt_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_cariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_cariActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
                                       
    int row = jTable1.getSelectedRow(); // ambil baris yang dipilih
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Pilih dulu data yang mau dihapus!");
        return;
    }

    String id = model.getValueAt(row, 0).toString(); // kolom 0 biasanya id_petugas

    int p = JOptionPane.showConfirmDialog(this,
            "Apakah yakin ingin menghapus data dengan ID: " + id + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION);

    if (p == JOptionPane.YES_OPTION) {
        try {
            String sql = "DELETE FROM petugas WHERE id_petugas = ?";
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

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
       String sql = "";
            
            model.getDataVector().removeAllElements();
            model.fireTableDataChanged();
            try {
                if (cmb_cari.getSelectedIndex() == 0) {
                    sql = "SELECT * FROM petugas where id_petugas like '%" + txt_cari.getText() + "%' ";
                    
                }
                if (cmb_cari.getSelectedIndex() == 1) {
                    sql = "SELECT * FROM petugas where nama_petugas like '%" + txt_cari.getText() + "%' ";
                }
                
                pst = conn.prepareStatement(sql);
                indihome = pst.executeQuery();
                
                while (indihome.next()) {
                Object[] obj = new Object[5];
                obj[0] = indihome.getString("id_petugas");
                obj[1] = indihome.getString("ussername");
                obj[2] = indihome.getString("nama_petugas");
                obj[3] = indihome.getString("telp");
                obj[4] = indihome.getString("level");
                
                
                model.addRow(obj);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void txt_namaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaActionPerformed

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
            java.util.logging.Logger.getLogger(Registrasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Registrasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Registrasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Registrasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Registrasi().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmb_cari;
    private javax.swing.JComboBox<String> cmb_level;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txt_cari;
    private javax.swing.JTextField txt_idpetugas;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_telp;
    private javax.swing.JTextField txt_username;
    // End of variables declaration//GEN-END:variables
}
