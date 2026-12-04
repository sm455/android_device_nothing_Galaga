/*
 * Copyright (C) 2026 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.aac

import android.app.Service
import android.content.Intent
import android.os.IBinder

class AacService : Service() {
    private lateinit var aacHelper: AacHelper

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        aacHelper = AacHelper(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        aacHelper.updateRouting()
        return START_STICKY
    }

    override fun onDestroy() {
        aacHelper.release()
        super.onDestroy()
    }
}
