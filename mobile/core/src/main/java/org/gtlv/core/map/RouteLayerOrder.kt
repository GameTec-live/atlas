package org.gtlv.core.map

import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.SymbolLayer

fun Style.addRouteLineLayer(layer: LineLayer) {
    // Liberty draws one-way symbols before bridges. Anchor to the last
    // base line so bridges stay below the route and labels stay above it.
    val baseLayers = layers
    val lastLine = baseLayers.lastOrNull { it is LineLayer }
    if (lastLine != null) {
        addLayerAbove(layer, lastLine.id)
        return
    }

    val firstSymbol = baseLayers.firstOrNull { it is SymbolLayer }
    if (firstSymbol != null) {
        addLayerBelow(layer, firstSymbol.id)
    } else {
        addLayer(layer)
    }
}
