package p174n2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import p160k2.ServiceConnectionC2441z;
import p183p2.C2687b;

/* JADX INFO: renamed from: n2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2576a {

    /* JADX INFO: renamed from: a */
    public static final Object f8845a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile C2576a f8846b;

    /* JADX INFO: renamed from: a */
    public final void m4974a(Context context, ServiceConnectionC2441z serviceConnectionC2441z) {
        try {
            context.unbindService(serviceConnectionC2441z);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4975b(Context context, String str, Intent intent, ServiceConnectionC2441z serviceConnectionC2441z, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C2687b.m5212a(context).f4968a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (executor == null) {
            executor = null;
        }
        return (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnectionC2441z, 4225) : context.bindService(intent, 4225, executor, serviceConnectionC2441z);
    }
}
