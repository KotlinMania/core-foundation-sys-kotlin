package io.github.kotlinmania.corefoundationsys.number

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFNumber {
    public const val TYPE_ID: CFTypeID = 32L

    public fun getTypeID(): CFTypeID = TYPE_ID
}

public object CFBooleanObject {
    public const val TYPE_ID: CFTypeID = 33L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
