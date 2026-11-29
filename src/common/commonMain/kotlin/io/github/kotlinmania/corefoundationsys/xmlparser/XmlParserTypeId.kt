package io.github.kotlinmania.corefoundationsys.xmlparser

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFXMLParser {
    public const val TYPE_ID: CFTypeID = 59L

    public fun getTypeID(): CFTypeID = TYPE_ID

    public const val TREE_ERROR_DESCRIPTION: String = "kCFXMLTreeErrorDescription"
    public const val TREE_ERROR_LINE_NUMBER: String = "kCFXMLTreeErrorLineNumber"
    public const val TREE_ERROR_LOCATION: String = "kCFXMLTreeErrorLocation"
    public const val TREE_ERROR_STATUS_CODE: String = "kCFXMLTreeErrorStatusCode"
}
