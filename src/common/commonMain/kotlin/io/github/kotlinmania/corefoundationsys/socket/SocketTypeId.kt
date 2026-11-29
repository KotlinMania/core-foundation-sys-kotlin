package io.github.kotlinmania.corefoundationsys.socket

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFSocket {
    public const val TYPE_ID: CFTypeID = 44L

    public fun getTypeID(): CFTypeID = TYPE_ID

    public const val COMMAND_KEY: String = "kCFSocketCommandKey"
    public const val NAME_KEY: String = "kCFSocketNameKey"
    public const val VALUE_KEY: String = "kCFSocketValueKey"
    public const val RESULT_KEY: String = "kCFSocketResultKey"
    public const val ERROR_KEY: String = "kCFSocketErrorKey"
    public const val REGISTER_COMMAND: String = "kCFSocketRegisterCommand"
    public const val RETRIEVE_COMMAND: String = "kCFSocketRetrieveCommand"
}
