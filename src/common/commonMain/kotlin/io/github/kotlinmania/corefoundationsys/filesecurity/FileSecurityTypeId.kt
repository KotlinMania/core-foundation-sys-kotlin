package io.github.kotlinmania.corefoundationsys.filesecurity

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFFileSecurity {
    public const val TYPE_ID: CFTypeID = 49L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
