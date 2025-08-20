/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package test.java.com.hit.beans;

import com.hit.beans.NoticeBean;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

/**
 *
 * @author user
 */
public class NoticeBeanTest {
    
      private NoticeBean noticeBean;
    
@Before
    public void setUp() throws Exception {
        noticeBean = new NoticeBean();
    }
    
     // Default Constructor Tests
    @Test
    public void testDefaultConstructor() {
        NoticeBean bean = new NoticeBean();
        assertNotNull(bean);
        assertEquals(0, bean.getNoticeId());
        assertNull(bean.getNoticeTitle());
        assertNull(bean.getNoticeInfo());
    }
    
       // Parameterized Constructor Tests
    @Test
    public void testParameterizedConstructorValidValues() {
        NoticeBean bean = new NoticeBean(1, "System Maintenance", "The system will be down for maintenance from 10 PM to 2 AM");
        
        assertEquals(1, bean.getNoticeId());
        assertEquals("System Maintenance", bean.getNoticeTitle());
        assertEquals("The system will be down for maintenance from 10 PM to 2 AM", bean.getNoticeInfo());
    }
    
        @Test
    public void testParameterizedConstructorZeroId() {
        NoticeBean bean = new NoticeBean(0, "Zero ID Notice", "Notice with zero ID");
        
        assertEquals(0, bean.getNoticeId());
        assertEquals("Zero ID Notice", bean.getNoticeTitle());
        assertEquals("Notice with zero ID", bean.getNoticeInfo());
    }
    
    
        @Test
    public void testParameterizedConstructorNegativeId() {
        NoticeBean bean = new NoticeBean(-1, "Negative ID Notice", "Notice with negative ID");
        
        assertEquals(-1, bean.getNoticeId());
        assertEquals("Negative ID Notice", bean.getNoticeTitle());
        assertEquals("Notice with negative ID", bean.getNoticeInfo());
    }
    
    
        @Test
    public void testParameterizedConstructorMaxIntId() {
        NoticeBean bean = new NoticeBean(Integer.MAX_VALUE, "Max ID Notice", "Notice with maximum ID");
        
        assertEquals(Integer.MAX_VALUE, bean.getNoticeId());
        assertEquals("Max ID Notice", bean.getNoticeTitle());
        assertEquals("Notice with maximum ID", bean.getNoticeInfo());
    }
    
    
        @Test
    public void testParameterizedConstructorMinIntId() {
        NoticeBean bean = new NoticeBean(Integer.MIN_VALUE, "Min ID Notice", "Notice with minimum ID");
        
        assertEquals(Integer.MIN_VALUE, bean.getNoticeId());
        assertEquals("Min ID Notice", bean.getNoticeTitle());
        assertEquals("Notice with minimum ID", bean.getNoticeInfo());
    }
    
        @Test
    public void testParameterizedConstructorNullTitle() {
        NoticeBean bean = new NoticeBean(1, null, "Notice with null title");
        
        assertEquals(1, bean.getNoticeId());
        assertNull(bean.getNoticeTitle());
        assertEquals("Notice with null title", bean.getNoticeInfo());
    }
    
        @Test
    public void testParameterizedConstructorNullInfo() {
        NoticeBean bean = new NoticeBean(1, "Notice Title", null);
        
        assertEquals(1, bean.getNoticeId());
        assertEquals("Notice Title", bean.getNoticeTitle());
        assertNull(bean.getNoticeInfo());
    }
    
        @Test
    public void testParameterizedConstructorNullTitleAndInfo() {
        NoticeBean bean = new NoticeBean(1, null, null);
        
        assertEquals(1, bean.getNoticeId());
        assertNull(bean.getNoticeTitle());
        assertNull(bean.getNoticeInfo());
    }
    
        @Test
    public void testParameterizedConstructorEmptyStrings() {
        NoticeBean bean = new NoticeBean(1, "", "");
        
        assertEquals(1, bean.getNoticeId());
        assertEquals("", bean.getNoticeTitle());
        assertEquals("", bean.getNoticeInfo());
    }
    
    //special character test
      @Test
    public void testGetSetNoticeTitleSpecialCharacters() {
        String specialChars = "!@#$%^&*()_+-=[]{}|;':\",./<>?";
        noticeBean.setNoticeTitle(specialChars);
        assertEquals(specialChars, noticeBean.getNoticeTitle());
    }
    
    
    // testing numaric string in notice and tile 
       @Test
    public void testGetSetNoticeTitleNumericString() {
        noticeBean.setNoticeTitle("12345");
        assertEquals("12345", noticeBean.getNoticeTitle());
    }
    
    
    // mixed content 
      @Test
    public void testGetSetNoticeTitleMixedContent() {
        noticeBean.setNoticeTitle("Notice 123: System Update!");
        assertEquals("Notice 123: System Update!", noticeBean.getNoticeTitle());
    }
    
    
    // Boundary Value Tests
    @Test
    public void testBoundaryValues() {
        noticeBean.setNoticeId(1);
        noticeBean.setNoticeTitle("A");
        noticeBean.setNoticeInfo("X");
        
        assertEquals(1, noticeBean.getNoticeId());
        assertEquals("A", noticeBean.getNoticeTitle());
        assertEquals("X", noticeBean.getNoticeInfo());
    }
    
    @Test
    public void testEmptyVsNull() {
        NoticeBean emptyBean = new NoticeBean(0, "", "");
        NoticeBean nullBean = new NoticeBean(0, null, null);
        
        assertEquals(emptyBean.getNoticeId(), nullBean.getNoticeId());
        assertNotEquals(emptyBean.getNoticeTitle(), nullBean.getNoticeTitle());
        assertNotEquals(emptyBean.getNoticeInfo(), nullBean.getNoticeInfo());
        
        assertNotNull(emptyBean.getNoticeTitle());
        assertNull(nullBean.getNoticeTitle());
        assertNotNull(emptyBean.getNoticeInfo());
        assertNull(nullBean.getNoticeInfo());
    }
    
    @Test
    public void testStringLengthVariations() {
        String singleChar = "A";
        String mediumString = "Medium length string for testing";
        String longString = "Very long string ".repeat(100);
        
        noticeBean.setNoticeTitle(singleChar);
        assertEquals(singleChar, noticeBean.getNoticeTitle());
        
        noticeBean.setNoticeTitle(mediumString);
        assertEquals(mediumString, noticeBean.getNoticeTitle());
        
        noticeBean.setNoticeTitle(longString);
        assertEquals(longString, noticeBean.getNoticeTitle());
    }
    
    
    
    
}
