package thicuoimon.duan1.view;

import java.awt.Cursor;
import javax.swing.JOptionPane;
import thicuoimon.duan1.dao.Impl.nhanvienDAOImpl;
import thicuoimon.duan1.entity.nhanvien;
import thicuoimon.duan1.util.EmailUtil;

public class quenmk extends javax.swing.JDialog {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private final nhanvienDAOImpl nvDAO = new nhanvienDAOImpl();

    public quenmk(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setTitle("Quên mật khẩu - ShoesVIP");
        this.setLocationRelativeTo(null);
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_REGEX);
    }

    private void xuLyDatLaiMatKhau() {
        String email = txt_nhapemail.getText().trim();

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập email đăng nhập!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            txt_nhapemail.requestFocus();
            return;
        }

        if (!isValidEmail(email)) {
            JOptionPane.showMessageDialog(this, "Định dạng email không hợp lệ!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            txt_nhapemail.requestFocus();
            return;
        }

        nhanvien nv = nvDAO.findByEmail(email);
        if (nv == null) {
            JOptionPane.showMessageDialog(this, "Email không tồn tại trong hệ thống!", "Thông báo", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!nv.isTrangthaian()) {
            JOptionPane.showMessageDialog(this, "Tài khoản này đã ngừng hoạt động, không thể đặt lại mật khẩu!", "Từ chối", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Hệ thống sẽ tạo mật khẩu mới và gửi về email: " + email + "\nBạn có muốn tiếp tục?",
                "Xác nhận đặt lại mật khẩu",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        btn_dat.setEnabled(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        try {
            String newPassword = EmailUtil.generateRandomPassword();
            // Gửi email thành công trước rồi mới cập nhật mật khẩu xuống DB để tránh mất tài khoản khi lỗi mạng
            EmailUtil.sendResetPasswordEmail(email, nv.getHovaten(), newPassword);

            nv.setMatkhau(newPassword);
            nvDAO.update(nv);

            JOptionPane.showMessageDialog(this, "Mật khẩu mới đã được gửi đến email của bạn!\nVui lòng kiểm tra hộp thư đến hoặc thư rác (Spam).");
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Đặt lại mật khẩu thất bại: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            btn_dat.setEnabled(true);
            setCursor(Cursor.getDefaultCursor());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField2 = new javax.swing.JTextField();
        jSlider1 = new javax.swing.JSlider();
        jLabel1 = new javax.swing.JLabel();
        txt_nhapemail = new javax.swing.JTextField();
        btn_dat = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        jTextField2.setText("jTextField2");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Vui lòng nhập email đăng nhập của bạn để đặt lại mật khẩu");

        txt_nhapemail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_nhapemailActionPerformed(evt);
            }
        });

        btn_dat.setBackground(new java.awt.Color(102, 102, 102));
        btn_dat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_dat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/forgot.png"))); // NOI18N
        btn_dat.setText("Đặt lại mật khẩu");
        btn_dat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_datActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("Quên Mật Khẩu");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(170, 170, 170)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 513, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(70, 70, 70)
                                .addComponent(txt_nhapemail, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(173, 173, 173)
                                .addComponent(btn_dat)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel2)
                .addGap(28, 28, 28)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(txt_nhapemail, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(btn_dat)
                .addContainerGap(47, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_datActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_datActionPerformed
        xuLyDatLaiMatKhau();
    }//GEN-LAST:event_btn_datActionPerformed

    private void txt_nhapemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_nhapemailActionPerformed
        xuLyDatLaiMatKhau();
    }//GEN-LAST:event_txt_nhapemailActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(quenmk.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                quenmk dialog = new quenmk(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_dat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JSlider jSlider1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField txt_nhapemail;
    // End of variables declaration//GEN-END:variables
}
