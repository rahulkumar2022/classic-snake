package com.synergeticsciences.classicsnake.data.models

import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for Direction enum.
 */
class DirectionTest {
    
    @Test
    fun `UP and DOWN should be opposite`() {
        assertTrue(Direction.UP.isOpposite(Direction.DOWN))
        assertTrue(Direction.DOWN.isOpposite(Direction.UP))
    }
    
    @Test
    fun `LEFT and RIGHT should be opposite`() {
        assertTrue(Direction.LEFT.isOpposite(Direction.RIGHT))
        assertTrue(Direction.RIGHT.isOpposite(Direction.LEFT))
    }
    
    @Test
    fun `UP and LEFT should not be opposite`() {
        assertFalse(Direction.UP.isOpposite(Direction.LEFT))
        assertFalse(Direction.LEFT.isOpposite(Direction.UP))
    }
    
    @Test
    fun `UP and RIGHT should not be opposite`() {
        assertFalse(Direction.UP.isOpposite(Direction.RIGHT))
        assertFalse(Direction.RIGHT.isOpposite(Direction.UP))
    }
    
    @Test
    fun `DOWN and LEFT should not be opposite`() {
        assertFalse(Direction.DOWN.isOpposite(Direction.LEFT))
        assertFalse(Direction.LEFT.isOpposite(Direction.DOWN))
    }
    
    @Test
    fun `DOWN and RIGHT should not be opposite`() {
        assertFalse(Direction.DOWN.isOpposite(Direction.RIGHT))
        assertFalse(Direction.RIGHT.isOpposite(Direction.DOWN))
    }
    
    @Test
    fun `direction should not be opposite to itself`() {
        assertFalse(Direction.UP.isOpposite(Direction.UP))
        assertFalse(Direction.DOWN.isOpposite(Direction.DOWN))
        assertFalse(Direction.LEFT.isOpposite(Direction.LEFT))
        assertFalse(Direction.RIGHT.isOpposite(Direction.RIGHT))
    }
    
    @Test
    fun `direction deltas should be correct`() {
        assertEquals(Position(0, -1), Direction.UP.delta)
        assertEquals(Position(0, 1), Direction.DOWN.delta)
        assertEquals(Position(-1, 0), Direction.LEFT.delta)
        assertEquals(Position(1, 0), Direction.RIGHT.delta)
    }
}

