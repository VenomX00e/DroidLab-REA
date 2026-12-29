package p150i1;

import p023E2.C0417j;
import p029F3.C0602m;
import p029F3.InterfaceC0620v;
import p032G1.C0630a;
import p043I3.AbstractC0860G;
import p043I3.InterfaceC0879g;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2220x extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7654m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2173L f7655n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2220x(C2173L c2173l, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7655n = c2173l;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2220x) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2220x(this.f7655n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f7654m;
        C2246m c2246m = C2246m.f7694a;
        C2173L c2173l = this.f7655n;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0417j c0417j = c2173l.f7506q;
            this.f7654m = 1;
            Object objM1189e0 = ((C0602m) c0417j.f2045k).m1189e0(this);
            if (objM1189e0 != enumC2577a) {
                objM1189e0 = c2246m;
            }
            if (objM1189e0 != enumC2577a) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        InterfaceC0879g interfaceC0879gM1662d = AbstractC0860G.m1662d(c2173l.m4382f().f7580c, -1);
        C0630a c0630a = new C0630a(2, c2173l);
        this.f7654m = 2;
        return interfaceC0879gM1662d.mo27q(c0630a, this) == enumC2577a ? enumC2577a : c2246m;
    }
}
