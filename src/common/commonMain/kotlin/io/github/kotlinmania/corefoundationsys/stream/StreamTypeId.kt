package io.github.kotlinmania.corefoundationsys.stream

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFReadStream {
    public const val TYPE_ID: CFTypeID = 45L

    public fun getTypeID(): CFTypeID = TYPE_ID
}

public object CFWriteStream {
    public const val TYPE_ID: CFTypeID = 46L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
