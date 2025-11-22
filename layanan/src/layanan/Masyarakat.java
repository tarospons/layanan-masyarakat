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
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class Masyarakat extends javax.swing.JFrame {

  
 Connection conn = null;
ResultSet indihome = null;
PreparedStatement pst = null;

private final DateFormat dfl = new SimpleDateFormat("dd/MM/yyyy");
Calendar hariIni;

private DefaultTableModel model;

    public Masyarakat() {
    initComponents();
    setSize(900, 600);

     setAppIcon();
     setLocationRelativeTo(null);
    
    conn = Koneksi.Koneksi.KoneksiDB(); //javaConnect = nama file koneksi
    
    //memberi penamaan pada judul kolom ;
model = new DefaultTableModel();
jTable1.setModel(model);
model.addColumn("Nik");
model.addColumn("Ussername");
model.addColumn("Nama");
model.addColumn("telp");
model.addColumn("Password");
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
        String sql = "select * from masyarakat";
        pst = conn.prepareStatement(sql);
        indihome = pst.executeQuery();

        //penelusuran baris pada tabel surat_masuk dari database
        while (indihome.next()) {
            Object[] obj = new Object[5];
            obj[0] = indihome.getString("Nik");
            obj[1] = indihome.getString("Ussername");
            obj[2] = indihome.getString("Nama");
            obj[3] = indihome.getString("telp");
            obj[4] = indihome.getString("Password"); 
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
    txt_nik.setText(model.getValueAt(i, 0).toString());
    txt_ussername.setText(model.getValueAt(i, 1).toString());
    txt_nama.setText(model.getValueAt(i, 2).toString());
    txt_telp.setText(model.getValueAt(i, 3).toString());
    cmb_level.setSelectedItem(model.getValueAt(i, 4).toString());
}  
     void bersih() {
    txt_nik.setText("");
    txt_ussername.setText("");
    txt_password.setText("");
    txt_nama.setText("");
    txt_telp.setText("");
    cmb_level.setSelectedItem("");
    cmb_cari.setSelectedItem("");
}
  
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton6 = new javax.swing.JButton();
        cmb_cari = new javax.swing.JComboBox<>();
        txt_cari = new javax.swing.JTextField();
        txt_nama = new javax.swing.JTextField();
        txt_telp = new javax.swing.JTextField();
        cmb_level = new javax.swing.JComboBox<>();
        txt_password = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_nik = new javax.swing.JTextField();
        txt_ussername = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jButton6.setBackground(new java.awt.Color(0, 51, 255));
        jButton6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton6.setText("CARI");
        jButton6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton6MouseClicked(evt);
            }
        });
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton6);
        jButton6.setBounds(690, 60, 100, 30);

        cmb_cari.setBackground(new java.awt.Color(102, 102, 102));
        cmb_cari.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        cmb_cari.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nik", "NAMA", " " }));
        cmb_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmb_cariActionPerformed(evt);
            }
        });
        getContentPane().add(cmb_cari);
        cmb_cari.setBounds(800, 60, 80, 30);

        txt_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_cariActionPerformed(evt);
            }
        });
        getContentPane().add(txt_cari);
        txt_cari.setBounds(890, 60, 390, 30);
        getContentPane().add(txt_nama);
        txt_nama.setBounds(240, 260, 350, 40);
        getContentPane().add(txt_telp);
        txt_telp.setBounds(240, 320, 350, 40);

        cmb_level.setBackground(new java.awt.Color(153, 153, 153));
        cmb_level.setForeground(new java.awt.Color(255, 255, 255));
        cmb_level.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "masyarakat", " " }));
        cmb_level.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmb_levelActionPerformed(evt);
            }
        });
        getContentPane().add(cmb_level);
        cmb_level.setBounds(240, 390, 150, 30);
        getContentPane().add(txt_password);
        txt_password.setBounds(240, 200, 350, 40);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("NIK");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(130, 90, 50, 29);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setText("Ussername");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(100, 140, 160, 29);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setText("Password");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(100, 210, 140, 29);

        txt_nik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_nikActionPerformed(evt);
            }
        });
        getContentPane().add(txt_nik);
        txt_nik.setBounds(240, 80, 350, 40);

        txt_ussername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ussernameActionPerformed(evt);
            }
        });
        getContentPane().add(txt_ussername);
        txt_ussername.setBounds(240, 140, 350, 40);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel5.setText("Nama");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(120, 260, 90, 29);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel6.setText("Telp");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(130, 330, 80, 29);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel7.setText("Hak akses");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(110, 400, 120, 20);

        jButton4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton4.setText("Delete");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4);
        jButton4.setBounds(570, 490, 90, 30);

        jButton5.setBackground(new java.awt.Color(51, 51, 255));
        jButton5.setFont(new java.awt.Font("SansSerif", 3, 18)); // NOI18N
        jButton5.setText("Exit");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5);
        jButton5.setBounds(470, 490, 80, 30);

        jButton2.setBackground(new java.awt.Color(0, 204, 0));
        jButton2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(210, 490, 100, 30);

        jButton3.setBackground(new java.awt.Color(0, 255, 255));
        jButton3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton3.setText("Refersh");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3);
        jButton3.setBounds(330, 490, 110, 30);

        jButton1.setBackground(new java.awt.Color(255, 255, 51));
        jButton1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton1.setText("save");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(110, 490, 90, 30);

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
        jScrollPane1.setBounds(720, 140, 560, 110);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/penggaduan.jpg"))); // NOI18N
        jLabel8.setText("jLabel8");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1400, 820));

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 1290, 830);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
              
    try {
        String sql = "insert into masyarakat (Nik,Nama,Ussername,password,telp)value(?,?,?,?,?)";
        pst = conn.prepareStatement(sql);
        pst.setString(1, txt_nik.getText());
        pst.setString(2, txt_nama.getText());
        pst.setString(3, txt_ussername.getText());
        pst.setString(4, txt_password.getText());
        pst.setString(5, txt_telp.getText());
        
        pst.execute();
        JOptionPane.showMessageDialog(null, "saved");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e);
    }
            getData();
            bersih();  
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        bersih();
      getData();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
    this.dispose(); 
    }//GEN-LAST:event_jButton5ActionPerformed

    private void cmb_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmb_cariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmb_cariActionPerformed

    private void txt_nikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_nikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_nikActionPerformed

    private void txt_ussernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ussernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_ussernameActionPerformed

    private void cmb_levelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmb_levelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmb_levelActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       try {
    String sql = "UPDATE masyarakat SET Nama=?, Ussername=?, password=?, telp=?, level=? WHERE Nik=?";
    pst = conn.prepareStatement(sql);
    pst.setString(1, txt_nama.getText());
    pst.setString(2, txt_ussername.getText());
    pst.setString(3, txt_password.getText());
    pst.setString(4, txt_telp.getText());
    pst.setString(5, cmb_level.getSelectedItem().toString()); // ambil dari combobox
    pst.setString(6, txt_nik.getText());
    pst.executeUpdate();
    JOptionPane.showMessageDialog(null, "Data berhasil diperbarui");
    getData();
    bersih();
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null, "Gagal update: " + ex.getMessage());
}

    
    }//GEN-LAST:event_jButton2ActionPerformed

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
            String sql = "DELETE FROM masyarakat WHERE Nik = ?";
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
                    sql = "SELECT * FROM masyarakat where Nik like '%" + txt_cari.getText() + "%' ";
                    
                }
                if (cmb_cari.getSelectedIndex() == 1) {
                    sql = "SELECT * FROM masyarakat where Nama like '%" + txt_cari.getText() + "%' ";
                }
                
                pst = conn.prepareStatement(sql);
                indihome = pst.executeQuery();
                
                while (indihome.next()) {
                Object[] obj = new Object[5];
                obj[0] = indihome.getString("Nik");
                obj[1] = indihome.getString("Nama");
                obj[2] = indihome.getString("Ussername");
                obj[2] = indihome.getString("Nama");
                obj[3] = indihome.getString("telp");
                obj[4] = indihome.getString("password");
                  obj[4] = indihome.getString("level");
                
                
                model.addRow(obj);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton6MouseClicked
          String sql = "";
            
            model.getDataVector().removeAllElements();
            model.fireTableDataChanged();
            try {
                if (cmb_cari.getSelectedIndex() == 0) {
                    sql = "SELECT * FROM masyarakat where Nik like '%" + txt_cari.getText() + "%' ";
                    
                }
                if (cmb_cari.getSelectedIndex() == 1) {
                    sql = "SELECT * FROM masyarakat where nama like '%" + txt_cari.getText() + "%' ";
                }
                
                pst = conn.prepareStatement(sql);
                indihome = pst.executeQuery();
                
                while (indihome.next()) {
                Object[] obj = new Object[5];
                obj[0] = indihome.getString("Nik");
                obj[1] = indihome.getString("ussername");
                obj[2] = indihome.getString("nama");
                obj[3] = indihome.getString("telp");
                obj[4] = indihome.getString("password"); 
                obj[4] = indihome.getString("password");
                
                
                model.addRow(obj);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }
    }//GEN-LAST:event_jButton6MouseClicked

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
            java.util.logging.Logger.getLogger(Masyarakat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Masyarakat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Masyarakat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Masyarakat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Masyarakat().setVisible(true);
            }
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txt_cari;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_nik;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_telp;
    private javax.swing.JTextField txt_ussername;
    // End of variables declaration//GEN-END:variables

}
