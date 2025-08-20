/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package test.java.com.hit.dao;


import static org.junit.Assert.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.Test;
import com.hit.beans.VendorBean;
import com.hit.dao.VendorDao;

public class VendorDaoTest {

    /**
     * Test interface type using assertTrue
     */
    @Test
    public void testIsInterface() {
        assertTrue("VendorDao should be an interface", VendorDao.class.isInterface());
    }

    /**
     * Test method count using assertEquals
     */
    @Test
    public void testMethodCount() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        assertEquals("VendorDao should have exactly 6 methods", 6, methods.length);
    }

    /**
     * Test registerVendor method exists using assertNotNull
     */
    @Test
    public void testRegisterVendorExists() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        Method registerVendorMethod = null;
        
        for (Method method : methods) {
            if (method.getName().equals("registerVendor")) {
                registerVendorMethod = method;
                break;
            }
        }
        
        assertNotNull("registerVendor method should exist", registerVendorMethod);
    }

    /**
     * Test getAllVendors return type using assertSame
     */
    @Test
    public void testGetAllVendorsReturnType() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        Method getAllVendorsMethod = null;
        
        for (Method method : methods) {
            if (method.getName().equals("getAllVendors")) {
                getAllVendorsMethod = method;
                break;
            }
        }
        
        assertSame("getAllVendors should return List class", List.class, getAllVendorsMethod.getReturnType());
    }

    /**
     * Test validatePassword is not null using assertNotNull
     */
    @Test
    public void testValidatePasswordNotNull() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        Method validatePasswordMethod = null;
        
        for (Method method : methods) {
            if (method.getName().equals("validatePassword")) {
                validatePasswordMethod = method;
                break;
            }
        }
        
        assertNotNull("validatePassword method should not be null", validatePasswordMethod);
    }

    /**
     * Test updateProfile parameter count is not zero using assertNotEquals
     */
    @Test
    public void testUpdateProfileParameterCountNotZero() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        Method updateProfileMethod = null;
        
        for (Method method : methods) {
            if (method.getName().equals("updateProfile")) {
                updateProfileMethod = method;
                break;
            }
        }
        
        assertNotEquals("updateProfile should not have 0 parameters", 0, updateProfileMethod.getParameterCount());
    }

    /**
     * Test changePassword has maximum parameters using assertTrue with comparison
     */
    @Test
    public void testChangePasswordHasMaxParameters() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        Method changePasswordMethod = null;
        
        for (Method method : methods) {
            if (method.getName().equals("changePassword")) {
                changePasswordMethod = method;
                break;
            }
        }
        
        assertTrue("changePassword should have 3 or more parameters", changePasswordMethod.getParameterCount() >= 3);
    }

    /**
     * Test getVendorDataById return type using assertSame
     */
    @Test
    public void testGetVendorDataByIdReturnTypeSame() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        Method getVendorDataByIdMethod = null;
        
        for (Method method : methods) {
            if (method.getName().equals("getVendorDataById")) {
                getVendorDataByIdMethod = method;
                break;
            }
        }
        
        assertSame("getVendorDataById should return VendorBean class", VendorBean.class, getVendorDataByIdMethod.getReturnType());
    }

    /**
     * Test package name using assertEquals with strings
     */
    @Test
    public void testPackageNameEquals() {
        String expectedPackage = "com.hit.dao";
        String actualPackage = VendorDao.class.getPackage().getName();
        assertEquals("Package name should match exactly", expectedPackage, actualPackage);
    }

    /**
     * Test class simple name using assertArrayEquals with char arrays
     */
    @Test
    public void testClassNameCharArray() {
        char[] expected = "VendorDao".toCharArray();
        char[] actual = VendorDao.class.getSimpleName().toCharArray();
        assertArrayEquals("Class name characters should match", expected, actual);
    }

    /**
     * Test interface has no fields using assertEquals with zero
     */
    @Test
    public void testFieldCountZero() {
        int fieldCount = VendorDao.class.getDeclaredFields().length;
        assertEquals("Interface should have exactly 0 fields", 0, fieldCount);
    }

    /**
     * Test interface modifiers using assertTrue
     */
    @Test
    public void testInterfaceModifiersPublic() {
        int modifiers = VendorDao.class.getModifiers();
        assertTrue("Interface should be public", Modifier.isPublic(modifiers));
    }

    /**
     * Test interface is not an enum using assertFalse
     */
    @Test
    public void testNotAnEnum() {
        assertFalse("VendorDao should not be an enum", VendorDao.class.isEnum());
    }

    /**
     * Test validatePassword returns boolean using assertSame
     */
    @Test
    public void testValidatePasswordReturnTypeBoolean() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        Method validatePasswordMethod = null;
        
        for (Method method : methods) {
            if (method.getName().equals("validatePassword")) {
                validatePasswordMethod = method;
                break;
            }
        }
        
        assertSame("validatePassword should return boolean primitive", boolean.class, validatePasswordMethod.getReturnType());
    }

    /**
     * Test that no method name is null using assertNotNull in loop
     */
    @Test
    public void testAllMethodNamesNotNull() {
        Method[] methods = VendorDao.class.getDeclaredMethods();
        
        for (Method method : methods) {
            assertNotNull("Method name should not be null", method.getName());
        }
    }


}