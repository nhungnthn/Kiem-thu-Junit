/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package giaodienchuan.model.BackEnd.QuanLyLoaiSanPham;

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
public class QuanLyLoaiSanPhamBUSTest {
    
    private QuanLyLoaiSanPhamBUS createTestSubject() {
		return new QuanLyLoaiSanPhamBUS();
	}
	@Test
	public void testShowConsole() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		testSubject = createTestSubject();
		testSubject.showConsole();
	}
	@Test
	public void testGetHeaders() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		String[] result;
		testSubject = createTestSubject();
		result = testSubject.getHeaders();
	}
	@Test
	public void testGetNextID() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		String result;
		testSubject = createTestSubject();
		result = testSubject.getNextID();
	}

	@Test
	public void testReadDB() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		testSubject = createTestSubject();
		testSubject.readDB();
	}
	@Test
	public void testGetLoaiSanPham() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		String maloai = "";
		LoaiSanPham result;
		testSubject = createTestSubject();
		result = testSubject.getLoaiSanPham(maloai);
	}
	@Test
	public void testSearch() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		String value = "";
		String type = "";
		ArrayList<LoaiSanPham> result;
		testSubject = createTestSubject();
		result = testSubject.search(value, type);
	}
	@Test
	public void testAdd() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		LoaiSanPham lsp = null;
		Boolean result;
		testSubject = createTestSubject();
		result = testSubject.add(lsp);
	}
	@Test
	public void testAdd_1() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		String malsp = "";
		String tenlsp = "";
		String mota = "";
		Boolean result;
		testSubject = createTestSubject();
		result = testSubject.add(malsp, tenlsp, mota);
	}
	@Test
	public void testDelete() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		String malsp = "";
		Boolean result;
		testSubject = createTestSubject();
		result = testSubject.delete(malsp);
	}
	@Test
	public void testUpdate() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		String malsp = "";
		String tenlsp = "";
		String mota = "";
		Boolean result;
		testSubject = createTestSubject();
		result = testSubject.update(malsp, tenlsp, mota);
	}
	@Test
	public void testGetDslsp() throws Exception {
		QuanLyLoaiSanPhamBUS testSubject;
		ArrayList<LoaiSanPham> result;
		testSubject = createTestSubject();
		result = testSubject.getDslsp();
	}

}
