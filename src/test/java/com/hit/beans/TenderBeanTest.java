package test.java.com.hit.beans;

import com.hit.beans.TenderBean;
import static org.junit.Assert.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.junit.Before;
import org.junit.Test;

public class TenderBeanTest {
    
    private TenderBean tenderBean;
    private Date testDate;
    
    @Before
    public void setUp() throws Exception {
        tenderBean = new TenderBean();
        testDate = new Date();
    }
    
    // Default Constructor Tests
    @Test
    public void testDefaultConstructor() {
        TenderBean bean = new TenderBean();
        assertNotNull(bean);
        assertNull(bean.getId());
        assertNull(bean.getName());
        assertNull(bean.getType());
        assertEquals(0, bean.getPrice());
        assertNull(bean.getDesc());
        assertNull(bean.getDeadline());
        assertNull(bean.getLocation());
    }
    
    // Parameterized Constructor Tests
    @Test
    public void testConstructorWithValidParameters() {
        TenderBean bean = new TenderBean("T001", "Road Construction", "Infrastructure", 500000, "Road building project", "2024-12-31", "New York");
        
        assertEquals("T001", bean.getId());
        assertEquals("Road Construction", bean.getName());
        assertEquals("Infrastructure", bean.getType());
        assertEquals(500000, bean.getPrice());
        assertEquals("Road building project", bean.getDesc());
        assertNotNull(bean.getDeadline());
        assertEquals("New York", bean.getLocation());
    }
    
    @Test
    public void testConstructorWithNullParameters() {
        TenderBean bean = new TenderBean(null, null, null, 0, null, "2024-01-01", null);
        
        assertNull(bean.getId());
        assertNull(bean.getName());
        assertNull(bean.getType());
        assertEquals(0, bean.getPrice());
        assertNull(bean.getDesc());
        assertNotNull(bean.getDeadline());
        assertNull(bean.getLocation());
    }
    
    @Test
    public void testConstructorWithEmptyStrings() {
        TenderBean bean = new TenderBean("", "", "", 0, "", "2024-01-01", "");
        
        assertEquals("", bean.getId());
        assertEquals("", bean.getName());
        assertEquals("", bean.getType());
        assertEquals(0, bean.getPrice());
        assertEquals("", bean.getDesc());
        assertNotNull(bean.getDeadline());
        assertEquals("", bean.getLocation());
    }
    
    @Test
    public void testConstructorWithNegativePrice() {
        TenderBean bean = new TenderBean("T002", "Test Tender", "Test Type", -1000, "Test Description", "2024-06-15", "Test Location");
        
        assertEquals(-1000, bean.getPrice());
    }
    
    @Test
    public void testConstructorWithMaxPrice() {
        TenderBean bean = new TenderBean("T003", "Max Price Tender", "Government", Integer.MAX_VALUE, "Maximum price tender", "2024-03-01", "Washington");
        
        assertEquals(Integer.MAX_VALUE, bean.getPrice());
    }
    
    @Test
    public void testConstructorWithMinPrice() {
        TenderBean bean = new TenderBean("T004", "Min Price Tender", "Private", Integer.MIN_VALUE, "Minimum price tender", "2024-08-20", "California");
        
        assertEquals(Integer.MIN_VALUE, bean.getPrice());
    }
    
    @Test
    public void testConstructorWithValidDateFormats() {
        TenderBean bean1 = new TenderBean("T005", "Date Test 1", "Test", 1000, "Test", "2024-01-15", "Location");
  
        assertNotNull(bean1.getDeadline());
    }
    
    @Test
    public void testConstructorWithInvalidDateFormat() {
        TenderBean bean = new TenderBean("T008", "Invalid Date", "Test", 1000, "Test", "invalid-date", "Location");
        
        assertNull(bean.getDeadline());
    }
    
    @Test
    public void testConstructorWithEmptyDate() {
        TenderBean bean = new TenderBean("T009", "Empty Date", "Test", 1000, "Test", "", "Location");
        
        assertNull(bean.getDeadline());
    }
    
