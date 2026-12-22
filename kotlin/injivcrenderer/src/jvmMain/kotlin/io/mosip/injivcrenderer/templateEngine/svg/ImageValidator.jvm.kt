package io.mosip.injivcrenderer.templateEngine.svg

import io.mosip.injivcrenderer.common.encodeToBase64

// Batik fails the whole PDF on one broken image, so the image is tried on its own with the same converter
internal actual fun canRenderImage(bytes: ByteArray, mediaType: String): Boolean {
    val svg = """<svg xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" width="10" height="10">""" +
        """<image width="10" height="10" xlink:href="data:$mediaType;base64,${encodeToBase64(bytes)}"/></svg>"""
    return runCatching { svgListToPdfBase64(listOf(svg)) }.isSuccess
}
