package io.github.kotlinmania.corefoundationsys.timezone

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFTimeZone {
    public const val TYPE_ID: CFTypeID = 38L

    public fun getTypeID(): CFTypeID = TYPE_ID

    public const val SYSTEM_TIME_ZONE_DID_CHANGE_NOTIFICATION: String = "kCFTimeZoneSystemTimeZoneDidChangeNotification"
}
