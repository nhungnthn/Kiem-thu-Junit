/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package giaodienchuan.model.BackEnd.QuanLyKhuyenMai;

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
public class QuanLyKhuyenMaiBUSTest {
    
    private QuanLyKhuyenMaiBUS createTestSubject() {
                    	return new QuanLyKhuyenMaiBUS();
        	}
        	@Test
        	public void testShowConsole() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	testSubject = createTestSubject();
                    	testSubject.showConsole();
        	}
        	@Test
        	public void testGetHeaders() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	String[] result;
                    	testSubject = createTestSubject();
                    	result = testSubject.getHeaders();
        	}
        	@Test
        	public void testReadDB() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	testSubject = createTestSubject();
                    	testSubject.readDB();
        	}
        	@Test
        	public void testGetNextID() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	String result;
                    	testSubject = createTestSubject();
                    	result = testSubject.getNextID();
        	}
        	@Test
        	public void testGetKhuyenMai() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	String makm = "";
                    	KhuyenMai result;
                    	testSubject = createTestSubject();
                    	result = testSubject.getKhuyenMai(makm);
        	}
        	@Test
        	public void testSearch() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	String value = "";
                    	String type = "";
                    	int dk1 = 0;
                    	int dk2 = 0;
                    	float phantram1 = 0;
                    	float phantram2 = 0;
                    	LocalDate ngay1 = null;
                    	LocalDate ngay2 = null;
                    	ArrayList<KhuyenMai> result;
                    	testSubject = createTestSubject();
                    	result = testSubject.search(value, type, dk1, dk2, phantram1, phantram2, ngay1, ngay2);
        	}
        	@Test
        	public void testAdd() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	KhuyenMai km = null;
                    	Boolean result;
                    	testSubject = createTestSubject();
                    	result = testSubject.add(km);
        	}
 
        	@Test
        	public void testAdd_1() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	String makm = "";
                    	String tenkm = "";
                    	float dkkm = 0;
                    	float phantramkm = 0;
                    	LocalDate ngaybd = null;
                    	LocalDate ngaykt = null;
                    	Boolean result;
                    	testSubject = createTestSubject();
                    	result = testSubject.add(makm, tenkm, dkkm, phantramkm, ngaybd, ngaykt);
        	}
        	@Test
        	public void testDelete() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	String makm = "";
                    	Boolean result;
                    	testSubject = createTestSubject();
                    	result = testSubject.delete(makm);
        	}
        	@Test
        	public void testUpdate() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	String makm = "";
                    	String tenkm = "";
                    	float dkkm = 0;
                    	float phantramkm = 0;
                    	LocalDate ngaybd = null;
                    	LocalDate ngaykt = null;
                    	Boolean result;
                    	testSubject = createTestSubject();
                    	result = testSubject.update(makm, tenkm, dkkm, phantramkm, ngaybd, ngaykt);
        	}
        	@Test
        	public void testGetDskm() throws Exception {
                    	QuanLyKhuyenMaiBUS testSubject;
                    	ArrayList<KhuyenMai> result;
 
                    	// default test
                    	testSubject = createTestSubject();
                    	result = testSubject.getDskm();
        	}

}
