package p160k2;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: renamed from: k2.A */
/* JADX INFO: loaded from: classes.dex */
public final class C2413A implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2414B f8361a;

    public /* synthetic */ C2413A(C2414B c2414b) {
        this.f8361a = c2414b;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i4 = message.what;
        if (i4 == 0) {
            synchronized (this.f8361a.f8365a) {
                try {
                    C2440y c2440y = (C2440y) message.obj;
                    ServiceConnectionC2441z serviceConnectionC2441z = (ServiceConnectionC2441z) this.f8361a.f8365a.get(c2440y);
                    if (serviceConnectionC2441z != null && serviceConnectionC2441z.f8455a.isEmpty()) {
                        if (serviceConnectionC2441z.f8457c) {
                            serviceConnectionC2441z.f8461g.f8367c.removeMessages(1, serviceConnectionC2441z.f8459e);
                            C2414B c2414b = serviceConnectionC2441z.f8461g;
                            c2414b.f8368d.m4974a(c2414b.f8366b, serviceConnectionC2441z);
                            serviceConnectionC2441z.f8457c = false;
                            serviceConnectionC2441z.f8456b = 2;
                        }
                        this.f8361a.f8365a.remove(c2440y);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i4 != 1) {
            return false;
        }
        synchronized (this.f8361a.f8365a) {
            try {
                C2440y c2440y2 = (C2440y) message.obj;
                ServiceConnectionC2441z serviceConnectionC2441z2 = (ServiceConnectionC2441z) this.f8361a.f8365a.get(c2440y2);
                if (serviceConnectionC2441z2 != null && serviceConnectionC2441z2.f8456b == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(c2440y2)), new Exception());
                    ComponentName componentName = serviceConnectionC2441z2.f8460f;
                    if (componentName == null) {
                        c2440y2.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = c2440y2.f8453b;
                        AbstractC2433r.m4773b(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    serviceConnectionC2441z2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
