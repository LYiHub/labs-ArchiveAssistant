package com.lyihub.archiveassistant.ui.screens

import org.junit.Assert.assertEquals
import org.junit.Test

class MemorialReadingScrollTest {
  @Test
  fun snapTarget_withoutFling_usesNearestPage() {
    val target =
      MemorialReadingScroll.snapTarget(
        startScrollX = 0f,
        currentScrollX = 180f,
        pointerVelocityX = 0f,
        minFlingVelocity = 100f,
        articleWidth = 200f,
        maxScrollX = 600f,
        maxStartPageIndex = 3,
      )

    assertEquals(200f, target, 0.001f)
  }

  @Test
  fun snapTarget_fastSwipeLeft_advancesEvenIfStillNearStart() {
    val target =
      MemorialReadingScroll.snapTarget(
        startScrollX = 0f,
        currentScrollX = 40f,
        pointerVelocityX = -800f,
        minFlingVelocity = 100f,
        articleWidth = 200f,
        maxScrollX = 600f,
        maxStartPageIndex = 3,
      )

    assertEquals(200f, target, 0.001f)
  }

  @Test
  fun snapTarget_fastSwipeRight_returnsToPreviousPage() {
    val target =
      MemorialReadingScroll.snapTarget(
        startScrollX = 200f,
        currentScrollX = 160f,
        pointerVelocityX = 800f,
        minFlingVelocity = 100f,
        articleWidth = 200f,
        maxScrollX = 600f,
        maxStartPageIndex = 3,
      )

    assertEquals(0f, target, 0.001f)
  }

  @Test
  fun snapTarget_clampsAtEnds() {
    val atStart =
      MemorialReadingScroll.snapTarget(
        startScrollX = 0f,
        currentScrollX = 10f,
        pointerVelocityX = 800f,
        minFlingVelocity = 100f,
        articleWidth = 200f,
        maxScrollX = 600f,
        maxStartPageIndex = 3,
      )
    val atEnd =
      MemorialReadingScroll.snapTarget(
        startScrollX = 600f,
        currentScrollX = 590f,
        pointerVelocityX = -800f,
        minFlingVelocity = 100f,
        articleWidth = 200f,
        maxScrollX = 600f,
        maxStartPageIndex = 3,
      )

    assertEquals(0f, atStart, 0.001f)
    assertEquals(600f, atEnd, 0.001f)
  }
}
