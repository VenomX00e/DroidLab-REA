package p160k2;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p174n2.C2576a;

/* JADX INFO: renamed from: k2.z */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2441z implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final HashMap f8455a = new HashMap();

    /* JADX INFO: renamed from: b */
    public int f8456b = 2;

    /* JADX INFO: renamed from: c */
    public boolean f8457c;

    /* JADX INFO: renamed from: d */
    public IBinder f8458d;

    /* JADX INFO: renamed from: e */
    public final C2440y f8459e;

    /* JADX INFO: renamed from: f */
    public ComponentName f8460f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2414B f8461g;

    public ServiceConnectionC2441z(C2414B c2414b, C2440y c2440y) {
        this.f8461g = c2414b;
        this.f8459e = c2440y;
    }

    /* JADX INFO: renamed from: a */
    public final void m4777a(String str, Executor executor) throws Throwable {
        this.f8456b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            C2414B c2414b = this.f8461g;
            C2576a c2576a = c2414b.f8368d;
            Context context = c2414b.f8366b;
            try {
                boolean zM4975b = c2576a.m4975b(context, str, this.f8459e.m4776a(context), this, executor);
                this.f8457c = zM4975b;
                if (zM4975b) {
                    this.f8461g.f8367c.sendMessageDelayed(this.f8461g.f8367c.obtainMessage(1, this.f8459e), this.f8461g.f8370f);
                } else {
                    this.f8456b = 2;
                    try {
                        C2414B c2414b2 = this.f8461g;
                        c2414b2.f8368d.m4974a(c2414b2.f8366b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                StrictMode.setVmPolicy(vmPolicy);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                StrictMode.setVmPolicy(vmPolicy);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f8461g.f8365a) {
            try {
                this.f8461g.f8367c.removeMessages(1, this.f8459e);
                this.f8458d = iBinder;
                this.f8460f = componentName;
                Iterator it = this.f8455a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f8456b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f8461g.f8365a) {
            try {
                this.f8461g.f8367c.removeMessages(1, this.f8459e);
                this.f8458d = null;
                this.f8460f = componentName;
                Iterator it = this.f8455a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f8456b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
