package com.lightsourcelabs.droidlab.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class RestartReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC3284h.m5898e(context, "context");
        if (!context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            Log.d("DroidLab.Restart", "RestartReceiver fired but service is inactive - skipping.");
            return;
        }
        Log.d("DroidLab.Restart", "RestartReceiver fired - restarting service.");
        Intent intent2 = new Intent(context, (Class<?>) GestureDetectionService.class);
        intent2.setAction("ACTION_START");
        try {
            context.startForegroundService(intent2);
        } catch (Exception e2) {
            AbstractC0025a.m54p("Failed to restart service: ", e2.getMessage(), "DroidLab.Restart", e2);
        }
    }
}
