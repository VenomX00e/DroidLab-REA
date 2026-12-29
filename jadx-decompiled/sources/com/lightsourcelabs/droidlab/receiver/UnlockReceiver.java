package com.lightsourcelabs.droidlab.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class UnlockReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(intent, "intent");
        String action = intent.getAction();
        if (action != null && action.equals("android.intent.action.USER_PRESENT")) {
            Log.d("DroidLab.Unlock", "UnlockReceiver: Device unlocked (USER_PRESENT) received.");
            if (!context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
                Log.d("DroidLab.Unlock", "Service is configured inactive - ignoring unlock wakeup.");
                return;
            }
            if (GestureDetectionService.f6738R0 != null) {
                Log.d("DroidLab.Unlock", "Service is already running. No restart needed.");
                return;
            }
            Log.d("DroidLab.Unlock", "Service was active but currently not running. Waking up/restarting service.");
            Intent intent2 = new Intent(context, (Class<?>) GestureDetectionService.class);
            intent2.setAction("ACTION_START");
            try {
                context.startForegroundService(intent2);
                Log.d("DroidLab.Unlock", "Service start command sent successfully.");
            } catch (Exception e2) {
                AbstractC0025a.m54p("Failed to start service from UnlockReceiver: ", e2.getMessage(), "DroidLab.Unlock", e2);
            }
        }
    }
}
