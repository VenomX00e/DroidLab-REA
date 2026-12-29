package com.lightsourcelabs.droidlab.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class BootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        if (action.equals("android.intent.action.BOOT_COMPLETED") || action.equals("android.intent.action.QUICKBOOT_POWERON") || action.equals("android.intent.action.MY_PACKAGE_REPLACED")) {
            AbstractC0025a.m55q("Boot/Update receiver fired (", action, ") - checking if service was active.", "DroidLab.Boot");
            if (!context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
                Log.d("DroidLab.Boot", "Service was not active before reboot/update - skipping.");
                return;
            }
            Log.d("DroidLab.Boot", "Auto-restarting service after boot/update.");
            Intent intent2 = new Intent(context, (Class<?>) GestureDetectionService.class);
            intent2.setAction("ACTION_START");
            try {
                context.startForegroundService(intent2);
            } catch (Exception e2) {
                AbstractC0025a.m54p("Failed to start service on boot/update: ", e2.getMessage(), "DroidLab.Boot", e2);
            }
        }
    }
}
