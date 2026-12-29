package p146h2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import p197s2.HandlerC3065d;

/* JADX INFO: renamed from: h2.i */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC2150i extends HandlerC3065d {

    /* JADX INFO: renamed from: a */
    public final Context f7419a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2145d f7420b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2150i(C2145d c2145d, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.f7420b = c2145d;
        this.f7419a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i4 = message.what;
        if (i4 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i4);
            return;
        }
        int i5 = AbstractC2146e.f7413a;
        C2145d c2145d = this.f7420b;
        Context context = this.f7419a;
        int iM4333b = c2145d.m4333b(context, i5);
        AtomicBoolean atomicBoolean = AbstractC2147f.f7414a;
        if (iM4333b == 1 || iM4333b == 2 || iM4333b == 3 || iM4333b == 9) {
            Intent intentM4332a = c2145d.m4332a(iM4333b, context, "n");
            c2145d.m4330f(context, iM4333b, intentM4332a == null ? null : PendingIntent.getActivity(context, 0, intentM4332a, 201326592));
        }
    }
}
