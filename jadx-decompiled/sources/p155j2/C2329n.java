package p155j2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p110Z2.C1522a;

/* JADX INFO: renamed from: j2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2329n extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public Context f8094a;

    /* JADX INFO: renamed from: b */
    public final C1522a f8095b;

    public C2329n(C1522a c1522a) {
        this.f8095b = c1522a;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            Object obj = this.f8095b.f5313k;
            throw null;
        }
    }
}
