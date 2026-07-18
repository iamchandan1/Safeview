package com.iamchandan1.safeview.focus

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TimerLogicTest {
    @Test
    fun testStartPauseReset() {
        val vm = TimerViewModel()
        vm.reset(2000)
        vm.start(2000)
        // allow it to run briefly
        Thread.sleep(500)
        assertTrue(vm.isRunning.value)
        vm.pause()
        assertFalse(vm.isRunning.value)
        vm.reset(2000)
        assertTrue(vm.remainingMillis.value == 2000L)
    }
}
