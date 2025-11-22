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


/**
 *
 * @author fathan
 */
public class petugas extends javax.swing.JFrame {

    Connection conn = null;
ResultSet indihome = null;
PreparedStatement pst = null;

private final DateFormat dfl = new SimpleDateFormat("dd/MM/yyyy");
Calendar hariIni;

private DefaultTableModel model;

    public petugas() {
    initComponents();
     setAppIcon();
   setSize(900, 600);

    setLocationRelativeTo(null);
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

        txt_cari = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        txt_idpetugas = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txt_username = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        jLabel5 = new javax.swing.JLabel();
        txt_nama = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txt_telp = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        cmb_level = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        cmb_cari = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        txt_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_cariActionPerformed(evt);
            }
        });
        getContentPane().add(txt_cari);
        txt_cari.setBounds(800, 170, 259, 26);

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
        jScrollPane1.setBounds(710, 220, 348, 109);

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("NIK/id petugas");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(90, 280, 139, 22);

        txt_idpetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_idpetugasActionPerformed(evt);
            }
        });
        getContentPane().add(txt_idpetugas);
        txt_idpetugas.setBounds(240, 280, 340, 26);

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setText("Ussername");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(90, 330, 101, 22);
        getContentPane().add(txt_username);
        txt_username.setBounds(240, 330, 340, 26);

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("Password");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(90, 370, 87, 22);
        getContentPane().add(txt_password);
        txt_password.setBounds(240, 370, 343, 26);

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setText("Nama");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(100, 410, 53, 22);
        getContentPane().add(txt_nama);
        txt_nama.setBounds(240, 410, 343, 26);

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setText("Telp");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(100, 450, 38, 22);

        txt_telp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_telpActionPerformed(evt);
            }
        });
        getContentPane().add(txt_telp);
        txt_telp.setBounds(240, 450, 343, 26);

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel7.setText("Hak akses");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(90, 500, 92, 22);

        cmb_level.setBackground(new java.awt.Color(153, 153, 153));
        cmb_level.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        cmb_level.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "admin", "petugas" }));
        getContentPane().add(cmb_level);
        cmb_level.setBounds(250, 500, 136, 30);

        jButton1.setBackground(new java.awt.Color(0, 153, 0));
        jButton1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton1.setText("save");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(100, 550, 90, 40);

        jButton2.setBackground(new java.awt.Color(51, 255, 51));
        jButton2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(200, 550, 95, 40);

        jButton3.setBackground(new java.awt.Color(255, 255, 51));
        jButton3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton3.setText("Refersh");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3);
        jButton3.setBounds(310, 550, 101, 40);

        jButton4.setBackground(new java.awt.Color(51, 0, 204));
        jButton4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton4.setText("Delete");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4);
        jButton4.setBounds(420, 550, 89, 40);

        jButton5.setBackground(new java.awt.Color(204, 0, 0));
        jButton5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton5.setText("Exit");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5);
        jButton5.setBounds(530, 550, 80, 40);

        jButton6.setBackground(new java.awt.Color(102, 102, 102));
        jButton6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton6.setText("CARI");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton6);
        jButton6.setBounds(610, 170, 110, 33);

        cmb_cari.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ID", "NAMA", " " }));
        cmb_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmb_cariActionPerformed(evt);
            }
        });
        getContentPane().add(cmb_cari);
        cmb_cari.setBounds(730, 170, 51, 26);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/register3.jpg"))); // NOI18N
        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 20, 1440, 780);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
     
         try {
           
            String sql = "UPDATE petugas SET nama_petugas=?, ussername=?, password=?, telp=?, level=? WHERE id_petugas=?";
            pst.executeUpdate();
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
            java.util.logging.Logger.getLogger(petugas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(petugas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(petugas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(petugas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new petugas().setVisible(true);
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
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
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
