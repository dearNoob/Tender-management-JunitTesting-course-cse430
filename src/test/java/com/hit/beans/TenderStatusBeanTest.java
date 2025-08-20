/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */package test.java.com.hit.beans;

import com.hit.beans.TenderStatusBean;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TenderStatusBeanTest {
    
    private TenderStatusBean tenderStatusBean;
    
    @Before
    public void setUp() throws Exception {
        tenderStatusBean = new TenderStatusBean();
    }
    
    //  Default Constructor
    @Test
    public void testDefaultConstructor() {
        TenderStatusBean bean = new TenderStatusBean();
        assertNotNull(bean);
        assertNull(bean.getTendorId());
        assertNull(bean.getBidderId());
        assertNull(bean.getStatus());
        assertNull(bean.getVendorId());
    }
    
    // Parameterized Constructor with Valid Values
    @Test
    public void testParameterizedConstructorValidValues() {
        TenderStatusBean bean = new TenderStatusBean("TENDER001", "BIDDER001", "APPROVED", "VENDOR001");
        
        assertEquals("TENDER001", bean.getTendorId());
        assertEquals("BIDDER001", bean.getBidderId());
        assertEquals("APPROVED", bean.getStatus());
        assertEquals("VENDOR001", bean.getVendorId());
    }
    
    //Parameterized Constructor with Null Values
    @Test
    public void testParameterizedConstructorNullValues() {
        TenderStatusBean bean = new TenderStatusBean(null, null, null, null);
        
        assertNull(bean.getTendorId());
        assertNull(bean.getBidderId());
        assertNull(bean.getStatus());
        assertNull(bean.getVendorId());
    }
    
    // TendorId Getter and Setter
    @Test
    public void testGetSetTendorId() {
        tenderStatusBean.setTendorId("TENDER123");
        assertEquals("TENDER123", tenderStatusBean.getTendorId());
    }
    
    // TendorId Setter with Null
    @Test
    public void testSetTendorIdNull() {
        tenderStatusBean.setTendorId(null);
        assertNull(tenderStatusBean.getTendorId());
    }
    
    // BidderId Getter and Setter
    @Test
    public void testGetSetBidderId() {
        tenderStatusBean.setBidderId("BIDDER456");
        assertEquals("BIDDER456", tenderStatusBean.getBidderId());
    }
    
    //BidderId Setter with Empty String
    @Test
    public void testSetBidderIdEmpty() {
        tenderStatusBean.setBidderId("");
        assertEquals("", tenderStatusBean.getBidderId());
    }
    
    // Status Getter and Setter
    @Test
    public void testGetSetStatus() {
        tenderStatusBean.setStatus("PENDING");
        assertEquals("PENDING", tenderStatusBean.getStatus());
    }
    
    //Status Setter with Null
    @Test
    public void testSetStatusNull() {
        tenderStatusBean.setStatus(null);
        assertNull(tenderStatusBean.getStatus());
    }
    
    // VendorId Getter and Setter
    @Test
    public void testGetSetVendorId() {
        tenderStatusBean.setVendorId("VENDOR789");
        assertEquals("VENDOR789", tenderStatusBean.getVendorId());
    }
    
    // VendorId Setter with Empty String
    @Test
    public void testSetVendorIdEmpty() {
        tenderStatusBean.setVendorId("");
        assertEquals("", tenderStatusBean.getVendorId());
    }
    
    // Serializable Interface Implementation
    @Test
    public void testSerializableInterface() {
        assertTrue(tenderStatusBean instanceof java.io.Serializable);
    }
    
    //  All Fields Set and Retrieved Correctly
    @Test
    public void testAllFieldsSetAndGet() {
        tenderStatusBean.setTendorId("T001");
        tenderStatusBean.setBidderId("B001");
        tenderStatusBean.setStatus("REJECTED");
        tenderStatusBean.setVendorId("V001");
        
        assertEquals("T001", tenderStatusBean.getTendorId());
        assertEquals("B001", tenderStatusBean.getBidderId());
        assertEquals("REJECTED", tenderStatusBean.getStatus());
        assertEquals("V001", tenderStatusBean.getVendorId());
    }
    
    //  Constructor with Mixed Null and Valid Values
    @Test
    public void testConstructorMixedValues() {
        TenderStatusBean bean = new TenderStatusBean("TENDER002", null, "ACTIVE", "");
        
        assertEquals("TENDER002", bean.getTendorId());
        assertNull(bean.getBidderId());
        assertEquals("ACTIVE", bean.getStatus());
        assertEquals("", bean.getVendorId());
    }
    
    // Special Characters in String Fields
    @Test
    public void testSpecialCharactersInFields() {
        String specialChars = "!@#$%^&*()_+-=[]{}";
        
        tenderStatusBean.setTendorId(specialChars);
        tenderStatusBean.setBidderId(specialChars);
        tenderStatusBean.setStatus(specialChars);
        tenderStatusBean.setVendorId(specialChars);
        
        assertEquals(specialChars, tenderStatusBean.getTendorId());
        assertEquals(specialChars, tenderStatusBean.getBidderId());
        assertEquals(specialChars, tenderStatusBean.getStatus());
        assertEquals(specialChars, tenderStatusBean.getVendorId());
    }
}