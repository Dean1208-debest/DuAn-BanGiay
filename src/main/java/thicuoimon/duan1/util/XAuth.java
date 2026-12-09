/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thicuoimon.duan1.util;

import thicuoimon.duan1.entity.nhanvien;

/**
 *
 * @author Asus
 */
public class XAuth {
public static nhanvien user = createDefaultUser();

    private static nhanvien createDefaultUser() {
        nhanvien nv = new nhanvien();
        nv.setIdvaitro(1);
        nv.setHovaten("Nguyễn Văn A");
        nv.setManhanvien("NV01");
        nv.setEmail("a@gmail.com");
        nv.setMatkhau("123");
        nv.setTrangthaian(true);
        return nv;
    }
}
