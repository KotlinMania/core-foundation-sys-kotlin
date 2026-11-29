package io.github.kotlinmania.corefoundationsys.filedescriptor

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFFileDescriptor {
    public const val TYPE_ID: CFTypeID = 50L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
