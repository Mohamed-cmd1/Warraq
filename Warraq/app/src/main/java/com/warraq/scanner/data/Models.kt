package com.warraq.scanner.data

import com.warraq.scanner.core.PageFilter
import com.warraq.scanner.core.Placement
import com.warraq.scanner.core.Quad
import java.util.UUID

fun newId(): String = UUID.randomUUID().toString()

/** A signature placed on a page. [image] is a PNG owned by the draft. */
data class Stamp(val id: String = newId(), val image: String, val placement: Placement)

/** A page is the untouched source photo plus the edits applied at render time. */
data class DraftPage(
    val id: String = newId(),
    val source: String,
    val quad: Quad = Quad.FULL,
    val rotation: Int = 0,
    val filter: PageFilter = PageFilter.NATURAL,
    val stamps: List<Stamp> = emptyList(),
)

data class Draft(
    val name: String = "",
    val folder: String = "",
    val pages: List<DraftPage> = emptyList(),
)
