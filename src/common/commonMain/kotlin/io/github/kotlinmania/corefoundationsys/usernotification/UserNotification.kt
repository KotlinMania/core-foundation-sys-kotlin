// port-lint: source user_notification.rs
package io.github.kotlinmania.corefoundationsys.usernotification

import io.github.kotlinmania.corefoundationsys.base.CFIndex
import io.github.kotlinmania.corefoundationsys.base.CFOptionFlags

public class __CFUserNotification
public typealias CFUserNotificationRef = __CFUserNotification

public typealias CFUserNotificationCallBack = (userNotification: CFUserNotificationRef?, responseFlags: CFOptionFlags) -> Unit

public const val kCFUserNotificationStopAlertLevel: CFOptionFlags = 0L
public const val kCFUserNotificationNoteAlertLevel: CFOptionFlags = 1L
public const val kCFUserNotificationCautionAlertLevel: CFOptionFlags = 2L
public const val kCFUserNotificationPlainAlertLevel: CFOptionFlags = 3L

public const val kCFUserNotificationDefaultResponse: CFOptionFlags = 0L
public const val kCFUserNotificationAlternateResponse: CFOptionFlags = 1L
public const val kCFUserNotificationOtherResponse: CFOptionFlags = 2L
public const val kCFUserNotificationCancelResponse: CFOptionFlags = 3L

public const val kCFUserNotificationNoDefaultButtonFlag: CFOptionFlags = 1L shl 5
public const val kCFUserNotificationUseRadioButtonsFlag: CFOptionFlags = 1L shl 6

public fun cfUserNotificationCheckBoxChecked(i: CFIndex): CFOptionFlags = (1L shl (8 + i))

public fun cfUserNotificationSecureTextField(i: CFIndex): CFOptionFlags = (1L shl (16 + i))

public fun cfUserNotificationPopUpSelection(n: CFIndex): CFOptionFlags = (n.toLong() shl 24)
