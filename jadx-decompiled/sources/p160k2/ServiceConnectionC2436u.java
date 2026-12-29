package p160k2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC1859a;

/* JADX INFO: renamed from: k2.u */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2436u implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final int f8442a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1859a f8443b;

    public ServiceConnectionC2436u(AbstractC1859a abstractC1859a, int i4) {
        this.f8443b = abstractC1859a;
        this.f8442a = i4;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i4;
        int i5;
        AbstractC1859a abstractC1859a = this.f8443b;
        if (iBinder == null) {
            synchronized (abstractC1859a.f6478f) {
                i4 = abstractC1859a.f6485m;
            }
            if (i4 == 3) {
                abstractC1859a.f6492t = true;
                i5 = 5;
            } else {
                i5 = 4;
            }
            HandlerC2434s handlerC2434s = abstractC1859a.f6477e;
            handlerC2434s.sendMessage(handlerC2434s.obtainMessage(i5, abstractC1859a.f6494v.get(), 16));
            return;
        }
        synchronized (abstractC1859a.f6479g) {
            try {
                AbstractC1859a abstractC1859a2 = this.f8443b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC1859a2.f6480h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof C2432q)) ? new C2432q(iBinder) : (C2432q) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC1859a abstractC1859a3 = this.f8443b;
        int i6 = this.f8442a;
        C2438w c2438w = new C2438w(abstractC1859a3, 0);
        HandlerC2434s handlerC2434s2 = abstractC1859a3.f6477e;
        handlerC2434s2.sendMessage(handlerC2434s2.obtainMessage(7, i6, -1, c2438w));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC1859a abstractC1859a;
        synchronized (this.f8443b.f6479g) {
            abstractC1859a = this.f8443b;
            abstractC1859a.f6480h = null;
        }
        int i4 = this.f8442a;
        HandlerC2434s handlerC2434s = abstractC1859a.f6477e;
        handlerC2434s.sendMessage(handlerC2434s.obtainMessage(6, i4, 1));
    }
}
