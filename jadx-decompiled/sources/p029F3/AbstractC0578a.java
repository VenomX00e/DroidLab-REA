package p029F3;

import p002A1.C0017c;
import p053K3.AbstractC0981a;
import p152i3.C2242i;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2664a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0578a extends C0587e0 implements InterfaceC2542c, InterfaceC0620v {

    /* JADX INFO: renamed from: k */
    public final InterfaceC2547h f2541k;

    public AbstractC0578a(InterfaceC2547h interfaceC2547h, boolean z4) {
        super(z4);
        m1146N((InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j));
        this.f2541k = interfaceC2547h.mo1162o(this);
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: C */
    public final String mo1121C() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: M */
    public final void mo1122M(C0017c c0017c) {
        AbstractC0624y.m1211n(c0017c, this.f2541k);
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: W */
    public final void mo1123W(Object obj) {
        if (!(obj instanceof C0606o)) {
            mo1125f0(obj);
        } else {
            C0606o c0606o = (C0606o) obj;
            mo1124e0(c0606o.f2578a, C0606o.f2577b.get(c0606o) != 0);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void mo1124e0(Throwable th, boolean z4) {
    }

    /* JADX INFO: renamed from: f0 */
    public void mo1125f0(Object obj) {
    }

    /* JADX INFO: renamed from: g0 */
    public final void m1126g0(EnumC0622w enumC0622w, AbstractC0578a abstractC0578a, InterfaceC3206e interfaceC3206e) {
        Object objMo63f;
        int iOrdinal = enumC0622w.ordinal();
        C2246m c2246m = C2246m.f7694a;
        if (iOrdinal == 0) {
            try {
                AbstractC0981a.m1787h(c2246m, AbstractC2350m.m4589r(AbstractC2350m.m4580i(abstractC0578a, this, interfaceC3206e)));
                return;
            } catch (Throwable th) {
                resumeWith(AbstractC3457a.m6062s(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                AbstractC3284h.m5898e(interfaceC3206e, "<this>");
                AbstractC2350m.m4589r(AbstractC2350m.m4580i(abstractC0578a, this, interfaceC3206e)).resumeWith(c2246m);
                return;
            }
            if (iOrdinal != 3) {
                throw new C0017c();
            }
            try {
                InterfaceC2547h interfaceC2547h = this.f2541k;
                Object objM1791l = AbstractC0981a.m1791l(interfaceC2547h, null);
                try {
                    if (interfaceC3206e instanceof AbstractC2664a) {
                        AbstractC3298v.m5910d(2, interfaceC3206e);
                        objMo63f = interfaceC3206e.mo63f(abstractC0578a, this);
                    } else {
                        objMo63f = AbstractC2350m.m4570H(interfaceC3206e, abstractC0578a, this);
                    }
                    AbstractC0981a.m1786g(interfaceC2547h, objM1791l);
                    if (objMo63f != EnumC2577a.f8847i) {
                        resumeWith(objMo63f);
                    }
                } catch (Throwable th2) {
                    AbstractC0981a.m1786g(interfaceC2547h, objM1791l);
                    throw th2;
                }
            } catch (Throwable th3) {
                resumeWith(AbstractC3457a.m6062s(th3));
            }
        }
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return this.f2541k;
    }

    @Override // p029F3.InterfaceC0620v
    /* JADX INFO: renamed from: h */
    public final InterfaceC2547h mo1127h() {
        return this.f2541k;
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        Throwable thM4403a = C2242i.m4403a(obj);
        if (thM4403a != null) {
            obj = new C0606o(thM4403a, false);
        }
        Object objM1151S = m1151S(obj);
        if (objM1151S == AbstractC0624y.f2604e) {
            return;
        }
        mo1085y(objM1151S);
    }
}
