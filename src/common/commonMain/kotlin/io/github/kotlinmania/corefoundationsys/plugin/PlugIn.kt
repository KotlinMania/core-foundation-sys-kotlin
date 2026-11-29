// port-lint: source plugin.rs
package io.github.kotlinmania.corefoundationsys.plugin

import io.github.kotlinmania.corefoundationsys.base.CFAllocatorRef
import io.github.kotlinmania.corefoundationsys.bundle.CFPlugInRef
import io.github.kotlinmania.corefoundationsys.uuid.CFUUIDRef

public class __CFPlugInInstance
public typealias CFPlugInInstanceRef = __CFPlugInInstance

public typealias CFPlugInDynamicRegisterFunction = (plugIn: CFPlugInRef?) -> Unit
public typealias CFPlugInUnloadFunction = (plugIn: CFPlugInRef?) -> Unit
public typealias CFPlugInFactoryFunction = (allocator: CFAllocatorRef, typeUUID: CFUUIDRef?) -> Any?

public typealias CFPlugInInstanceGetInterfaceFunction = (instance: CFPlugInInstanceRef?, interfaceName: String?, ftbl: Any?) -> Boolean
public typealias CFPlugInInstanceDeallocateInstanceDataFunction = (instanceData: Any?) -> Unit
