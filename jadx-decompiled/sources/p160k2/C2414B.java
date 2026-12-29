package p160k2;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import p174n2.C2576a;
import p197s2.HandlerC3065d;

/* JADX INFO: renamed from: k2.B */
/* JADX INFO: loaded from: classes.dex */
public final class C2414B {

    /* JADX INFO: renamed from: g */
    public static final Object f8362g = new Object();

    /* JADX INFO: renamed from: h */
    public static C2414B f8363h;

    /* JADX INFO: renamed from: i */
    public static HandlerThread f8364i;

    /* JADX INFO: renamed from: a */
    public final HashMap f8365a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Context f8366b;

    /* JADX INFO: renamed from: c */
    public volatile HandlerC3065d f8367c;

    /* JADX INFO: renamed from: d */
    public final C2576a f8368d;

    /* JADX INFO: renamed from: e */
    public final long f8369e;

    /* JADX INFO: renamed from: f */
    public final long f8370f;

    public C2414B(Context context, Looper looper) {
        C2413A c2413a = new C2413A(this);
        this.f8366b = context.getApplicationContext();
        HandlerC3065d handlerC3065d = new HandlerC3065d(looper, c2413a);
        Looper.getMainLooper();
        this.f8367c = handlerC3065d;
        if (C2576a.f8846b == null) {
            synchronized (C2576a.f8845a) {
                try {
                    if (C2576a.f8846b == null) {
                        C2576a c2576a = new C2576a();
                        new ConcurrentHashMap();
                        C2576a.f8846b = c2576a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C2576a c2576a2 = C2576a.f8846b;
        AbstractC2433r.m4773b(c2576a2);
        this.f8368d = c2576a2;
        this.f8369e = 5000L;
        this.f8370f = 300000L;
    }

    /* JADX INFO: renamed from: a */
    public final void m4758a(String str, ServiceConnection serviceConnection, boolean z4) {
        C2440y c2440y = new C2440y(str, z4);
        AbstractC2433r.m4774c(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f8365a) {
            try {
                ServiceConnectionC2441z serviceConnectionC2441z = (ServiceConnectionC2441z) this.f8365a.get(c2440y);
                if (serviceConnectionC2441z == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(c2440y.toString()));
                }
                if (!serviceConnectionC2441z.f8455a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(c2440y.toString()));
                }
                serviceConnectionC2441z.f8455a.remove(serviceConnection);
                if (serviceConnectionC2441z.f8455a.isEmpty()) {
                    this.f8367c.sendMessageDelayed(this.f8367c.obtainMessage(0, c2440y), this.f8369e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4759b(C2440y c2440y, ServiceConnectionC2436u serviceConnectionC2436u, String str) {
        boolean z4;
        synchronized (this.f8365a) {
            try {
                ServiceConnectionC2441z serviceConnectionC2441z = (ServiceConnectionC2441z) this.f8365a.get(c2440y);
                if (serviceConnectionC2441z == null) {
                    serviceConnectionC2441z = new ServiceConnectionC2441z(this, c2440y);
                    serviceConnectionC2441z.f8455a.put(serviceConnectionC2436u, serviceConnectionC2436u);
                    serviceConnectionC2441z.m4777a(str, null);
                    this.f8365a.put(c2440y, serviceConnectionC2441z);
                } else {
                    this.f8367c.removeMessages(0, c2440y);
                    if (serviceConnectionC2441z.f8455a.containsKey(serviceConnectionC2436u)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(c2440y.toString()));
                    }
                    serviceConnectionC2441z.f8455a.put(serviceConnectionC2436u, serviceConnectionC2436u);
                    int i4 = serviceConnectionC2441z.f8456b;
                    if (i4 == 1) {
                        serviceConnectionC2436u.onServiceConnected(serviceConnectionC2441z.f8460f, serviceConnectionC2441z.f8458d);
                    } else if (i4 == 2) {
                        serviceConnectionC2441z.m4777a(str, null);
                    }
                }
                z4 = serviceConnectionC2441z.f8457c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }
}
