package p199t;

import p107Z.C1506c;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.AbstractC2854d;
import p191r0.C2909J;
import p211v3.InterfaceC3206e;
import p216w3.C3292p;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.W */
/* JADX INFO: loaded from: classes.dex */
public final class C3090W extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10592m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10593n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3121n0 f10594o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f10595p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C3292p f10596q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3090W(C3121n0 c3121n0, long j4, C3292p c3292p, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10594o = c3121n0;
        this.f10595p = j4;
        this.f10596q = c3292p;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3090W) mo584k((C3115k0) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3090W c3090w = new C3090W(this.f10594o, this.f10595p, this.f10596q, interfaceC2542c);
        c3090w.f10593n = obj;
        return c3090w;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10592m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3115k0 c3115k0 = (C3115k0) this.f10593n;
            C3121n0 c3121n0 = this.f10594o;
            c3121n0.getClass();
            float fM2722d = C1506c.m2722d(this.f10595p);
            C2909J c2909j = new C2909J(this.f10596q, c3121n0, c3115k0, 2);
            this.f10592m = 1;
            Object objM5477d = AbstractC2854d.m5477d(fM2722d, null, c2909j, this, 12);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5477d == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return C2246m.f7694a;
    }
}
