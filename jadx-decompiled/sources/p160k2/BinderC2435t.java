package p160k2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC1859a;
import com.google.android.gms.internal.play_billing.AbstractBinderC1933e;
import p193r2.C3003d;
import p202t2.AbstractC3157a;

/* JADX INFO: renamed from: k2.t */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2435t extends AbstractBinderC1933e {

    /* JADX INFO: renamed from: b */
    public AbstractC1859a f8440b;

    /* JADX INFO: renamed from: c */
    public final int f8441c;

    public BinderC2435t(AbstractC1859a abstractC1859a, int i4) {
        super(2, "com.google.android.gms.common.internal.IGmsCallbacks");
        this.f8440b = abstractC1859a;
        this.f8441c = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC1933e
    /* JADX INFO: renamed from: f */
    public final boolean mo3964f(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            int i5 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) AbstractC3157a.m5797a(parcel, Bundle.CREATOR);
            AbstractC3157a.m5798b(parcel);
            AbstractC2433r.m4774c(this.f8440b, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC1859a abstractC1859a = this.f8440b;
            int i6 = this.f8441c;
            abstractC1859a.getClass();
            C2437v c2437v = new C2437v(abstractC1859a, i5, strongBinder, bundle);
            HandlerC2434s handlerC2434s = abstractC1859a.f6477e;
            handlerC2434s.sendMessage(handlerC2434s.obtainMessage(1, i6, -1, c2437v));
            this.f8440b = null;
        } else if (i4 == 2) {
            parcel.readInt();
            AbstractC3157a.m5798b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i4 != 3) {
                return false;
            }
            int i7 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            C2439x c2439x = (C2439x) AbstractC3157a.m5797a(parcel, C2439x.CREATOR);
            AbstractC3157a.m5798b(parcel);
            AbstractC1859a abstractC1859a2 = this.f8440b;
            AbstractC2433r.m4774c(abstractC1859a2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            AbstractC2433r.m4773b(c2439x);
            abstractC1859a2.f6493u = c2439x;
            if (abstractC1859a2 instanceof C3003d) {
                C2418c c2418c = c2439x.f8450l;
                C2422g c2422gM4761b = C2422g.m4761b();
                C2423h c2423h = c2418c == null ? null : c2418c.f8373i;
                synchronized (c2422gM4761b) {
                    try {
                        if (c2423h == null) {
                            c2423h = C2422g.f8405c;
                        } else {
                            C2423h c2423h2 = (C2423h) c2422gM4761b.f8406a;
                            if (c2423h2 == null || c2423h2.f8407i < c2423h.f8407i) {
                            }
                        }
                        c2422gM4761b.f8406a = c2423h;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = c2439x.f8447i;
            AbstractC2433r.m4774c(this.f8440b, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC1859a abstractC1859a3 = this.f8440b;
            int i8 = this.f8441c;
            abstractC1859a3.getClass();
            C2437v c2437v2 = new C2437v(abstractC1859a3, i7, strongBinder2, bundle2);
            HandlerC2434s handlerC2434s2 = abstractC1859a3.f6477e;
            handlerC2434s2.sendMessage(handlerC2434s2.obtainMessage(1, i8, -1, c2437v2));
            this.f8440b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