    @Test
    public void testConstructorWithNullDate() {
        TenderBean bean = new TenderBean("T010", "Null Date", "Test", 1000, "Test", null, "Location");
        
        assertNull(bean.getDeadline());
    }
    
    @Test
    public void testConstructorWithWrongDateFormat() {
        TenderBean bean = new TenderBean("T011", "Wrong Format", "Test", 1000, "Test", "31/12/2024", "Location");
        
        assertNull(bean.getDeadline());
    }
    
    // Getter and Setter Tests
    @Test
    public void testGetSetId() {
        tenderBean.setId("TENDER_001");
        assertEquals("TENDER_001", tenderBean.getId());
    }
    
    @Test
    public void testGetSetIdNull() {
        tenderBean.setId(null);
        assertNull(tenderBean.getId());
    }
    
    @Test
    public void testGetSetIdEmpty() {
        tenderBean.setId("");
        assertEquals("", tenderBean.getId());
    }
    
    @Test
    public void testGetSetName() {
        tenderBean.setName("Bridge Construction Project");
        assertEquals("Bridge Construction Project", tenderBean.getName());
    }
    
    @Test
    public void testGetSetNameNull() {
        tenderBean.setName(null);
        assertNull(tenderBean.getName());
    }
    
    @Test
    public void testGetSetNameEmpty() {
        tenderBean.setName("");
        assertEquals("", tenderBean.getName());
    }
    
    @Test
    public void testGetSetType() {
        tenderBean.setType("Government");
        assertEquals("Government", tenderBean.getType());
    }
    
    @Test
    public void testGetSetTypeNull() {
        tenderBean.setType(null);
        assertNull(tenderBean.getType());
    }
    
    @Test
    public void testGetSetTypeEmpty() {
        tenderBean.setType("");
        assertEquals("", tenderBean.getType());
    }
    
    @Test
    public void testGetSetPrice() {
        tenderBean.setPrice(750000);
        assertEquals(750000, tenderBean.getPrice());
    }
    
    @Test
    public void testGetSetPriceZero() {
        tenderBean.setPrice(0);
        assertEquals(0, tenderBean.getPrice());
    }
    
    @Test
    public void testGetSetPriceNegative() {
        tenderBean.setPrice(-50000);
        assertEquals(-50000, tenderBean.getPrice());
    }
    
    @Test
    public void testGetSetPriceMaxValue() {
        tenderBean.setPrice(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, tenderBean.getPrice());
    }
    
    @Test
    public void testGetSetPriceMinValue() {
        tenderBean.setPrice(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, tenderBean.getPrice());
    }
    
    @Test
    public void testGetSetDesc() {
        tenderBean.setDesc("This is a detailed description of the tender project");
        assertEquals("This is a detailed description of the tender project", tenderBean.getDesc());
    }
    
    @Test
    public void testGetSetDescNull() {
        tenderBean.setDesc(null);
        assertNull(tenderBean.getDesc());
    }
    
    @Test
    public void testGetSetDescEmpty() {
        tenderBean.setDesc("");
        assertEquals("", tenderBean.getDesc());
    }
    
    @Test
    public void testGetSetDeadline() {
        Date deadline = new Date();
        tenderBean.setDeadline(deadline);
        assertEquals(deadline, tenderBean.getDeadline());
        assertSame(deadline, tenderBean.getDeadline());
    }
    
    @Test
    public void testGetSetDeadlineNull() {
        tenderBean.setDeadline(null);
        assertNull(tenderBean.getDeadline());
    }
    
    @Test
    public void testGetSetLocation() {
        tenderBean.setLocation("San Francisco, CA");
        assertEquals("San Francisco, CA", tenderBean.getLocation());
    }
    
    @Test
    public void testGetSetLocationNull() {
        tenderBean.setLocation(null);
        assertNull(tenderBean.getLocation());
    }
    
    @Test
    public void testGetSetLocationEmpty() {
        tenderBean.setLocation("");
        assertEquals("", tenderBean.getLocation());
    }
    
    // Serializable Tests
    @Test
    public void testSerializableInterface() {
        assertTrue(tenderBean instanceof java.io.Serializable);
    }
    
