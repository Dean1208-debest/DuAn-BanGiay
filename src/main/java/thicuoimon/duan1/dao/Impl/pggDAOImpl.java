package thicuoimon.duan1.dao.Impl;

import java.util.Date;
import java.util.List;
import thicuoimon.duan1.dao.pggDAO;
import thicuoimon.duan1.entity.phieugiamgia;
import thicuoimon.duan1.util.XAuth;
import thicuoimon.duan1.util.XJdbc;
import thicuoimon.duan1.util.XQuery;

public class pggDAOImpl implements pggDAO {

    private final String FIND_ALL_SQL = "SELECT * FROM phieu_giam_gia WHERE trangthaian = 1 ORDER BY idphieugiamgia DESC";
    private final String FIND_BY_ID = "SELECT * FROM phieu_giam_gia WHERE idphieugiamgia = ? AND trangthaian = 1";
    private final String FIND_BY_NAME = "SELECT * FROM phieu_giam_gia WHERE (maphieugiamgia LIKE ? OR tenphieugiamgia LIKE ?) AND trangthaian = 1 ORDER BY idphieugiamgia DESC";
    private final String CREATE_SQL = """
        INSERT INTO phieu_giam_gia (
            maphieugiamgia, tenphieugiamgia, loaigiamgia, giatrigiam, dontoithieu, giamtoida,
            soluong, thoigianbatdau, thoigianketthuc, trangthaipgg, nguoitao, nguoisua,
            nguoixoa, ngaytao, ngaysua, ngayxoa, trangthaian
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
    private final String UPDATE_SQL = """
        UPDATE phieu_giam_gia
        SET maphieugiamgia = ?, tenphieugiamgia = ?, loaigiamgia = ?, giatrigiam = ?,
            dontoithieu = ?, giamtoida = ?, soluong = ?, thoigianbatdau = ?,
            thoigianketthuc = ?, trangthaipgg = ?, nguoitao = ?, nguoisua = ?,
            nguoixoa = ?, ngaytao = ?, ngaysua = ?, ngayxoa = ?
        WHERE idphieugiamgia = ?
        """;
    private final String DELETE_SQL = """
        UPDATE phieu_giam_gia
        SET trangthaian = 0,
            trangthaipgg = 0,
            nguoixoa = ?,
            ngayxoa = GETDATE()
        WHERE idphieugiamgia = ?
        """;
    private final String FIND_BY_DATE_RANGE = "SELECT * FROM phieu_giam_gia WHERE thoigianbatdau >= ? AND thoigianketthuc <= ? AND trangthaian = 1 ORDER BY idphieugiamgia DESC";
    private final String FIND_ALL_ACTIVE_PGG = "SELECT * FROM phieu_giam_gia WHERE trangthaipgg = 1 AND trangthaian = 1 AND soluong > 0 ORDER BY idphieugiamgia DESC";
    private final String UPDATE_SL_SAU_THANH_TOAN = """
        UPDATE phieu_giam_gia
        SET soluong = ?,
            trangthaipgg = CASE WHEN ? <= 0 THEN 0 ELSE trangthaipgg END
        WHERE idphieugiamgia = ?
        """;

    @Override
    public phieugiamgia create(phieugiamgia p) {
        String nguoiTao = (p.getNguoitao() != null) ? p.getNguoitao()
                : (XAuth.user != null ? XAuth.user.getManhanvien() : "admin");
        Object[] values = {
            p.getMaphieugiamgia(),
            p.getTenphieugiamgia(),
            p.isLoaigiamgia(),
            p.getGiatrigiam(),
            p.getDontoithieu(),
            p.getGiamtoida(),
            p.getSoluong(),
            p.getThoigianbatdau(),
            p.getThoigianketthuc(),
            p.isTrangthaipgg(),
            nguoiTao,
            p.getNguoisua(),
            p.getNguoixoa(),
            p.getNgaytao() != null ? p.getNgaytao() : new Date(),
            p.getNgaysua(),
            p.getNgayxoa(),
            true
        };
        XJdbc.executeUpdate(CREATE_SQL, values);
        return p;
    }

    @Override
    public void update(phieugiamgia p) {
        String nguoiSua = (XAuth.user != null) ? XAuth.user.getManhanvien() : p.getNguoisua();
        Object[] values = {
            p.getMaphieugiamgia(),
            p.getTenphieugiamgia(),
            p.isLoaigiamgia(),
            p.getGiatrigiam(),
            p.getDontoithieu(),
            p.getGiamtoida(),
            p.getSoluong(),
            p.getThoigianbatdau(),
            p.getThoigianketthuc(),
            p.isTrangthaipgg(),
            p.getNguoitao(),
            nguoiSua,
            p.getNguoixoa(),
            p.getNgaytao(),
            new Date(),
            p.getNgayxoa(),
            p.getIdphieugiamgia()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
    }

    @Override
    public void deleteById(Integer id) {
        String nguoiXoa = (XAuth.user != null) ? XAuth.user.getManhanvien() : "admin";
        XJdbc.executeUpdate(DELETE_SQL, nguoiXoa, id);
    }

    @Override
    public List<phieugiamgia> findAll() {
        capNhatTrangThaiHetHieuLuc();
        return XQuery.getBeanList(phieugiamgia.class, FIND_ALL_SQL);
    }

    @Override
    public phieugiamgia findById(Integer id) {
        return XQuery.getSingleBean(phieugiamgia.class, FIND_BY_ID, id);
    }

    @Override
    public List<phieugiamgia> findByTenPhieu(String keyword) {
        String pattern = "%" + (keyword == null ? "" : keyword.trim()) + "%";
        return XQuery.getBeanList(phieugiamgia.class, FIND_BY_NAME, pattern, pattern);
    }

    @Override
    public List<phieugiamgia> findByDateRange(Date tuNgay, Date denNgay) {
        return XQuery.getBeanList(phieugiamgia.class, FIND_BY_DATE_RANGE, tuNgay, denNgay);
    }

    @Override
    public phieugiamgia findByMa(String ma) {
        String sql = "SELECT * FROM phieu_giam_gia WHERE maphieugiamgia = ? AND trangthaian = 1";
        return XQuery.getSingleBean(phieugiamgia.class, sql, ma);
    }

    @Override
    public void capNhatTrangThaiHetHieuLuc() {
        String sql = """
            UPDATE phieu_giam_gia
            SET trangthaipgg = 0,
                nguoisua = N'Hệ thống',
                ngaysua = GETDATE()
            WHERE trangthaipgg = 1
              AND trangthaian = 1
              AND (thoigianketthuc < CAST(GETDATE() AS DATE) OR soluong <= 0)
            """;
        XJdbc.executeUpdate(sql);
    }

    @Override
    public List<phieugiamgia> findalltrangthaipgg() {
        capNhatTrangThaiHetHieuLuc();
        return XQuery.getBeanList(phieugiamgia.class, FIND_ALL_ACTIVE_PGG);
    }

    @Override
    public void updateslsaukhithanhtoan(phieugiamgia entity) {
        int soLuongConLai = Math.max(0, entity.getSoluong());
        Object[] values = {
            soLuongConLai,
            soLuongConLai,
            entity.getIdphieugiamgia()
        };
        XJdbc.executeUpdate(UPDATE_SL_SAU_THANH_TOAN, values);
    }
}
