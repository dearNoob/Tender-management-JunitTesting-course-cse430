package test.java.com.hit.dao;

import static org.junit.Assert.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.Test;
import com.hit.beans.TenderBean;
import com.hit.beans.TenderStatusBean;
import com.hit.dao.TenderDao;


public class TenderDaoTest {

    /**
     * Test that TenderDao is an interface
     */
    @Test
    public void testIsInterface() {
        assertTrue("TenderDao should be an interface", TenderDao.class.isInterface());
    }

    /**
     * Test that TenderDao has correct number of methods
     */
    @Test
    public void testMethodCount() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        assertEquals("TenderDao should have exactly 9 methods", 9, methods.length);
    }

    /**
     * Test that getTenderDetails method returns List
     */
    @Test
    public void testGetTenderDetailsReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method getTenderDetailsMethod = methods[0];
        assertEquals("getTenderDetails should return List", List.class, getTenderDetailsMethod.getReturnType());
    }

    /**
     * Test that getAllTenders method returns List
     */
    @Test
    public void testGetAllTendersReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method getAllTendersMethod = methods[1];
        assertEquals("getAllTenders should return List", List.class, getAllTendersMethod.getReturnType());
    }

    /**
     * Test that createTender method returns String
     */
    @Test
    public void testCreateTenderReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method createTenderMethod = methods[2];
        assertEquals("createTender should return String", String.class, createTenderMethod.getReturnType());
    }

    /**
     * Test that removeTender method returns boolean
     */
    @Test
    public void testRemoveTenderReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method removeTenderMethod = methods[3];
        assertEquals("removeTender should return boolean", boolean.class, removeTenderMethod.getReturnType());
    }

    /**
     * Test that updateTender method returns String
     */
    @Test
    public void testUpdateTenderReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method updateTenderMethod = methods[4];
        assertEquals("updateTender should return String", String.class, updateTenderMethod.getReturnType());
    }

    /**
     * Test that getTenderDataById method returns TenderBean
     */
    @Test
    public void testGetTenderDataByIdReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method getTenderDataByIdMethod = methods[5];
        assertEquals("getTenderDataById should return TenderBean", TenderBean.class, getTenderDataByIdMethod.getReturnType());
    }

    /**
     * Test that getTenderStatus method returns String
     */
    @Test
    public void testGetTenderStatusReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method getTenderStatusMethod = methods[6];
        assertEquals("getTenderStatus should return String", String.class, getTenderStatusMethod.getReturnType());
    }

    /**
     * Test that assignTender method returns String
     */
    @Test
    public void testAssignTenderReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method assignTenderMethod = methods[7];
        assertEquals("assignTender should return String", String.class, assignTenderMethod.getReturnType());
    }

    /**
     * Test that getAllAssignedTenders method returns List
     */
    @Test
    public void testGetAllAssignedTendersReturnType() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method getAllAssignedTendersMethod = methods[8];
        assertEquals("getAllAssignedTenders should return List", List.class, getAllAssignedTendersMethod.getReturnType());
    }

    /**
     * Test that getTenderDetails has exactly 1 parameter
     */
    @Test
    public void testGetTenderDetailsParameterCount() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method getTenderDetailsMethod = methods[0];
        assertEquals("getTenderDetails should have 1 parameter", 1, getTenderDetailsMethod.getParameterCount());
    }

    /**
     * Test that assignTender has exactly 3 parameters
     */
    @Test
    public void testAssignTenderParameterCount() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method assignTenderMethod = methods[7];
        assertEquals("assignTender should have 3 parameters", 3, assignTenderMethod.getParameterCount());
    }

    /**
     * Test that getAllTenders has no parameters
     */
    @Test
    public void testGetAllTendersParameterCount() {
        Method[] methods = TenderDao.class.getDeclaredMethods();
        Method getAllTendersMethod = methods[1];
        assertEquals("getAllTenders should have 0 parameters", 0, getAllTendersMethod.getParameterCount());
    }

    /**
     * Test interface is public
     */
    @Test
    public void testInterfaceIsPublic() {
        assertTrue("TenderDao interface should be public", Modifier.isPublic(TenderDao.class.getModifiers()));
    }


}