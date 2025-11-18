package com.google.maps.android.compose

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import com.google.android.gms.maps.GoogleMapOptions
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.reflect.KClass

class GoogleMapTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testMapInLiteModeDontCrashAfterUsingMapColorScheme() {
        val countDownLatch = CountDownLatch(1)
        assertExceptionIsNotThrown(UnsupportedOperationException::class) {
            composeTestRule.setContent {
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    googleMapOptionsFactory = {
                        GoogleMapOptions().liteMode(true)
                    },
                    onMapLoaded = {
                        countDownLatch.countDown()
                    }
                ) {
                }
            }
            countDownLatch.await(30, TimeUnit.SECONDS)
        }
    }

    private fun <T: Exception> assertExceptionIsNotThrown(exception: KClass<T>, block: () -> Unit) {
        try {
            block()
        } catch (e: Exception) {
            if (exception.isInstance(e)) {
                fail("${e.javaClass.simpleName} was thrown")
            }
        }
    }
}