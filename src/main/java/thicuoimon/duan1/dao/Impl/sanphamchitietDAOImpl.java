package thicuoimon.duan1.dao.Impl;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import thicuoimon.duan1.dao.sanphamchitietDAO;
import thicuoimon.duan1.entity.sanphamchitiet;
import thicuoimon.duan1.util.XJdbc;
import thicuoimon.duan1.util.XQuery;

public class sanphamchitietDAOImpl implements sanphamchitietDAO {

    private final String fillALLSQL = """
        SELECT spct.*
        FROM san_pham_chi_tiet spct
        JOIN thuong_hieu th ON spct.idthuonghieu = th.idthuonghieu
        JOIN mau_sac ms ON spct.idmausac = ms.idmausac
        JOIN kich_co kc ON spct.idkichco = kc.idkichco
        JOIN xuat_xu xx ON spct.idxuatxu = xx.idxuatxu
        JOIN chat_lieu cl ON spct.idchatlieu = cl.idchatlieu
        JOIN kieu_dang kd ON spct.idkieudang = kd.idkieudang
        JOIN loai_giay lg ON spct.idloaigiay = lg.idloaigiay
        JOIN loai_de_giay ldg ON spct.idloaidegiay = ldg.idloaidegiay
        WHERE spct.trangthai = 1
          AND th.trangthaian = 1
          AND ms.trangthaian = 1
          AND kc.trangthaian = 1
          AND xx.trangthaian = 1
          AND cl.trangthaian = 1
          AND kd.trangthaian = 1
          AND lg.trangthaian = 1
          AND ldg.trangthaian = 1
        ORDER BY spct.idsanphamchitiet DESC
        """;

    // Đã sửa đúng 12 dấu ? + giá trị mặc định 1 = 13 cột
    private final String createSQL = """
        INSERT INTO san_pham_chi_tiet(
            idsanpham, idthuonghieu, idloaigiay, idkichco, idmausac, idxuatxu,
            idchatlieu, idloaidegiay, idkieudang, masanphamchitiet, giaban, soluong, trangthai
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 1)
        """;

    private final String updateSQL = """
        UPDATE san_pham_chi_tiet
        SET idsanpham = ?, idthuonghieu = ?, idloaigiay = ?, idkichco = ?, idmausac = ?, idxuatxu = ?,
            idchatlieu = ?, idloaidegiay = ?, idkieudang = ?, giaban = ?, soluong = ?, trangthai = ?
        WHERE idsanphamchitiet = ?
        """;

    // Xóa mềm biến thể sản phẩm chi tiết để tránh lỗi khóa ngoại với hoa_don_chi_tiet
    private final String deleteSQL = "UPDATE san_pham_chi_tiet SET trangthai = 0 WHERE idsanphamchitiet = ?";

    private final String findByIdSP = """
        SELECT spct.*
        FROM san_pham_chi_tiet spct
        JOIN thuong_hieu th ON spct.idthuonghieu = th.idthuonghieu
        JOIN mau_sac ms ON spct.idmausac = ms.idmausac
        JOIN kich_co kc ON spct.idkichco = kc.idkichco
        JOIN xuat_xu xx ON spct.idxuatxu = xx.idxuatxu
        JOIN chat_lieu cl ON spct.idchatlieu = cl.idchatlieu
        JOIN kieu_dang kd ON spct.idkieudang = kd.idkieudang
        JOIN loai_giay lg ON spct.idloaigiay = lg.idloaigiay
        JOIN loai_de_giay ldg ON spct.idloaidegiay = ldg.idloaidegiay
        WHERE spct.idsanpham = ?
          AND spct.trangthai = 1
          AND th.trangthaian = 1
          AND ms.trangthaian = 1
          AND kc.trangthaian = 1
          AND xx.trangthaian = 1
          AND cl.trangthaian = 1
          AND kd.trangthaian = 1
          AND lg.trangthaian = 1
          AND ldg.trangthaian = 1
        ORDER BY spct.idsanphamchitiet DESC
        """;

    private final String findById = """
        SELECT idsanphamchitiet, idsanpham, idthuonghieu, idloaigiay, idkichco, idmausac, idxuatxu,
               idchatlieu, idloaidegiay, idkieudang, masanphamchitiet, giaban, soluong, trangthai
        FROM san_pham_chi_tiet
        WHERE idsanphamchitiet = ?
        """;

