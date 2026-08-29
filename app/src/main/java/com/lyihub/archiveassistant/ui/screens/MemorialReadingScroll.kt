package com.lyihub.archiveassistant.ui.screens

import kotlin.math.roundToInt

/**
 * 折页阅读态的横向翻页吸附。根据拖动手势起点、当前位移和手指速度决定落页，
 * 避免只按最近页吸附时快速轻扫却弹回原页。
 */
internal object MemorialReadingScroll {
  fun snapTarget(
    startScrollX: Float,
    currentScrollX: Float,
    pointerVelocityX: Float,
    minFlingVelocity: Float,
    articleWidth: Float,
    maxScrollX: Float,
    maxStartPageIndex: Int,
  ): Float {
    if (articleWidth <= 0f || maxScrollX <= 0f || maxStartPageIndex < 0) return 0f
    val startPage = pageIndex(startScrollX, articleWidth, maxStartPageIndex)
    val nearestPage = pageIndex(currentScrollX, articleWidth, maxStartPageIndex)
    val targetPage =
      when {
        pointerVelocityX < -minFlingVelocity -> (startPage + 1).coerceAtMost(maxStartPageIndex)
        pointerVelocityX > minFlingVelocity -> (startPage - 1).coerceAtLeast(0)
        else -> nearestPage
      }
    return (targetPage * articleWidth).coerceIn(0f, maxScrollX)
  }

  private fun pageIndex(scrollX: Float, articleWidth: Float, maxStartPageIndex: Int): Int {
    return (scrollX / articleWidth).roundToInt().coerceIn(0, maxStartPageIndex)
  }
}
