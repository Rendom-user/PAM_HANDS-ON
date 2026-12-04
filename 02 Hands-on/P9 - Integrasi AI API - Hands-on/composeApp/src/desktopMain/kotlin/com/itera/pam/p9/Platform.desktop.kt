package com.itera.pam.p9

actual fun getPlatformName(): String = "Desktop JVM ${System.getProperty("java.version")}"
