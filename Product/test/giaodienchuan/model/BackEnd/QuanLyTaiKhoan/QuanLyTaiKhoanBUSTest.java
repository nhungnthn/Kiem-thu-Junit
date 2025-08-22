/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package giaodienchuan.model.BackEnd.QuanLyTaiKhoan;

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
public class QuanLyTaiKhoanBUSTest {
    
    private QuanLyTaiKhoanBUS createTestSubject() {
        return new QuanLyTaiKhoanBUS();
    }

    @Test
    public void testShowConsole() throws Exception {
        QuanLyTaiKhoanBUS testSubject = createTestSubject();
        testSubject.showConsole();
    }

    @Test
    public void testGetHeaders() throws Exception {
        QuanLyTaiKhoanBUS testSubject = createTestSubject();
        String[] result = testSubject.getHeaders();
        assertNotNull(result);
        assertEquals(4, result.length); // Assuming there are 4 headers as specified in QuanLyTaiKhoanBUS
    }

    @Test
    public void testReadDB() throws Exception {
        QuanLyTaiKhoanBUS testSubject = createTestSubject();
        testSubject.readDB();
        ArrayList<TaiKhoan> dstk = testSubject.getDstk();
        assertNotNull(dstk);
    }

    @Test
    public void testGetTaiKhoan() throws Exception {
        QuanLyTaiKhoanBUS testSubject;
        String matk = "";
        TaiKhoan result;
        testSubject = createTestSubject();
        result = testSubject.getTaiKhoan(matk);
    }

    @Test
    public void testSearch() throws Exception {
        QuanLyTaiKhoanBUS testSubject = createTestSubject();
        String type = ""; 
        String keyword = ""; 
        ArrayList<TaiKhoan> result = testSubject.search(keyword, type);
        assertNotNull(result);
    }

    @Test
    public void testAdd() throws Exception {
        QuanLyTaiKhoanBUS testSubject = createTestSubject();
        String username = "newuser";
        String password = "newpass";
        String maNV = "NV001";
        String maQuyen = "Q001";
        Boolean result = testSubject.add(username, password, maNV, maQuyen);
    }

    @Test
    public void testUpdate() throws Exception {
        QuanLyTaiKhoanBUS testSubject = createTestSubject();
        String username = "newuser";
        String newPassword = "newpass123";
        String newMaNV = "NV002";
        String newMaQuyen = "Q002";
        Boolean result = testSubject.update(username, newPassword, newMaNV, newMaQuyen);
    }

    @Test
    public void testDelete() throws Exception {
        QuanLyTaiKhoanBUS testSubject = createTestSubject();
        String username = "newuser";
        Boolean result = testSubject.delete(username);
    }
}
