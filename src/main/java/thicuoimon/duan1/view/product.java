/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package thicuoimon.duan1.view;

import java.util.HashSet;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import thicuoimon.duan1.dao.Impl.chatlieuDAOImpl;
import thicuoimon.duan1.dao.Impl.kichcoDAOImpl;
import thicuoimon.duan1.dao.Impl.kieudangDAOImpl;
import thicuoimon.duan1.dao.Impl.loaidegiayDAOImpl;
import thicuoimon.duan1.dao.Impl.loaigiayDAOImpl;
import thicuoimon.duan1.dao.Impl.mausacDAOImpl;
import thicuoimon.duan1.dao.Impl.sanphamDAOImpl;
import thicuoimon.duan1.dao.Impl.sanphamchitietDAOImpl;
import thicuoimon.duan1.dao.Impl.thuonghieuDAOImpl;
import thicuoimon.duan1.dao.Impl.xuatxuDAOImpl;
import thicuoimon.duan1.dao.sanphamDAO;
import thicuoimon.duan1.dao.sanphamchitietDAO;
import thicuoimon.duan1.entity.chatlieu;
import thicuoimon.duan1.entity.kichco;
import thicuoimon.duan1.entity.kieudang;
import thicuoimon.duan1.entity.loaidegiay;
import thicuoimon.duan1.entity.loaigiay;
import thicuoimon.duan1.entity.mausac;
import thicuoimon.duan1.entity.sanpham;
import thicuoimon.duan1.entity.sanphamchitiet;
import thicuoimon.duan1.entity.thuonghieu;
import thicuoimon.duan1.entity.xuatxu;

/**
 *
 * @author ADMIN
 */
public class product extends javax.swing.JPanel {

    private DefaultTableModel model = new DefaultTableModel();
    private sanphamDAO dao = new sanphamDAOImpl();
    private sanphamchitietDAO spctDAO = new sanphamchitietDAOImpl();
    private DefaultComboBoxModel<String> cbo = new DefaultComboBoxModel<>();

    public product() {
        initComponents();
        loadComboTrangThai();
        loadComboTrangThaiSPCT();
        loadCboMauSac();
        loadCboChatLieu();
        loadCboKieuDang();
        loadCboSize();
        loadCboThuongHieu();
        loadCboXuatXu();
        loadCboDeGiay();
        loadCboLoaiGiay();

        loadTable();

        loadTableSPCT(WIDTH);
    }

    private void loadComboTrangThai() {
        DefaultComboBoxModel<String> cbo = new DefaultComboBoxModel<>();
        cbo.addElement("Còn bán");
        cbo.addElement("Ngừng");

        cboTrangThai.setModel(cbo);
    }

    private void loadComboTrangThaiSPCT() {
        DefaultComboBoxModel<String> cbo = new DefaultComboBoxModel<>();
        cbo.addElement("Còn");
        cbo.addElement("Hết");

        cboTrangThaiSPCT.setModel(cbo);
    }

    private void loadTable() {
        model = (DefaultTableModel) tblSanPham.getModel();
        model.setRowCount(0);
        for (sanpham sp : dao.findAll()) {
            model.addRow(new Object[]{
                sp.getIdsanpham(),
                sp.getMasanpham(),
                sp.getTensanpham(),
                sp.getMota(),
                sp.isTrangthaisp() ? "Còn bán" : "Ngừng",
                sp.getNgaytao()
            });
        }
    }

    public String getTenMauSac(int id) {
        for (mausac ms : new mausacDAOImpl().findAll()) {
            if (ms.getIdmausac() == id) {
                return ms.getTenmausac();
            }
        }
        return "";
    }

    public String getTenLoaiGiay(int id) {
        for (loaigiay lg : new loaigiayDAOImpl().findAll()) {
            if (lg.getIdloaigiay() == id) {
                return lg.getTenloaigiay();
            }
        }
        return "";
    }

    private void loadCboMauSac() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();

        for (mausac ms : new mausacDAOImpl().findAll()) {
            model.addElement(ms.getTenmausac());
        }

