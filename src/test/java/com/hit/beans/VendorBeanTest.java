/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package test.java.com.hit.beans;

import com.hit.beans.VendorBean;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.io.*;

public class VendorBeanTest {
    
    private VendorBean vendorBean;
    
    @Before
    public void setUp() {
        vendorBean = new VendorBean();
    }
    
    //  Default constructor initialization
    @Test
    public void testDefaultConstructor() {
        VendorBean vendor = new VendorBean();
        assertNull(vendor.getId());
        assertNull(vendor.getName());
        assertNull(vendor.getMobile());
        assertNull(vendor.getEmail());
        assertNull(vendor.getAddress());
        assertNull(vendor.getCompany());
        assertNull(vendor.getPassword());
    }
    
    // Parameterized constructor with valid values
    @Test
    public void testParameterizedConstructorValidValues() {
        VendorBean vendor = new VendorBean("V001", "Mehedi Hasan", "9876543210", 
                "mehedi@gmail.com", "123 Main St", "TechCorp", "password123");
        assertEquals("V001", vendor.getId());
        assertEquals("Mehedi Hasan", vendor.getName());
        assertEquals("9876543210", vendor.getMobile());
        assertEquals("mehedi@gmail.com", vendor.getEmail());
        assertEquals("123 Main St", vendor.getAddress());
        assertEquals("TechCorp", vendor.getCompany());
        assertEquals("password123", vendor.getPassword());
    }
    
    //  Parameterized constructor with null values
    @Test
    public void testParameterizedConstructorNullValues() {
        VendorBean vendor = new VendorBean(null, null, null, null, null, null, null);
        assertNull(vendor.getId());
        assertNull(vendor.getName());
        assertNull(vendor.getMobile());
        assertNull(vendor.getEmail());
        assertNull(vendor.getAddress());
        assertNull(vendor.getCompany());
        assertNull(vendor.getPassword());
    }
    
    //  Parameterized constructor with empty strings
    @Test
    public void testParameterizedConstructorEmptyStrings() {
        VendorBean vendor = new VendorBean("", "", "", "", "", "", "");
        assertEquals("", vendor.getId());
        assertEquals("", vendor.getName());
        assertEquals("", vendor.getMobile());
        assertEquals("", vendor.getEmail());
        assertEquals("", vendor.getAddress());
        assertEquals("", vendor.getCompany());
        assertEquals("", vendor.getPassword());
    }
    
    //  ID setter and getter with valid value
    @Test
    public void testIdSetterGetterValidValue() {
        vendorBean.setId("V12345");
        assertEquals("V12345", vendorBean.getId());
    }
    
    // ID setter with null value
    @Test
    public void testIdSetterNullValue() {
        vendorBean.setId(null);
        assertNull(vendorBean.getId());
    }
    
    // Name setter and getter with valid value
    @Test
    public void testNameSetterGetterValidValue() {
        vendorBean.setName("Mehedi Hasan");
        assertEquals("Mehedi Hasan", vendorBean.getName());
    }
    
    //  Name setter with empty string
    @Test
    public void testNameSetterEmptyString() {
        vendorBean.setName("");
        assertEquals("", vendorBean.getName());
    }
    
    // Mobile setter with valid 10-digit number
    @Test
    public void testMobileSetterValidNumber() {
        vendorBean.setMobile("9876543210");
        assertEquals("9876543210", vendorBean.getMobile());
    }
    
    //  Mobile setter with invalid format
    @Test
    public void testMobileSetterInvalidFormat() {
        vendorBean.setMobile("12345");
        assertEquals("12345", vendorBean.getMobile());
    }
    
    // Email setter with valid email
    @Test
    public void testEmailSetterValidEmail() {
        vendorBean.setEmail("test@domain.com");
        assertEquals("test@domain.com", vendorBean.getEmail());
    }
    
    //  Email setter with invalid email format
    @Test
    public void testEmailSetterInvalidFormat() {
        vendorBean.setEmail("invalid-email");
        assertEquals("invalid-email", vendorBean.getEmail());
    }
    
    // Address setter with long string
    @Test
    public void testAddressSetterLongString() {
        String longAddress = "This is a very long address with multiple lines and details about the location including street, city, state, country and postal code";
        vendorBean.setAddress(longAddress);
        assertEquals(longAddress, vendorBean.getAddress());
    }
    
    // Password setter with special characters
    @Test
    public void testPasswordSetterSpecialCharacters() {
        vendorBean.setPassword("P@ssw0rd!@#");
        assertEquals("P@ssw0rd!@#", vendorBean.getPassword());
    }
    
    //Company setter with whitespace
    @Test
    public void testCompanySetterWhitespace() {
        vendorBean.setCompany("  Tech Corp  ");
        assertEquals("  Tech Corp  ", vendorBean.getCompany());
    }
    

    
    // Multiple field updates test
    @Test
    public void testMultipleFieldUpdates() {
        vendorBean.setId("V999");
        vendorBean.setName("Updated Name");
        vendorBean.setMobile("9999999999");
        vendorBean.setEmail("updated@email.com");
        vendorBean.setAddress("Updated Address");
        vendorBean.setCompany("Updated Company");
        vendorBean.setPassword("newpassword");
        
        assertEquals("V999", vendorBean.getId());
        assertEquals("Updated Name", vendorBean.getName());
        assertEquals("9999999999", vendorBean.getMobile());
        assertEquals("updated@email.com", vendorBean.getEmail());
        assertEquals("Updated Address", vendorBean.getAddress());
        assertEquals("Updated Company", vendorBean.getCompany());
        assertEquals("newpassword", vendorBean.getPassword());
    }
}