    private final String findByMa = """
        SELECT idsanphamchitiet, idsanpham, idthuonghieu, idloaigiay, idkichco, idmausac, idxuatxu,
               idchatlieu, idloaidegiay, idkieudang, masanphamchitiet, giaban, soluong, trangthai
        FROM san_pham_chi_tiet
        WHERE masanphamchitiet = ?
        """;

    private final String updateslspkhithemvaogh = "UPDATE san_pham_chi_tiet SET soluong = ? WHERE idsanphamchitiet = ? AND trangthai = 1";
    private final String updateslkhihethang = "UPDATE san_pham_chi_tiet SET trangthai = 0 WHERE soluong <= 0 AND idsanphamchitiet = ?";
    private final String updatelaislkhixoa = "UPDATE san_pham_chi_tiet SET trangthai = 1, soluong = ? WHERE idsanphamchitiet = ?";

    @Override
    public sanphamchitiet create(sanphamchitiet entity) {
        Object[] value = {
            entity.getIdsanpham(),
            entity.getIdthuonghieu(),
            entity.getIdloaigiay(),
            entity.getIdkichco(),
            entity.getIdmausac(),
            entity.getIdxuatxu(),
            entity.getIdchatlieu(),
            entity.getIdloaidegiay(),
            entity.getIdkieudang(),
            entity.getMasanphamchitiet(),
            entity.getGiaban(),
            entity.getSoluong()
        };
        XJdbc.executeUpdate(createSQL, value);
        return entity;
    }

    @Override
    public void update(sanphamchitiet entity) {
        Object[] value = {
            entity.getIdsanpham(),
            entity.getIdthuonghieu(),
            entity.getIdloaigiay(),
            entity.getIdkichco(),
            entity.getIdmausac(),
            entity.getIdxuatxu(),
            entity.getIdchatlieu(),
            entity.getIdloaidegiay(),
            entity.getIdkieudang(),
            entity.getGiaban(),
            entity.getSoluong(),
            entity.isTrangthai(),
            entity.getIdsanphamchitiet()
        };
        XJdbc.executeUpdate(updateSQL, value);
    }

    @Override
    public void updateslspkhithemvaogh(sanphamchitiet entity) {
        Object[] value = {
            entity.getSoluong(),
            entity.getIdsanphamchitiet()
        };
        XJdbc.executeUpdate(updateslspkhithemvaogh, value);
    }

    @Override
    public void deleteById(Integer id) {
        XJdbc.executeUpdate(deleteSQL, id);
    }

    @Override
    public List<sanphamchitiet> findAll() {
        return XQuery.getBeanList(sanphamchitiet.class, fillALLSQL);
    }

    @Override
    public sanphamchitiet findById(Integer id) {
        return XQuery.getSingleBean(sanphamchitiet.class, findById, id);
    }

    @Override
    public List<sanphamchitiet> findByIDSanPham(int id) {
        return XQuery.getBeanList(sanphamchitiet.class, findByIdSP, id);
    }

    @Override
    public List<sanphamchitiet> BoLoc(String thuonghieu, String xuatxu, String loaigiay, String thuTuGia) {
        // Đã sửa khớp đúng thứ tự tham số: xuatxu -> loaigiay -> thuonghieu
        String boloc = """
            SELECT spct.idsanphamchitiet, spct.idsanpham, spct.idthuonghieu, spct.idloaigiay,
                   spct.idkichco, spct.idmausac, spct.idxuatxu, spct.idchatlieu, spct.idloaidegiay,
                   spct.idkieudang, spct.masanphamchitiet, spct.giaban, spct.soluong, spct.trangthai
            FROM san_pham_chi_tiet spct
            JOIN xuat_xu xx ON xx.idxuatxu = spct.idxuatxu
            JOIN loai_giay lg ON lg.idloaigiay = spct.idloaigiay
            JOIN thuong_hieu th ON th.idthuonghieu = spct.idthuonghieu
            WHERE spct.trangthai = 1
              AND (? = N'Tất cả' OR xx.tenxuatxu = ?)
              AND (? = N'Tất cả' OR lg.tenloaigiay = ?)
              AND (? = N'Tất cả' OR th.tenthuonghieu = ?)
            """;

        if ("Giá Từ Cao Đến Thấp".equalsIgnoreCase(thuTuGia)) {
            boloc += " ORDER BY spct.giaban DESC";
        } else if ("Giá Từ Thấp Đến Cao".equalsIgnoreCase(thuTuGia)) {
            boloc += " ORDER BY spct.giaban ASC";
        } else {
            boloc += " ORDER BY spct.idsanphamchitiet DESC";
        }

        return XQuery.getBeanList(sanphamchitiet.class, boloc,
                xuatxu, xuatxu, loaigiay, loaigiay, thuonghieu, thuonghieu);
    }

