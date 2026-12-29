package p076Q0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: Q0.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1262d {
    /* JADX INFO: renamed from: a */
    public static Intent m2259a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i4) {
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i4);
    }
}
