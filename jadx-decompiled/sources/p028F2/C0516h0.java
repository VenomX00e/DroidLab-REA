package p028F2;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p080R0.AbstractC1312d;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0516h0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f2386m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Context f2387n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC0717e0 f2388o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0516h0(boolean z4, Context context, InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2386m = z4;
        this.f2387n = context;
        this.f2388o = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0516h0 c0516h0 = (C0516h0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0516h0.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0516h0(this.f2386m, this.f2387n, this.f2388o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4;
        AbstractC3457a.m6026U(obj);
        if (!this.f2386m) {
            SharedPreferences sharedPreferences = AbstractC1312d.f4762d;
            if (sharedPreferences == null) {
                AbstractC3284h.m5903j("mainSp");
                throw null;
            }
            if (sharedPreferences.getBoolean("feature_config_standby_close_at_target_charge", false)) {
                int i5 = ((C0507d) this.f2388o.getValue()).f2353a;
                try {
                    SharedPreferences sharedPreferences2 = AbstractC1312d.f4762d;
                    if (sharedPreferences2 == null) {
                        AbstractC3284h.m5903j("mainSp");
                        throw null;
                    }
                    i4 = (int) sharedPreferences2.getFloat("feature_config_standby_target_charge_level", 100.0f);
                    if (i5 >= i4) {
                        Context context = this.f2387n;
                        Activity activity = context instanceof Activity ? (Activity) context : null;
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                } catch (Exception unused) {
                    SharedPreferences sharedPreferences3 = AbstractC1312d.f4762d;
                    if (sharedPreferences3 == null) {
                        AbstractC3284h.m5903j("mainSp");
                        throw null;
                    }
                    i4 = sharedPreferences3.getInt("feature_config_standby_target_charge_level", 100);
                }
            }
        }
        return C2246m.f7694a;
    }
}
