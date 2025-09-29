/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package rules;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * JUnit tests for RulesOf6005.
 */
public class RulesOf6005Test {
    
    /**
     * Tests the mayUseCodeInAssignment method.
     */
    @Test
    public void testMayUseCodeInAssignment() {
        assertFalse("Expected false: un-cited publicly-available code",
                RulesOf6005.mayUseCodeInAssignment(false, true, false, false, false));
        assertTrue("Expected true: self-written required code",
                RulesOf6005.mayUseCodeInAssignment(true, false, true, true, true));
    }
    
    
    /**
     * Tests that self-written code is always allowed, even if implementation is not required.
     */
    @Test
    public void testSelfWrittenNotRequired() {
        assertTrue("Expected true: self-written not required",
                RulesOf6005.mayUseCodeInAssignment(true, false, false, false, false));
    }

    /**
     * Tests that cited, publicly-available, non-coursework code is allowed if implementation not required.
     */
    @Test
    public void testCitedPublicCodeAllowed() {
        assertTrue("Expected true: cited public non-coursework code not required",
                RulesOf6005.mayUseCodeInAssignment(false, true, false, true, false));
    }
    
    
}
