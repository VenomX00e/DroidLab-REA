package p199t;

import p029F3.AbstractC0624y;
import p031G0.C0629b;
import p035H.C0721g;
import p058M0.C1062m;
import p152i3.C2246m;
import p158k0.C2403v;
import p163l0.C2516c;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.C */
/* JADX INFO: loaded from: classes.dex */
public final class C3071C extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10536m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10537n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3107g0 f10538o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3071C(C3107g0 c3107g0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10538o = c3107g0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3071C) mo584k((C2403v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3071C c3071c = new C3071C(this.f10538o, interfaceC2542c);
        c3071c.f10537n = obj;
        return c3071c;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10536m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2403v c2403v = (C2403v) this.f10537n;
            C2516c c2516c = new C2516c();
            C3107g0 c3107g0 = this.f10538o;
            C3067A c3067a = new C3067A(c3107g0, c2403v, new C0629b(c3107g0, 1, c2516c), new C0721g(c2516c, 23, c3107g0), new C3069B(c3107g0, 0), new C3069B(c3107g0, 1), new C1062m(c2516c, 3, c3107g0), null);
            this.f10536m = 1;
            Object objM1203f = AbstractC0624y.m1203f(c3067a, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1203f == enumC2577a) {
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
