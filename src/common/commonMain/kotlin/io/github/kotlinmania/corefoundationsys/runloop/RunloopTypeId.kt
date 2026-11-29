package io.github.kotlinmania.corefoundationsys.runloop

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFRunLoop {
    public const val TYPE_ID: CFTypeID = 40L

    public fun getTypeID(): CFTypeID = TYPE_ID
}

public object CFRunLoopSource {
    public const val TYPE_ID: CFTypeID = 41L

    public fun getTypeID(): CFTypeID = TYPE_ID
}

public object CFRunLoopObserver {
    public const val TYPE_ID: CFTypeID = 42L

    public fun getTypeID(): CFTypeID = TYPE_ID
}

public object CFRunLoopTimer {
    public const val TYPE_ID: CFTypeID = 43L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
