package io.github.kotlinmania.corefoundationsys.bundle

import io.github.kotlinmania.corefoundationsys.base.CFTypeID
import io.github.kotlinmania.corefoundationsys.base.CFUInt32

public const val kCFBundleExecutableArchitectureI386: CFUInt32 = K_CF_BUNDLE_EXECUTABLE_ARCHITECTURE_I386
public const val kCFBundleExecutableArchitecturePPC: CFUInt32 = K_CF_BUNDLE_EXECUTABLE_ARCHITECTURE_PPC
public const val kCFBundleExecutableArchitectureX86_64: CFUInt32 = K_CF_BUNDLE_EXECUTABLE_ARCHITECTURE_X86_64
public const val kCFBundleExecutableArchitecturePPC64: CFUInt32 = K_CF_BUNDLE_EXECUTABLE_ARCHITECTURE_PPC64

public object CFBundle {
    public const val TYPE_ID: CFTypeID = 23L

    public fun getTypeID(): CFTypeID = TYPE_ID

    public const val INFO_DICTIONARY_VERSION_KEY: String = "CFBundleInfoDictionaryVersion"
    public const val EXECUTABLE_KEY: String = "CFBundleExecutable"
    public const val IDENTIFIER_KEY: String = "CFBundleIdentifier"
    public const val VERSION_KEY: String = "CFBundleVersion"
    public const val DEVELOPMENT_REGION_KEY: String = "CFBundleDevelopmentRegion"
    public const val NAME_KEY: String = "CFBundleName"
    public const val LOCALIZATIONS_KEY: String = "CFBundleLocalizations"
}
