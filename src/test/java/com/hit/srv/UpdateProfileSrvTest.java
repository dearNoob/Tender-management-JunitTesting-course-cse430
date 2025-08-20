/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package test.java.com.hit.srv;



import com.hit.srv.UpdateProfileSrv;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * JUnit 4 test class for UpdateProfileSrv servlet
 * Note: Database-related tests are excluded as per requirements
 * Note: Using only JUnit 4 without Mockito framework
 */
public class UpdateProfileSrvTest {

    private UpdateProfileSrv servlet;

    @Before
    public void setUp() {
        servlet = new UpdateProfileSrv();
    }

    /**
     * Test constructor - verifies servlet can be instantiated successfully
     */
    @Test
    public void testConstructor() {
        UpdateProfileSrv newServlet = new UpdateProfileSrv();
        assertNotNull("Constructor should create a non-null instance", newServlet);
        assertTrue("Should be instance of HttpServlet", newServlet instanceof javax.servlet.http.HttpServlet);
    }

    /**
     * Test that servlet extends HttpServlet properly
     */
    @Test
    public void testInheritance() {
        assertTrue("UpdateProfileSrv should extend HttpServlet", 
                   servlet instanceof javax.servlet.http.HttpServlet);
    }

    /**
     * Test that servlet class has proper WebServlet annotation
     */
    @Test
    public void testWebServletAnnotation() {
        javax.servlet.annotation.WebServlet annotation = 
            UpdateProfileSrv.class.getAnnotation(javax.servlet.annotation.WebServlet.class);
        assertNotNull("WebServlet annotation should be present", annotation);
        assertEquals("WebServlet value should be /UpdateProfileSrv", "/UpdateProfileSrv", annotation.value()[0]);
    }

    /**
     * Test that class can be instantiated multiple times
     */
    @Test
    public void testMultipleInstantiation() {
        UpdateProfileSrv servlet1 = new UpdateProfileSrv();
        UpdateProfileSrv servlet2 = new UpdateProfileSrv();
        
        assertNotNull("First servlet instance should not be null", servlet1);
        assertNotNull("Second servlet instance should not be null", servlet2);
        assertNotSame("Different instances should not be the same object", servlet1, servlet2);
    }

    /**
     * Test servlet class name is correct
     */
    @Test
    public void testClassName() {
        String expectedClassName = "UpdateProfileSrv";
        String actualClassName = servlet.getClass().getSimpleName();
        assertEquals("Class name should be UpdateProfileSrv", expectedClassName, actualClassName);
    }

    /**
     * Test servlet package is correct
     */
    @Test
    public void testPackageName() {
        String expectedPackage = "com.hit.srv";
        String actualPackage = servlet.getClass().getPackage().getName();
        assertEquals("Package should be com.hit.srv", expectedPackage, actualPackage);
    }

    /**
     * Test that servlet is not null after instantiation
     */
    @Test
    public void testServletNotNull() {
        assertNotNull("Servlet instance should not be null", servlet);
    }

    /**
     * Test servlet toString method returns non-null value
     */
    @Test
    public void testToStringNotNull() {
        String toStringResult = servlet.toString();
        assertNotNull("toString should return non-null value", toStringResult);
        assertFalse("toString should return non-empty string", toStringResult.isEmpty());
    }

    /**
     * Test servlet hashCode method returns consistent value
     */
    @Test
    public void testHashCodeConsistency() {
        int hashCode1 = servlet.hashCode();
        int hashCode2 = servlet.hashCode();
        assertEquals("hashCode should be consistent", hashCode1, hashCode2);
    }

    /**
     * Test servlet equals method with same object
     */
    @Test
    public void testEqualsWithSameObject() {
        assertTrue("Object should equal itself", servlet.equals(servlet));
    }

    /**
     * Test servlet equals method with null
     */
    @Test
    public void testEqualsWithNull() {
        assertFalse("Object should not equal null", servlet.equals(null));
    }

    /**
     * Test servlet equals method with different class
     */
    @Test
    public void testEqualsWithDifferentClass() {
        String differentObject = "Not a servlet";
        assertFalse("Object should not equal different class", servlet.equals(differentObject));
    }


}