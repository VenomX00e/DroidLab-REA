package p160k2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC1859a;
import p146h2.C2142a;
import p151i2.InterfaceC2229g;
import p151i2.InterfaceC2230h;

/* JADX INFO: renamed from: k2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2437v extends AbstractC2430o {

    /* JADX INFO: renamed from: g */
    public final IBinder f8444g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC1859a f8445h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2437v(AbstractC1859a abstractC1859a, int i4, IBinder iBinder, Bundle bundle) {
        super(abstractC1859a, i4, bundle);
        this.f8445h = abstractC1859a;
        this.f8444g = iBinder;
    }

    @Override // p160k2.AbstractC2430o
    /* JADX INFO: renamed from: a */
    public final void mo4768a(C2142a c2142a) {
        C2422g c2422g = this.f8445h.f6487o;
        if (c2422g != null) {
            ((InterfaceC2230h) c2422g.f8406a).mo4402c(c2142a);
        }
        System.currentTimeMillis();
    }

    @Override // p160k2.AbstractC2430o
    /* JADX INFO: renamed from: b */
    public final boolean mo4769b() {
        IBinder iBinder = this.f8444g;
        try {
            AbstractC2433r.m4773b(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC1859a abstractC1859a = this.f8445h;
            if (!abstractC1859a.mo3799p().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + abstractC1859a.mo3799p() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceMo3795l = abstractC1859a.mo3795l(iBinder);
            if (iInterfaceMo3795l == null || !(AbstractC1859a.m3784s(abstractC1859a, 2, 4, iInterfaceMo3795l) || AbstractC1859a.m3784s(abstractC1859a, 3, 4, iInterfaceMo3795l))) {
                return false;
            }
            abstractC1859a.f6491s = null;
            C2422g c2422g = abstractC1859a.f6486n;
            if (c2422g == null) {
                return true;
            }
            ((InterfaceC2229g) c2422g.f8406a).mo4401b();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
