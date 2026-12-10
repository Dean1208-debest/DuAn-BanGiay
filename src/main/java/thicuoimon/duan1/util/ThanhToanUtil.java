package thicuoimon.duan1.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import thicuoimon.duan1.entity.hoadonchitiet;
import thicuoimon.duan1.entity.phieugiamgia;

public class ThanhToanUtil {

    // Tính tổng tiền hàng chưa giảm từ danh sách giỏ hàng
    public static BigDecimal tinhTongTienHang(List<hoadonchitiet> gioHang) {
        if (gioHang == null || gioHang.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal tong = BigDecimal.ZERO;
        for (hoadonchitiet item : gioHang) {
            if (item.getThanhtien() != null) {
                tong = tong.add(item.getThanhtien());
            } else if (item.getDongia() != null && item.getSoluong() > 0) {
                tong = tong.add(item.getDongia().multiply(BigDecimal.valueOf(item.getSoluong())));
            }
        }
        return tong;
    }

    // Kiểm tra điều kiện áp dụng phiếu giảm giá (trả về null nếu hợp lệ, trả về thông báo lỗi nếu không đủ điều kiện)
    public static String kiemTraDieuKienVoucher(phieugiamgia pgg, BigDecimal tongTienHang) {
        if (pgg == null) {
            return "Phiếu giảm giá không tồn tại.";
        }
        if (!pgg.isTrangthaian() || !pgg.isTrangthaipgg()) {
            return "Phiếu giảm giá này đã ngừng hoạt động hoặc hết hiệu lực.";
        }
        if (pgg.getSoluong() <= 0) {
            return "Phiếu giảm giá đã hết lượt sử dụng.";
        }

        LocalDate homNay = LocalDate.now();
        LocalDate ngayBatDau = toLocalDate(pgg.getThoigianbatdau());
        LocalDate ngayKetThuc = toLocalDate(pgg.getThoigianketthuc());

        if (ngayBatDau != null && homNay.isBefore(ngayBatDau)) {
            return "Phiếu giảm giá chưa đến thời gian áp dụng.";
        }
        if (ngayKetThuc != null && homNay.isAfter(ngayKetThuc)) {
            return "Phiếu giảm giá đã hết hạn sử dụng.";
        }

        BigDecimal tong = (tongTienHang != null) ? tongTienHang : BigDecimal.ZERO;
        BigDecimal donToiThieu = (pgg.getDontoithieu() != null) ? pgg.getDontoithieu() : BigDecimal.ZERO;

        if (tong.compareTo(donToiThieu) < 0) {
            return "Đơn hàng chưa đạt giá trị tối thiểu (" + donToiThieu.toPlainString() + " VNĐ) để áp dụng mã này.";
        }
        return null;
    }

    // Tính số tiền được giảm (loaigiamgia = true: giảm %, false: giảm tiền mặt)
    public static BigDecimal tinhSoTienGiam(phieugiamgia pgg, BigDecimal tongTienHang) {
        if (pgg == null || tongTienHang == null || tongTienHang.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        if (kiemTraDieuKienVoucher(pgg, tongTienHang) != null) {
            return BigDecimal.ZERO;
        }

        BigDecimal soTienGiam;
        if (pgg.isLoaigiamgia()) {
            // Giảm theo phần trăm (%)
            BigDecimal phanTram = BigDecimal.valueOf(pgg.getGiatrigiam())
                    .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
            soTienGiam = tongTienHang.multiply(phanTram).setScale(0, RoundingMode.HALF_UP);

            // Áp dụng mức giảm tối đa nếu có
            if (pgg.getGiamtoida() > 0) {
                BigDecimal giamToiDa = BigDecimal.valueOf(pgg.getGiamtoida());
                if (soTienGiam.compareTo(giamToiDa) > 0) {
                    soTienGiam = giamToiDa;
                }
            }
        } else {
            // Giảm trực tiếp số tiền cố định (VNĐ)
            soTienGiam = BigDecimal.valueOf(pgg.getGiatrigiam());
        }

        // Không giảm vượt quá tổng tiền đơn hàng
        if (soTienGiam.compareTo(tongTienHang) > 0) {
            soTienGiam = tongTienHang;
        }
        return soTienGiam.max(BigDecimal.ZERO);
    }

    // Tính tổng tiền khách cần thanh toán sau khi trừ giảm giá
    public static BigDecimal tinhThanhTienSauGiam(BigDecimal tongTienHang, BigDecimal soTienGiam) {
        BigDecimal tong = (tongTienHang != null) ? tongTienHang : BigDecimal.ZERO;
        BigDecimal giam = (soTienGiam != null) ? soTienGiam : BigDecimal.ZERO;
        return tong.subtract(giam).max(BigDecimal.ZERO);
    }

    // Tính tiền thừa trả lại khách (trả về số âm nếu khách đưa thiếu tiền)
    public static BigDecimal tinhTienThua(BigDecimal tienKhachDua, BigDecimal tongThanhToan) {
        BigDecimal khachDua = (tienKhachDua != null) ? tienKhachDua : BigDecimal.ZERO;
        BigDecimal canTra = (tongThanhToan != null) ? tongThanhToan : BigDecimal.ZERO;
        return khachDua.subtract(canTra);
    }

    // Tự động chọn phiếu giảm giá mang lại mức giảm cao nhất cho đơn hàng hiện tại
    public static phieugiamgia chonVoucherTotNhat(List<phieugiamgia> danhSachPgg, BigDecimal tongTienHang) {
        if (danhSachPgg == null || danhSachPgg.isEmpty() || tongTienHang == null) {
            return null;
        }
        phieugiamgia bestVoucher = null;
        BigDecimal maxDiscount = BigDecimal.ZERO;

        for (phieugiamgia pgg : danhSachPgg) {
            if (kiemTraDieuKienVoucher(pgg, tongTienHang) == null) {
                BigDecimal discount = tinhSoTienGiam(pgg, tongTienHang);
                if (discount.compareTo(maxDiscount) > 0) {
                    maxDiscount = discount;
                    bestVoucher = pgg;
                }
            }
        }
        return bestVoucher;
    }

    private static LocalDate toLocalDate(Date date) {
        if (date == null) {
            return null;
        }
        if (date instanceof java.sql.Date) {
            return ((java.sql.Date) date).toLocalDate();
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
