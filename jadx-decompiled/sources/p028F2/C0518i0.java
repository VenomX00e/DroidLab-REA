package p028F2;

import android.content.SharedPreferences;
import p029F3.InterfaceC0620v;
import p080R0.AbstractC1312d;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p222y.C3359d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0518i0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3359d f2395m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0518i0(C3359d c3359d, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2395m = c3359d;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0518i0 c0518i0 = (C0518i0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0518i0.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0518i0(this.f2395m, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        int iM5938g = this.f2395m.m5938g();
        SharedPreferences sharedPreferences = AbstractC1312d.f4761c;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("last_face", iM5938g).apply();
            return C2246m.f7694a;
        }
        AbstractC3284h.m5903j("sp");
        throw null;
    }
}
