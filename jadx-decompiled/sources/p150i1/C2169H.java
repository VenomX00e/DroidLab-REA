package p150i1;

import java.util.concurrent.atomic.AtomicInteger;
import p023E2.C0417j;
import p029F3.AbstractC0624y;
import p029F3.C0602m;
import p029F3.InterfaceC0620v;
import p038H3.C0770c;
import p038H3.C0775h;
import p038H3.C0776i;
import p038H3.C0780m;
import p106Y2.C1496k;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.H */
/* JADX INFO: loaded from: classes.dex */
public final class C2169H extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7480m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f7481n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2173L f7482o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ AbstractC2672i f7483p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2169H(C2173L c2173l, InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7482o = c2173l;
        this.f7483p = (AbstractC2672i) interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2169H) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2169H c2169h = new C2169H(this.f7482o, this.f7483p, interfaceC2542c);
        c2169h.f7481n = obj;
        return c2169h;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f7480m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        AbstractC3457a.m6026U(obj);
        InterfaceC0620v interfaceC0620v = (InterfaceC0620v) this.f7481n;
        C0602m c0602mM1198a = AbstractC0624y.m1198a();
        C2173L c2173l = this.f7482o;
        C2184X c2184x = new C2184X(this.f7483p, c0602mM1198a, c2173l.f7505p.m2700t(), interfaceC0620v.mo1127h());
        C0417j c0417j = c2173l.f7509t;
        Object objMo1552q = ((C0770c) c0417j.f2045k).mo1552q(c2184x);
        if (objMo1552q instanceof C0775h) {
            C0775h c0775h = (C0775h) objMo1552q;
            if (c0775h == null) {
                c0775h = null;
            }
            Throwable th = c0775h != null ? c0775h.f3159a : null;
            if (th == null) {
                throw new C0780m("Channel was closed normally");
            }
            throw th;
        }
        if (objMo1552q instanceof C0776i) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) ((C1496k) c0417j.f2046l).f5212j).getAndIncrement() == 0) {
            AbstractC0624y.m1215r((InterfaceC0620v) c0417j.f2043i, null, new C2188a0(c0417j, null), 3);
        }
        this.f7480m = 1;
        Object objM1189e0 = c0602mM1198a.m1189e0(this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        return objM1189e0 == enumC2577a ? enumC2577a : objM1189e0;
    }
}