    @Test
    public void testSerializableClassStructure() {
        assertNotNull(tenderBean);
        assertTrue(java.io.Serializable.class.isAssignableFrom(TenderBean.class));
    }
    
    // Date Parsing Edge Cases
    @Test
    public void testDateParsingWithLeapYear() {
        TenderBean bean = new TenderBean("T012", "Leap Year Test", "Test", 1000, "Test", "2024-02-29", "Location");
        
        assertNotNull(bean.getDeadline());
    }
    
    @Test
    public void testDateParsingWithInvalidLeapYear() {
        TenderBean bean = new TenderBean("T013", "Invalid Leap Year", "Test", 1000, "Test", "2023-02-29", "Location");
        
        assertNull(bean.getDeadline());
    }
    
    @Test
    public void testDateParsingWithMonthBoundary() {
        TenderBean bean1 = new TenderBean("T014", "Month Start", "Test", 1000, "Test", "2024-01-01", "Location");
        TenderBean bean2 = new TenderBean("T015", "Month End", "Test", 1000, "Test", "2024-12-31", "Location");
        
        assertNotNull(bean1.getDeadline());
        assertNotNull(bean2.getDeadline());
    }
    
    @Test
    public void testDateParsingWithInvalidMonth() {
        TenderBean bean = new TenderBean("T016", "Invalid Month", "Test", 1000, "Test", "2024-13-01", "Location");
        assertNull(bean.getDeadline());
    }
    
    @Test
    public void testDateParsingWithInvalidDay() {
        TenderBean bean = new TenderBean("T017", "Invalid Day", "Test", 1000, "Test", "2024-01-32", "Location");
        
        assertNull(bean.getDeadline());
    }
    
    @Test
    public void testDateParsingWithDifferentFormats() {
        TenderBean bean1 = new TenderBean("T018", "Format Test 1", "Test", 1000, "Test", "01-01-2024", "Location");
        TenderBean bean2 = new TenderBean("T019", "Format Test 2", "Test", 1000, "Test", "2024/01/01", "Location");
        TenderBean bean3 = new TenderBean("T020", "Format Test 3", "Test", 1000, "Test", "Jan 01, 2024", "Location");
        
        assertNull(bean1.getDeadline());
        assertNull(bean2.getDeadline());
        assertNull(bean3.getDeadline());
    }
    
    // Boundary Value Tests
    @Test
    public void testLargeStringValues() {
        String longString = "A".repeat(1000);
        tenderBean.setId(longString);
        tenderBean.setName(longString);
        tenderBean.setType(longString);
        tenderBean.setDesc(longString);
        tenderBean.setLocation(longString);
        
        assertEquals(longString, tenderBean.getId());
        assertEquals(longString, tenderBean.getName());
        assertEquals(longString, tenderBean.getType());
        assertEquals(longString, tenderBean.getDesc());
        assertEquals(longString, tenderBean.getLocation());
    }
    
    @Test
    public void testSpecialCharactersInStrings() {
        String specialChars = "!@#$%^&*()_+-=[]{}|;':\",./<>?";
        tenderBean.setId(specialChars);
        tenderBean.setName(specialChars);
        tenderBean.setType(specialChars);
        tenderBean.setDesc(specialChars);
        tenderBean.setLocation(specialChars);
        
        assertEquals(specialChars, tenderBean.getId());
        assertEquals(specialChars, tenderBean.getName());
        assertEquals(specialChars, tenderBean.getType());
        assertEquals(specialChars, tenderBean.getDesc());
        assertEquals(specialChars, tenderBean.getLocation());
    }
    


    
    // Mixed Parameter Constructor Tests
    @Test
    public void testConstructorWithMixedNullAndValidValues() {
        TenderBean bean = new TenderBean("T021", null, "Infrastructure", 25000, null, "2024-05-15", "Boston");
        
        assertEquals("T021", bean.getId());
        assertNull(bean.getName());
        assertEquals("Infrastructure", bean.getType());
        assertEquals(25000, bean.getPrice());
        assertNull(bean.getDesc());
        assertNotNull(bean.getDeadline());
        assertEquals("Boston", bean.getLocation());
    }
    

}