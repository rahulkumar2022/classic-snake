package com.synergeticsciences.classicsnake.data.models

import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for Position data class.
 */
class PositionTest {
    
    @Test
    fun `plus operator should add positions correctly`() {
        val pos1 = Position(5, 10)
        val pos2 = Position(3, -2)
        val result = pos1 + pos2
        
        assertEquals(Position(8, 8), result)
    }
    
    @Test
    fun `wrap should handle negative x`() {
        val pos = Position(-1, 5)
        val wrapped = pos.wrap(20, 20)
        
        assertEquals(Position(19, 5), wrapped)
    }
    
    @Test
    fun `wrap should handle negative y`() {
        val pos = Position(5, -1)
        val wrapped = pos.wrap(20, 20)
        
        assertEquals(Position(5, 19), wrapped)
    }
    
    @Test
    fun `wrap should handle x overflow`() {
        val pos = Position(20, 5)
        val wrapped = pos.wrap(20, 20)
        
        assertEquals(Position(0, 5), wrapped)
    }
    
    @Test
    fun `wrap should handle y overflow`() {
        val pos = Position(5, 20)
        val wrapped = pos.wrap(20, 20)
        
        assertEquals(Position(5, 0), wrapped)
    }
    
    @Test
    fun `wrap should not modify valid position`() {
        val pos = Position(10, 10)
        val wrapped = pos.wrap(20, 20)
        
        assertEquals(pos, wrapped)
    }
}

