/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package giaodienchuan.model.BackEnd.QuanLyNhanVien;

import java.time.LocalDate;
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
public class QuanLyNhanVienBUSTest {
    
    private QuanLyNhanVienBUS createTestSubject() {
        return new QuanLyNhanVienBUS();
    }

    @Test
    public void testShowConsole() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        testSubject.showConsole();
    }

    @Test
    public void testGetHeaders() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        String[] result = testSubject.getHeaders();
        assertNotNull(result);
    }

    @Test
    public void testReadDB() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        testSubject.readDB();
    }

    @Test
    public void testGetNextID() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        String result = testSubject.getNextID();
        assertNotNull(result);
    }

    @Test
    public void testGetNhanVien() throws Exception {
        QuanLyNhanVienBUS testSubject;
        String manv = "";
        NhanVien result;
        testSubject = createTestSubject();
        result = testSubject.getNhanVien(manv);
    }

    @Test
    public void testSearch() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        String value = "";
        String type = "";
        LocalDate ngaySinh1 = null;
        LocalDate ngaySinh2 = null;
        ArrayList<NhanVien> result = testSubject.search(value, type, ngaySinh1, ngaySinh2);
        assertNotNull(result);
    }

    @Test
    public void testAdd() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        NhanVien nv = new NhanVien("NV002", "John Doe", LocalDate.of(1990, 1, 1), "123 Main St", "0123456789", 1);
        Boolean result = testSubject.add(nv);
        
    }

    @Test
    public void testAdd_1() throws Exception {
        QuanLyNhanVienBUS testSubject;
        String maNV = "";
        String tenNV = "";
        LocalDate ngaySinh = null;
        String diaChi = "";
        String sdt = "";
        int trangThai = 0;
        Boolean result;
        testSubject = createTestSubject();
        result = testSubject.add(maNV, tenNV, ngaySinh, diaChi, sdt, trangThai);
    }

    @Test
    public void testDelete() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        String maNV = "NV002";
        Boolean result = testSubject.delete(maNV);
        assertTrue(result);
    }

    @Test
    public void testUpdate() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        String maNV = "NV002";
        String tenNV = "John Smith";
        LocalDate ngaySinh = LocalDate.of(1990, 1, 1);
        String diaChi = "123 Main St, Apt 4";
        String sdt = "0123456789";
        int trangThai = 1;
        Boolean result = testSubject.update(maNV, tenNV, ngaySinh, diaChi, sdt, trangThai);
        assertTrue(result);
    }

    @Test
    public void testGetDsnv() throws Exception {
        QuanLyNhanVienBUS testSubject = createTestSubject();
        ArrayList<NhanVien> result = testSubject.getDsnv();
        assertNotNull(result);
    }
}
