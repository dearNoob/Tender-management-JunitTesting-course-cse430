package test.java.com.hit.dao;

import static org.junit.Assert.*;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;

import org.junit.Test;

import com.hit.beans.BidderBean;
import com.hit.dao.BidderDao;


public class BidderDaoTest {

    /**
     * Test that BidderDao is an interface
     */
    @Test
    public void testIsInterface() {
        assertTrue("BidderDao should be an interface", BidderDao.class.isInterface());
    }

    /**
     * Test that BidderDao is in correct package
     */
    @Test
    public void testPackageName() {
        String expectedPackage = "com.hit.dao";
        String actualPackage = BidderDao.class.getPackage().getName();
        assertEquals("Package should be com.hit.dao", expectedPackage, actualPackage);
    }

    /**
     * Test that BidderDao has exactly 5 declared methods
     */
    @Test
    public void testMethodCount() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        assertEquals("BidderDao should have exactly 5 methods", 5, methods.length);
    }

    /**
     * Test acceptBid method exists
     */
    @Test
    public void testAcceptBidMethodExists() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Method acceptBidMethod = methods[0];
        assertNotNull("acceptBid method should exist", acceptBidMethod);
    }

    /**
     * Test acceptBid method name
     */
    @Test
    public void testAcceptBidMethodName() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        String methodName = methods[0].getName();
        assertEquals("First method should be acceptBid", "acceptBid", methodName);
    }

    /**
     * Test acceptBid method return type
     */
    @Test
    public void testAcceptBidReturnType() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Class<?> returnType = methods[0].getReturnType();
        assertEquals("acceptBid should return String", String.class, returnType);
    }

    /**
     * Test acceptBid method parameter count
     */
    @Test
    public void testAcceptBidParameterCount() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        int paramCount = methods[0].getParameterCount();
        assertEquals("acceptBid should have 3 parameters", 3, paramCount);
    }

    /**
     * Test acceptBid method is public
     */
    @Test
    public void testAcceptBidIsPublic() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        boolean isPublic = Modifier.isPublic(methods[0].getModifiers());
        assertTrue("acceptBid should be public", isPublic);
    }

    /**
     * Test rejectBid method exists
     */
    @Test
    public void testRejectBidMethodExists() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Method rejectBidMethod = methods[1];
        assertNotNull("rejectBid method should exist", rejectBidMethod);
    }

    /**
     * Test rejectBid method name
     */
    @Test
    public void testRejectBidMethodName() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        String methodName = methods[1].getName();
        assertEquals("Second method should be rejectBid", "rejectBid", methodName);
    }

    /**
     * Test rejectBid method return type
     */
    @Test
    public void testRejectBidReturnType() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Class<?> returnType = methods[1].getReturnType();
        assertEquals("rejectBid should return String", String.class, returnType);
    }

    /**
     * Test rejectBid method parameter count
     */
    @Test
    public void testRejectBidParameterCount() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        int paramCount = methods[1].getParameterCount();
        assertEquals("rejectBid should have 1 parameter", 1, paramCount);
    }

    /**
     * Test rejectBid method is public
     */
    @Test
    public void testRejectBidIsPublic() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        boolean isPublic = Modifier.isPublic(methods[1].getModifiers());
        assertTrue("rejectBid should be public", isPublic);
    }


    /**
     * Test bidTender method exists
     */
    @Test
    public void testBidTenderMethodExists() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Method bidTenderMethod = methods[2];
        assertNotNull("bidTender method should exist", bidTenderMethod);
    }

    /**
     * Test bidTender method name
     */
    @Test
    public void testBidTenderMethodName() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        String methodName = methods[2].getName();
        assertEquals("Third method should be bidTender", "bidTender", methodName);
    }

    /**
     * Test bidTender method return type
     */
    @Test
    public void testBidTenderReturnType() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Class<?> returnType = methods[2].getReturnType();
        assertEquals("bidTender should return String", String.class, returnType);
    }

    /**
     * Test bidTender method parameter count
     */
    @Test
    public void testBidTenderParameterCount() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        int paramCount = methods[2].getParameterCount();
        assertEquals("bidTender should have 4 parameters", 4, paramCount);
    }

    /**
     * Test bidTender method is public
     */
    @Test
    public void testBidTenderIsPublic() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        boolean isPublic = Modifier.isPublic(methods[2].getModifiers());
        assertTrue("bidTender should be public", isPublic);
    }



    /**
     * Test getAllBidsOfaTender method exists
     */
    @Test
    public void testGetAllBidsOfaTenderMethodExists() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Method getAllBidsOfaTenderMethod = methods[3];
        assertNotNull("getAllBidsOfaTender method should exist", getAllBidsOfaTenderMethod);
    }

    /**
     * Test getAllBidsOfaTender method name
     */
    @Test
    public void testGetAllBidsOfaTenderMethodName() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        String methodName = methods[3].getName();
        assertEquals("Fourth method should be getAllBidsOfaTender", "getAllBidsOfaTender", methodName);
    }

    /**
     * Test getAllBidsOfaTender method return type
     */
    @Test
    public void testGetAllBidsOfaTenderReturnType() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Class<?> returnType = methods[3].getReturnType();
        assertEquals("getAllBidsOfaTender should return List", List.class, returnType);
    }

    /**
     * Test getAllBidsOfaTender method parameter count
     */
    @Test
    public void testGetAllBidsOfaTenderParameterCount() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        int paramCount = methods[3].getParameterCount();
        assertEquals("getAllBidsOfaTender should have 1 parameter", 1, paramCount);
    }

    /**
     * Test getAllBidsOfaTender method is public
     */
    @Test
    public void testGetAllBidsOfaTenderIsPublic() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        boolean isPublic = Modifier.isPublic(methods[3].getModifiers());
        assertTrue("getAllBidsOfaTender should be public", isPublic);
    }


    /**
     * Test getAllBidsOfaVendor method exists
     */
    @Test
    public void testGetAllBidsOfaVendorMethodExists() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Method getAllBidsOfaVendorMethod = methods[4];
        assertNotNull("getAllBidsOfaVendor method should exist", getAllBidsOfaVendorMethod);
    }

    /**
     * Test getAllBidsOfaVendor method name
     */
    @Test
    public void testGetAllBidsOfaVendorMethodName() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        String methodName = methods[4].getName();
        assertEquals("Fifth method should be getAllBidsOfaVendor", "getAllBidsOfaVendor", methodName);
    }

    /**
     * Test getAllBidsOfaVendor method return type
     */
    @Test
    public void testGetAllBidsOfaVendorReturnType() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        Class<?> returnType = methods[4].getReturnType();
        assertEquals("getAllBidsOfaVendor should return List", List.class, returnType);
    }

    /**
     * Test getAllBidsOfaVendor method parameter count
     */
    @Test
    public void testGetAllBidsOfaVendorParameterCount() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        int paramCount = methods[4].getParameterCount();
        assertEquals("getAllBidsOfaVendor should have 1 parameter", 1, paramCount);
    }

    /**
     * Test getAllBidsOfaVendor method is public
     */
    @Test
    public void testGetAllBidsOfaVendorIsPublic() {
        Method[] methods = BidderDao.class.getDeclaredMethods();
        boolean isPublic = Modifier.isPublic(methods[4].getModifiers());
        assertTrue("getAllBidsOfaVendor should be public", isPublic);
    }

    /**
     * Test interface has no declared fields
     */
    @Test
    public void testNoFields() {
        assertEquals("Interface should have no declared fields", 0, BidderDao.class.getDeclaredFields().length);
    }

    /**
     * Test interface extends no other interfaces
     */
    @Test
    public void testNoSuperInterfaces() {
        assertEquals("Interface should not extend other interfaces", 0, BidderDao.class.getInterfaces().length);
    }

    /**
     * Test interface class name
     */
    @Test
    public void testClassName() {
        assertEquals("Class name should be BidderDao", "BidderDao", BidderDao.class.getSimpleName());
    }

}