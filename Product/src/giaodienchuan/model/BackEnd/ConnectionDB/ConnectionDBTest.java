package giaodienchuan.model.BackEnd.ConnectionDB;

import java.sql.ResultSet;
import java.util.ArrayList;

import javax.annotation.processing.Generated;

import org.junit.Assert;
import org.junit.Test;

public class ConnectionDBTest {

	private ConnectionDB createTestSubject() {
		return new ConnectionDB();
	}

	@Test
	public void testSetupConnect() throws Exception {
		ConnectionDB testSubject;

		// default test 1
		testSubject = createTestSubject();
		Whitebox.invokeMethod(testSubject, "setupConnect");
	}

	@Test
	public void testLogIn() throws Exception {
		ConnectionDB testSubject;
		String user_Name = "";
		String pass = "";

		// default test 1
		testSubject = createTestSubject();
		testSubject.logIn(user_Name, pass);
	}

	@Test
	public void testSqlQuery() throws Exception {
		ConnectionDB testSubject;
		String qry = "";
		ResultSet result;

		// default test 1
		testSubject = createTestSubject();
		result = testSubject.sqlQuery(qry);
		Assert.assertEquals(null, result);
	}

	@Test
	public void testSqlUpdate() throws Exception {
		ConnectionDB testSubject;
		String qry = "";
		Boolean result;

		// default test 1
		testSubject = createTestSubject();
		result = testSubject.sqlUpdate(qry);
		Assert.assertEquals(null, result);
	}

	@Test
	public void testCloseConnect() throws Exception {
		ConnectionDB testSubject;

		// default test 1
		testSubject = createTestSubject();
		testSubject.closeConnect();
	}

	@Test
	public void testCheckConnect() throws Exception {
		ConnectionDB testSubject;
		Boolean result;

		// default test 1
		testSubject = createTestSubject();
		result = testSubject.checkConnect();
		Assert.assertEquals(null, result);
	}

	@Test
	public void testCheckDriver() throws Exception {
		ConnectionDB testSubject;

		// default test 1
		testSubject = createTestSubject();
		Whitebox.invokeMethod(testSubject, "checkDriver");
	}

	@Test
	public void testGetHeaders() throws Exception {
		ConnectionDB testSubject;
		String tableName = "";
		ArrayList<String> result;

		// default test 1
		testSubject = createTestSubject();
		result = testSubject.getHeaders(tableName);
		Assert.assertEquals(null, result);
	}

	@Test
	public void testSetupConnect_1() throws Exception {
		ConnectionDB testSubject;

		// default test 1
		testSubject = createTestSubject();
		Whitebox.invokeMethod(testSubject, "setupConnect");
	}

	@Test
	public void testLogIn_1() throws Exception {
		ConnectionDB testSubject;
		String user_Name = "";
		String pass = "";

		// default test 1
		testSubject = createTestSubject();
		testSubject.logIn(user_Name, pass);
	}

	@Test
	public void testSqlQuery_1() throws Exception {
		ConnectionDB testSubject;
		String qry = "";
		ResultSet result;

		// default test 1
		testSubject = createTestSubject();
		result = testSubject.sqlQuery(qry);
		Assert.assertEquals(null, result);
	}

	@Test
	public void testSqlUpdate_1() throws Exception {
		ConnectionDB testSubject;
		String qry = "";
		Boolean result;

		// default test 1
		testSubject = createTestSubject();
		result = testSubject.sqlUpdate(qry);
		Assert.assertEquals(null, result);
	}

	@Test
	public void testCloseConnect_1() throws Exception {
		ConnectionDB testSubject;

		// default test 1
		testSubject = createTestSubject();
		testSubject.closeConnect();
	}

	@Test
	public void testCheckConnect_1() throws Exception {
		ConnectionDB testSubject;
		Boolean result;

		// default test 1
		testSubject = createTestSubject();
		result = testSubject.checkConnect();
		Assert.assertEquals(null, result);
	}

	@Test
	public void testCheckDriver_1() throws Exception {
		ConnectionDB testSubject;

		// default test 1
		testSubject = createTestSubject();
		Whitebox.invokeMethod(testSubject, "checkDriver");
	}

	@Test
	public void testGetHeaders_1() throws Exception {
		ConnectionDB testSubject;
		String tableName = "";
		ArrayList<String> result;

		// default test 1
		testSubject = createTestSubject();
		result = testSubject.getHeaders(tableName);
		Assert.assertEquals(null, result);
	}
}