        cboMauSac.setModel(model);
    }

    private void loadCboSize() {
        DefaultComboBoxModel<String> modelKC = new DefaultComboBoxModel<>();

        for (kichco kc : new kichcoDAOImpl().findAll()) {
            modelKC.addElement(kc.getTenkichco());
        }

        cboSize.setModel(modelKC);
    }

    private void loadCboLoaiGiay() {
        DefaultComboBoxModel<String> modelLG = new DefaultComboBoxModel<>();

        for (loaigiay lg : new loaigiayDAOImpl().findAll()) {
            modelLG.addElement(lg.getTenloaigiay());
        }

        cboLoaiGiay.setModel(modelLG);
    }

    private void loadCboThuongHieu() {
        DefaultComboBoxModel<String> modelTH = new DefaultComboBoxModel<>();

        for (thuonghieu th : new thuonghieuDAOImpl().findAll()) {
            modelTH.addElement(th.getTenthuonghieu());
        }

        cboThuongHieu.setModel(modelTH);
    }

    private void loadCboChatLieu() {
        DefaultComboBoxModel<String> modelCL = new DefaultComboBoxModel<>();

        for (chatlieu cl : new chatlieuDAOImpl().findAll()) {
            modelCL.addElement(cl.getTenchatlieu());
        }

        cboChatLieu.setModel(modelCL);
    }

    private void loadCboXuatXu() {
        DefaultComboBoxModel<String> modelXX = new DefaultComboBoxModel<>();

        for (xuatxu xx : new xuatxuDAOImpl().findAll()) {
            modelXX.addElement(xx.getTenxuatxu());
        }

        cboXuatXu.setModel(modelXX);
    }

    private void loadCboKieuDang() {
        DefaultComboBoxModel<String> modelKD = new DefaultComboBoxModel<>();

        for (kieudang kd : new kieudangDAOImpl().findAll()) {
            modelKD.addElement(kd.getTenkieudang());
        }

        cboKieuDang.setModel(modelKD);
    }

    private void loadCboDeGiay() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();

        for (loaidegiay ld : new loaidegiayDAOImpl().findAll()) {
            model.addElement(ld.getTenloaidegiay());
        }

        cboDeGiay.setModel(model);
    }

    public int getIdMauSac(String ten) {
        for (mausac ms : new mausacDAOImpl().findAll()) {
            if (ms.getTenmausac().equals(ten)) {
                return ms.getIdmausac();
            }
        }
        return -1;
    }

    public int getIdKichCo(String ten) {
        for (kichco kc : new kichcoDAOImpl().findAll()) {
            if (kc.getTenkichco().equals(ten)) {
                return kc.getIdkichco();
            }
        }
        return -1;
    }

    public int getIdThuongHieu(String ten) {
        for (thuonghieu th : new thuonghieuDAOImpl().findAll()) {
            if (th.getTenthuonghieu().equals(ten)) {
                return th.getIdthuonghieu();
            }
        }
        return -1;
    }

    public int getIdChatLieu(String ten) {
        for (chatlieu cl : new chatlieuDAOImpl().findAll()) {
            if (cl.getTenchatlieu().equals(ten)) {
                return cl.getIdchatlieu();
            }
        }
        return -1;
    }

    public int getIdKieuDang(String ten) {
        for (kieudang kd : new kieudangDAOImpl().findAll()) {
            if (kd.getTenkieudang().equals(ten)) {
                return kd.getIdkieudang();
            }
        }
        return -1;
    }

    public int getIdXuatXu(String ten) {
        for (xuatxu xx : new xuatxuDAOImpl().findAll()) {
            if (xx.getTenxuatxu().equals(ten)) {
                return xx.getIdxuatxu();
            }
        }
        return -1;
    }

    public int getIdLoaiDeGiay(String ten) {
        for (loaidegiay ld : new loaidegiayDAOImpl().findAll()) {
            if (ld.getTenloaidegiay().equals(ten)) {
                return ld.getIdloaidegiay();
            }
        }
        return -1;
    }

    public String getTenKichCo(int id) {
        for (kichco kc : new kichcoDAOImpl().findAll()) {
            if (kc.getIdkichco() == id) {
                return kc.getTenkichco();
            }
        }
        return "";
    }

    public String getTenThuongHieu(int id) {
        for (thuonghieu th : new thuonghieuDAOImpl().findAll()) {
            if (th.getIdthuonghieu() == id) {
                return th.getTenthuonghieu();
            }
        }
        return "";
    }

    public String getTenLoaiDeGiay(int id) {
        for (loaidegiay ld : new loaidegiayDAOImpl().findAll()) {
            if (ld.getIdloaidegiay() == id) {
                return ld.getTenloaidegiay();
            }
        }
        return "";
    }

    public String getTenKieuDang(int id) {
        for (kieudang kd : new kieudangDAOImpl().findAll()) {
            if (kd.getIdkieudang() == id) {
                return kd.getTenkieudang();
            }
        }
        return "";
    }

    public String getTenChatLieu(int id) {
        for (chatlieu cl : new chatlieuDAOImpl().findAll()) {
            if (cl.getIdchatlieu() == id) {
                return cl.getTenchatlieu();
            }
        }
        return "";
    }

    public String getTenXuatXu(int id) {
        for (xuatxu xx : new xuatxuDAOImpl().findAll()) {
            if (xx.getIdxuatxu() == id) {
                return xx.getTenxuatxu();
            }
        }
        return "";
    }

    private void loadTableSPCT(int idSP) {
        DefaultTableModel model = (DefaultTableModel) tblSPCT.getModel();
        model.setRowCount(0);

        List<sanphamchitiet> list = spctDAO.findByIDSanPham(idSP);

        for (sanphamchitiet sp : list) {
            model.addRow(new Object[]{
                sp.getIdsanphamchitiet(),
                sp.getMasanphamchitiet(),
                getTenLoaiGiay(sp.getIdloaigiay()),
                getTenThuongHieu(sp.getIdthuonghieu()),
                getTenLoaiDeGiay(sp.getIdloaidegiay()),
                getTenMauSac(sp.getIdmausac()),
                getTenKichCo(sp.getIdkichco()),
                getTenKieuDang(sp.getIdkieudang()),
                getTenChatLieu(sp.getIdchatlieu()),
                getTenXuatXu(sp.getIdxuatxu()),
                sp.getSoluong(),
                sp.getGiaban(),
                sp.isTrangthai() ? "Còn" : "Hết"
            });
        }
    }

    private void setSelectedItemCombo(JComboBox<String> cbo, String value) {
        for (int i = 0; i < cbo.getItemCount(); i++) {
            String item = cbo.getItemAt(i);

            if (item.trim().equalsIgnoreCase(value.trim())) {
                cbo.setSelectedIndex(i);
                return;
            }
        }
    }

    private boolean validateSanPham() {

            // ===== MÃ SP =====
    if (txtMaSP.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Mã sản phẩm không được để trống");
        txtMaSP.requestFocus();
        return false;
    }

    // (tuỳ chọn) format mã SP
    if (!txtMaSP.getText().trim().matches("SP[0-9]+")) {
        JOptionPane.showMessageDialog(this, "Mã SP phải dạng SP01, SP02...");
        txtMaSP.requestFocus();
        return false;
    }

    // ===== TÊN SP =====
    if (txtTen.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Tên sản phẩm không được để trống");
        txtTen.requestFocus();
        return false;
    }

    if (txtTen.getText().trim().length() < 3) {
        JOptionPane.showMessageDialog(this, "Tên sản phẩm phải >= 3 ký tự");
        txtTen.requestFocus();
        return false;
    }

    // ===== MÔ TẢ =====
    if (txtMoTa.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Mô tả không được để trống");
        txtMoTa.requestFocus();
        return false;
    }

    if (txtMoTa.getText().trim().length() < 5) {
        JOptionPane.showMessageDialog(this, "Mô tả quá ngắn");
        txtMoTa.requestFocus();
        return false;
    }

    // ===== TRẠNG THÁI =====
    if (cboTrangThai.getSelectedItem() == null) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn trạng thái");
        return false;
    }

    return true;
    }
    private void clearForm() {

    txtMaSP.setText("");
    txtTen.setText("");
    txtMoTa.setText("");

    cboTrangThai.setSelectedIndex(0);

    tblSanPham.clearSelection();
}
    public static void main(String[] args) {
        JFrame frame = new JFrame("Test SanPhamPanel");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 800);
        frame.setLocationRelativeTo(null);

        frame.add(new product()); // gắn panel vào frame

        frame.setVisible(true);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        txtMoTa = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSanPham = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnThem = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        btnSua = new javax.swing.JButton();
        txtMaSP = new javax.swing.JTextField();
        btnClear = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        btnXoa = new javax.swing.JButton();
        txtTen = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblSPCT = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        cboSize = new javax.swing.JComboBox<>();
        btnThemSPCT = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        btnSuaSPCT = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        btnClearSPCT = new javax.swing.JButton();
        btnXoaSPCT = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        cboKieuDang = new javax.swing.JComboBox<>();
        cboChatLieu = new javax.swing.JComboBox<>();
        cboDeGiay = new javax.swing.JComboBox<>();
        cboXuatXu = new javax.swing.JComboBox<>();
        jLabel13 = new javax.swing.JLabel();
        txtSoLuong = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        cboMauSac = new javax.swing.JComboBox<>();
        txtGia = new javax.swing.JTextField();
        txtMaSPCT = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        cboLoaiGiay = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        cboThuongHieu = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        cboTrangThaiSPCT = new javax.swing.JComboBox<>();

        jLabel5.setText("Trạng thái");

        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        tblSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Mã sản phẩm", "Tên sản phẩm", "Mô tả", "Trạng thái", "Người thêm"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSanPham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSanPhamMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSanPham);
        if (tblSanPham.getColumnModel().getColumnCount() > 0) {
            tblSanPham.getColumnModel().getColumn(0).setResizable(false);
            tblSanPham.getColumnModel().getColumn(1).setResizable(false);
            tblSanPham.getColumnModel().getColumn(2).setResizable(false);
            tblSanPham.getColumnModel().getColumn(3).setResizable(false);
            tblSanPham.getColumnModel().getColumn(4).setResizable(false);
            tblSanPham.getColumnModel().getColumn(5).setResizable(false);
        }

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setText("Sản phẩm");

        btnThem.setText("Thêm");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        jLabel2.setText("Mã sản phẩm");

        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnClear.setText("Làm mới");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        jLabel3.setText("Tên sản phẩm");

        btnXoa.setText("Xoá");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        txtTen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTenActionPerformed(evt);
            }
        });

        jLabel4.setText("Mô tả");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(txtTen))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(txtMaSP))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addGap(39, 39, 39)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtMoTa)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 289, Short.MAX_VALUE)))))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(249, 249, 249)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnClear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addGap(249, 249, 249)
                                    .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(244, 244, 244))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(459, 459, 459)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnClear, btnSua, btnThem, btnXoa});

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMaSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThem))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSua))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtMoTa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClear))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnXoa)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(144, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Sản phẩm", jPanel1);

        jLabel9.setText("Mã SPCT");

        tblSPCT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Id", "Mã", "Loại giày", "Thương hiệu", "Đế giày", "Màu", "Size", "Kiểu dáng", "Chất liệu", "Xuất xứ", "Số lượng", "Giá", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSPCT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSPCTMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblSPCT);
        if (tblSPCT.getColumnModel().getColumnCount() > 0) {
            tblSPCT.getColumnModel().getColumn(0).setResizable(false);
            tblSPCT.getColumnModel().getColumn(1).setResizable(false);
            tblSPCT.getColumnModel().getColumn(2).setResizable(false);
            tblSPCT.getColumnModel().getColumn(3).setResizable(false);
            tblSPCT.getColumnModel().getColumn(4).setResizable(false);
            tblSPCT.getColumnModel().getColumn(5).setResizable(false);
            tblSPCT.getColumnModel().getColumn(6).setResizable(false);
            tblSPCT.getColumnModel().getColumn(7).setResizable(false);
            tblSPCT.getColumnModel().getColumn(8).setResizable(false);
            tblSPCT.getColumnModel().getColumn(9).setResizable(false);
            tblSPCT.getColumnModel().getColumn(10).setResizable(false);
            tblSPCT.getColumnModel().getColumn(11).setResizable(false);
            tblSPCT.getColumnModel().getColumn(12).setResizable(false);
        }

        jLabel12.setText("Giá ");

        cboSize.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnThemSPCT.setText("Thêm");
        btnThemSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemSPCTActionPerformed(evt);
            }
        });

        jLabel15.setText("Kiểu dáng");

        btnSuaSPCT.setText("Sửa");
        btnSuaSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaSPCTActionPerformed(evt);
            }
        });

        jLabel16.setText("Chất liệu");

        jLabel17.setText("Đế giày");

        btnClearSPCT.setText("Clear");
        btnClearSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearSPCTActionPerformed(evt);
            }
        });

        btnXoaSPCT.setText("Xoá");
        btnXoaSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaSPCTActionPerformed(evt);
            }
        });

        jLabel18.setText("Xuất xứ");

        cboKieuDang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cboChatLieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cboDeGiay.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cboXuatXu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel13.setText("Số lượng");

        jLabel10.setText("Màu sắc");

        jLabel11.setText("Size");

        cboMauSac.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboMauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboMauSacActionPerformed(evt);
            }
        });

        jLabel6.setText("Loại giày");

        jLabel7.setText("Thương hiệu");

        cboLoaiGiay.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Thông tin chi tiết sản phẩm");

        cboThuongHieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel14.setText("Trạng thái");

        cboTrangThaiSPCT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1182, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(126, 126, 126)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel11)
                                        .addGap(39, 39, 39)
                                        .addComponent(cboSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel18)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cboXuatXu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel17)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cboDeGiay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(51, 51, 51)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel16)
                                    .addComponent(jLabel15)
                                    .addComponent(jLabel10))
                                .addGap(27, 27, 27)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cboChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboKieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(61, 61, 61)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel14)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cboTrangThaiSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cboThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel6)
                                        .addGap(43, 43, 43)
                                        .addComponent(cboLoaiGiay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel13)
                                            .addComponent(jLabel12))
                                        .addGap(57, 57, 57)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtSoLuong, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                                            .addComponent(txtGia)))
                                    .addComponent(jLabel9)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(104, 104, 104)
                                        .addComponent(txtMaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnClearSPCT)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btnSuaSPCT)
                                        .addComponent(btnThemSPCT)
                                        .addComponent(btnXoaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(375, 375, 375)
                        .addComponent(jLabel8)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {cboChatLieu, cboDeGiay, cboKieuDang, cboLoaiGiay, cboMauSac, cboSize, cboThuongHieu, cboXuatXu, jLabel10, jLabel11, jLabel15, jLabel16, jLabel17, jLabel18, jLabel6, jLabel7});

        jPanel2Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnClearSPCT, btnSuaSPCT, btnThemSPCT, btnXoaSPCT});

        jPanel2Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {txtGia, txtMaSPCT, txtSoLuong});

        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel9)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(txtMaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(1, 1, 1)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel12)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(txtGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(1, 1, 1)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(txtSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnThemSPCT)
                        .addGap(18, 18, 18)
                        .addComponent(btnSuaSPCT)
                        .addGap(18, 18, 18)
                        .addComponent(btnXoaSPCT)
                        .addGap(16, 16, 16)
                        .addComponent(btnClearSPCT)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(cboSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16)
                    .addComponent(cboChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(cboLoaiGiay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(cboXuatXu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(cboKieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(cboThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(cboDeGiay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(cboMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14)
                    .addComponent(cboTrangThaiSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {cboChatLieu, cboDeGiay, cboKieuDang, cboLoaiGiay, cboMauSac, cboSize, cboThuongHieu, cboXuatXu, jLabel10, jLabel11, jLabel15, jLabel16, jLabel17, jLabel18, jLabel6, jLabel7});

        jTabbedPane1.addTab("Chi tiết", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tblSanPhamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSanPhamMouseClicked
        int row = tblSanPham.getSelectedRow();

        if (row < 0) {
            return;
        }

        int idSP = Integer.parseInt(tblSanPham.getValueAt(row, 0).toString());

        loadTableSPCT(idSP);

        txtMaSP.setText(tblSanPham.getValueAt(row, 1).toString());
        txtTen.setText(tblSanPham.getValueAt(row, 2).toString());
        txtMoTa.setText(tblSanPham.getValueAt(row, 3).toString());

        String trangThai = tblSanPham.getValueAt(row, 4).toString();
        cboTrangThai.setSelectedIndex(trangThai.equalsIgnoreCase("Còn bán") ? 0 : 1);

        if (evt.getClickCount() == 2) {
            jTabbedPane1.setSelectedIndex(1);
        }
    }//GEN-LAST:event_tblSanPhamMouseClicked

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
       // 1. Validate cơ bản
    if (!validateSanPham()) {
        return;
    }

    // 2. Check trùng mã (nên có)
    if (dao.findByMa(txtMaSP.getText().trim()) != null) {
        JOptionPane.showMessageDialog(this, "Mã sản phẩm đã tồn tại");
        return;
    }

    // 3. Tạo object
    sanpham sp = new sanpham();
        
    sp.setMasanpham(txtMaSP.getText().trim());
    sp.setTensanpham(txtTen.getText().trim());
    sp.setMota(txtMoTa.getText().trim());

    // nếu DB có ngaytao
    sp.setNgaytao(new java.util.Date());

    // 4. Gọi DAO create (của bạn)
    dao.create(sp);

    // 5. Thông báo
    JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công");

    // 6. Load lại bảng
    loadTable();

    // 7. Clear form
    clearForm();
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed

    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
    clearForm();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
            // 1. Lấy dòng đang chọn
    int row = tblSanPham.getSelectedRow();

    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần xóa");
        return;
    }

    // 2. Lấy ID (cột ID trong JTable)
    int id = Integer.parseInt(tblSanPham.getValueAt(row, 0).toString());

    // 3. Xác nhận
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa?",
            "Xác nhận",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    // 4. Gọi DAO
    dao.deleteById(id);

    // 5. Thông báo
    JOptionPane.showMessageDialog(this, "Xóa thành công");

    // 6. Load lại bảng
    loadTable();

    // 7. Clear form
    clearForm();
    }//GEN-LAST:event_btnXoaActionPerformed

    private void txtTenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTenActionPerformed

    private void tblSPCTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSPCTMouseClicked
        int row = tblSPCT.getSelectedRow();
        if (row < 0) {
            return;
        }

// 👉 TextField
        txtMaSPCT.setText(tblSPCT.getValueAt(row, 1).toString());
        txtSoLuong.setText(tblSPCT.getValueAt(row, 10).toString());
        txtGia.setText(tblSPCT.getValueAt(row, 11).toString());

// 👉 Hàm set an toàn cho ComboBox
        setSelectedItemCombo(cboLoaiGiay, tblSPCT.getValueAt(row, 2).toString());
        setSelectedItemCombo(cboDeGiay, tblSPCT.getValueAt(row, 4).toString());
        setSelectedItemCombo(cboThuongHieu, tblSPCT.getValueAt(row, 3).toString());
        setSelectedItemCombo(cboMauSac, tblSPCT.getValueAt(row, 5).toString());
        setSelectedItemCombo(cboSize, tblSPCT.getValueAt(row, 6).toString());
        setSelectedItemCombo(cboKieuDang, tblSPCT.getValueAt(row, 7).toString());
        setSelectedItemCombo(cboChatLieu, tblSPCT.getValueAt(row, 8).toString());
        setSelectedItemCombo(cboXuatXu, tblSPCT.getValueAt(row, 9).toString());

// 👉 Trạng thái
        setSelectedItemCombo(cboTrangThaiSPCT, tblSPCT.getValueAt(row, 12).toString());

    }//GEN-LAST:event_tblSPCTMouseClicked

    private void btnThemSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemSPCTActionPerformed

    }//GEN-LAST:event_btnThemSPCTActionPerformed

    private void btnSuaSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaSPCTActionPerformed

    }//GEN-LAST:event_btnSuaSPCTActionPerformed

    private void btnClearSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearSPCTActionPerformed

    }//GEN-LAST:event_btnClearSPCTActionPerformed

    private void btnXoaSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaSPCTActionPerformed

    }//GEN-LAST:event_btnXoaSPCTActionPerformed

    private void cboMauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboMauSacActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboMauSacActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnClearSPCT;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnSuaSPCT;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnThemSPCT;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXoaSPCT;
    private javax.swing.JComboBox<String> cboChatLieu;
    private javax.swing.JComboBox<String> cboDeGiay;
    private javax.swing.JComboBox<String> cboKieuDang;
    private javax.swing.JComboBox<String> cboLoaiGiay;
    private javax.swing.JComboBox<String> cboMauSac;
    private javax.swing.JComboBox<String> cboSize;
    private javax.swing.JComboBox<String> cboThuongHieu;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JComboBox<String> cboTrangThaiSPCT;
    private javax.swing.JComboBox<String> cboXuatXu;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tblSPCT;
    private javax.swing.JTable tblSanPham;
    private javax.swing.JTextField txtGia;
    private javax.swing.JTextField txtMaSP;
    private javax.swing.JTextField txtMaSPCT;
    private javax.swing.JTextField txtMoTa;
    private javax.swing.JTextField txtSoLuong;
    private javax.swing.JTextField txtTen;
    // End of variables declaration//GEN-END:variables
}
