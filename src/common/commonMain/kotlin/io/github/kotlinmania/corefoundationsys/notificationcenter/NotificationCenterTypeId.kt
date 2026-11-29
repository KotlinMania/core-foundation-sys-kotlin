package io.github.kotlinmania.corefoundationsys.notificationcenter

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFNotificationCenter {
    public const val TYPE_ID: CFTypeID = 36L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
