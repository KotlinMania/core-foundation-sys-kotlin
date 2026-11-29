package io.github.kotlinmania.corefoundationsys.plugin

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFPlugIn {
    public const val TYPE_ID: CFTypeID = 53L

    public fun getTypeID(): CFTypeID = TYPE_ID

    public const val DYNAMIC_REGISTRATION_KEY: String = "kCFPlugInDynamicRegistrationKey"
    public const val DYNAMIC_REGISTER_FUNCTION_KEY: String = "kCFPlugInDynamicRegisterFunctionKey"
    public const val UNLOAD_FUNCTION_KEY: String = "kCFPlugInUnloadFunctionKey"
    public const val FACTORIES_KEY: String = "kCFPlugInFactoriesKey"
    public const val TYPES_KEY: String = "kCFPlugInTypesKey"
}

public object CFPlugInInstance {
    public const val TYPE_ID: CFTypeID = 54L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
