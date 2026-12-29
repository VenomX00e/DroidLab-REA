package p018D2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.I2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0192I2 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (AbstractC3284h.m5894a(intent != null ? intent.getAction() : null, "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
            AbstractC0196J2.m482a();
        }
    }
}
