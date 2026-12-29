package p032G1;

import p029F3.InterfaceC0620v;
import p043I3.InterfaceC0879g;
import p108Z0.InterfaceC1510a;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: G1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0631b extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2622m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC0879g f2623n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC1510a f2624o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0631b(InterfaceC0879g interfaceC0879g, InterfaceC1510a interfaceC1510a, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2623n = interfaceC0879g;
        this.f2624o = interfaceC1510a;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0631b) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0631b(this.f2623n, this.f2624o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f2622m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0630a c0630a = new C0630a(0, this.f2624o);
            this.f2622m = 1;
            Object objMo27q = this.f2623n.mo27q(c0630a, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo27q == enumC2577a) {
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
