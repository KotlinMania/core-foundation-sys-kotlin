package io.github.kotlinmania.corefoundationsys.messageport

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFMessagePort {
    public const val TYPE_ID: CFTypeID = 51L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