    @Override
    public void deleteTT() {
        // Loại bỏ bảng day_giay không tồn tại và chuyển sang ẩn mềm thay vì DELETE cứng
        String[] bangThuocTinh = {
            "thuong_hieu:idthuonghieu",
            "kich_co:idkichco",
            "mau_sac:idmausac",
            "chat_lieu:idchatlieu",
            "loai_de_giay:idloaidegiay",
            "loai_giay:idloaigiay",
            "xuat_xu:idxuatxu",
            "kieu_dang:idkieudang"
        };
        StringBuilder sb = new StringBuilder("UPDATE san_pham_chi_tiet SET trangthai = 0 WHERE ");
        for (int i = 0; i < bangThuocTinh.length; i++) {
            String[] parts = bangThuocTinh[i].split(":");
            if (i > 0) {
                sb.append(" OR ");
            }
            sb.append(parts[1]).append(" NOT IN (SELECT ").append(parts[1])
              .append(" FROM ").append(parts[0]).append(" WHERE trangthaian = 1)");
        }
        XJdbc.executeUpdate(sb.toString());
    }

    @Override
    public List<Integer> getIdSanPhamBiAnhHuong(String tenCot, int idThuocTinh) {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT DISTINCT idsanpham FROM san_pham_chi_tiet WHERE " + tenCot + " = ?";
        try (ResultSet rs = XJdbc.executeQuery(sql, idThuocTinh)) {
            while (rs.next()) {
                ids.add(rs.getInt("idsanpham"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ids;
    }

    @Override
    public sanphamchitiet findByMa(String ma) {
        return XQuery.getSingleBean(sanphamchitiet.class, findByMa, ma);
    }

    @Override
    public void xoaMemTheoThuocTinh(String tenCot, int idThuocTinh) {
        String sql = "UPDATE san_pham_chi_tiet SET trangthai = 0 WHERE " + tenCot + " = ?";
        XJdbc.executeUpdate(sql, idThuocTinh);
    }

    @Override
    public void updateslkhihethang(sanphamchitiet entity) {
        Object[] values = {entity.getIdsanphamchitiet()};
        XJdbc.executeUpdate(updateslkhihethang, values);
    }

    @Override
    public void updateslkhixoa(sanphamchitiet entity) {
        Object[] values = {
            entity.getSoluong(),
            entity.getIdsanphamchitiet()
        };
        XJdbc.executeUpdate(updatelaislkhixoa, values);
    }

    // Kiểm tra trùng tổ hợp biến thể sản phẩm (tránh tạo 2 biến thể giống hệt thuộc tính)
    public boolean existsBienThe(sanphamchitiet spct) {
        String sql = """
            SELECT COUNT(*) FROM san_pham_chi_tiet
            WHERE idsanpham = ? AND idthuonghieu = ? AND idloaigiay = ?
              AND idkichco = ? AND idmausac = ? AND idxuatxu = ?
              AND idchatlieu = ? AND idloaidegiay = ? AND idkieudang = ?
              AND trangthai = 1
            """;
        Object count = XJdbc.getValue(sql,
                spct.getIdsanpham(), spct.getIdthuonghieu(), spct.getIdloaigiay(),
                spct.getIdkichco(), spct.getIdmausac(), spct.getIdxuatxu(),
                spct.getIdchatlieu(), spct.getIdloaidegiay(), spct.getIdkieudang());
        return count != null && Integer.parseInt(count.toString()) > 0;
    }

    // Kiểm tra tồn kho khả dụng trước khi thêm vào giỏ hàng
    public boolean kiemTraDuTonKho(int idSpct, int soLuongCanMua) {
        if (soLuongCanMua <= 0) {
            return false;
        }
        sanphamchitiet spct = findById(idSpct);
        return spct != null && spct.isTrangthai() && spct.getSoluong() >= soLuongCanMua;
    }
}
