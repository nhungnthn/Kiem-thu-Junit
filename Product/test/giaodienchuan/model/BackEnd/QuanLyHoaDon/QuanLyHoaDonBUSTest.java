/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package giaodienchuan.model.BackEnd.QuanLyHoaDon;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author trinh thu phuong
 */
public class QuanLyHoaDonBUSTest {
    
    private QuanLyHoaDonBUS createTestSubject() {
        return new QuanLyHoaDonBUS();
    }

    @Test
    public void testGetHeaders() throws Exception {
        QuanLyHoaDonBUS testSubject = createTestSubject();
        String[] result = testSubject.getHeaders();
        assertNotNull(result);
        assertEquals(7, result.length); // Assuming there are 7 headers as specified in QuanLyHoaDonBUS
    }

    @Test
    public void testReadDB() throws Exception {
        QuanLyHoaDonBUS testSubject = createTestSubject();
        testSubject.readDB();
        ArrayList<HoaDon> dshd = testSubject.getDshd();
        assertNotNull(dshd);
    }

    @Test
    public void testGetNextID() throws Exception {
        QuanLyHoaDonBUS testSubject = createTestSubject();
        String result = testSubject.getNextID();
        assertNotNull(result);
        assertTrue(result.startsWith("HD")); // Assuming IDs start with "HD"
    }

    @Test
    public void testGetHoaDon() throws Exception {
        QuanLyHoaDonBUS testSubject;
        String mahd = "";
        HoaDon result;
        testSubject = createTestSubject();
        result = testSubject.getHoaDon(mahd);
    }

    @Test
    public void testSearch() throws Exception {
        QuanLyHoaDonBUS testSubject = createTestSubject();
        String type = "Mã hóa đơn"; // Choose a valid search type
        String keyword = "HD001"; // Provide a valid search keyword
        LocalDate ngay1 = null;
        LocalDate ngay2 = null;
        int tong1 = -1;
        int tong2 = -1;
        ArrayList<HoaDon> result = testSubject.search(type, keyword, ngay1, ngay2, tong1, tong2);
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    @Test
    public void testAdd() throws Exception {
        QuanLyHoaDonBUS testSubject = createTestSubject();
        String maHoaDon = "";
        String maNhanVien = "";
        String maKhachHang = "";
        String maKhuyenMai = "";
        LocalDate ngayLap = null;
        LocalTime gioLap = null;
        float tongTien = 0;
        Boolean result = testSubject.add(maHoaDon, maNhanVien, maKhachHang, maKhuyenMai, ngayLap, gioLap, tongTien);
    }

    @Test
    public void testUpdate() throws Exception {
        QuanLyHoaDonBUS testSubject = createTestSubject();
        String maHoaDon = "HD003";
        String maNhanVien = "NV001";
        String maKhachHang = "KH001";
        String maKhuyenMai = "KM002";
        LocalDate ngayLap = LocalDate.now();
        LocalTime gioLap = LocalTime.now();
        float tongTien = 170000;
        Boolean result = testSubject.update(maHoaDon, maNhanVien, maKhachHang, maKhuyenMai, ngayLap, gioLap, tongTien);
    }

    @Test
    public void testDelete() throws Exception {
        QuanLyHoaDonBUS testSubject = createTestSubject();
        String maHoaDon = "";
        Boolean result = testSubject.delete(maHoaDon);
    }

    @Test
    public void testUpdateTongTien() throws Exception {
        QuanLyHoaDonBUS testSubject = createTestSubject();
        String maHoaDon = "";
        float tongTien = 0;
        Boolean result = testSubject.updateTongTien(maHoaDon, tongTien);
    }
}
