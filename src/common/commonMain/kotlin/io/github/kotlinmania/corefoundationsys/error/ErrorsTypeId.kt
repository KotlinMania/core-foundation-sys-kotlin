package io.github.kotlinmania.corefoundationsys.error

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFError {
    public const val TYPE_ID: CFTypeID = 27L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
