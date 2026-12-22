package io.mosip.injivcrenderer.templateEngine.svg

import android.graphics.BitmapFactory
import java.io.ByteArrayInputStream
import javax.xml.parsers.DocumentBuilderFactory

internal actual fun canRenderImage(bytes: ByteArray, mediaType: String): Boolean {
    if (mediaType == "image/svg+xml") return isSvgDocument(bytes)
    return BitmapFactory.decodeByteArray(bytes, 0, bytes.size) != null
}

private fun isSvgDocument(bytes: ByteArray): Boolean {
    val root = runCatching {
        DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(ByteArrayInputStream(bytes)).documentElement
    }.getOrNull()
    return root?.nodeName?.substringAfter(':') == "svg"
}
