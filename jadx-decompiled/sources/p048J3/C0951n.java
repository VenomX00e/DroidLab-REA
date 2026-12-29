package p048J3;

import p029F3.InterfaceC0620v;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: J3.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0951n extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3689m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3690n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0952o f3691o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0880h f3692p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0951n(C0952o c0952o, InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3691o = c0952o;
        this.f3692p = interfaceC0880h;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0951n) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0951n c0951n = new C0951n(this.f3691o, this.f3692p, interfaceC2542c);
        c0951n.f3690n = obj;
        return c0951n;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3689m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC0620v interfaceC0620v = (InterfaceC0620v) this.f3690n;
            C3295s c3295s = new C3295s();
            C0952o c0952o = this.f3691o;
            InterfaceC0879g interfaceC0879g = c0952o.f3674l;
            C0950m c0950m = new C0950m(c3295s, interfaceC0620v, c0952o, this.f3692p, 0);
            this.f3689m = 1;
            Object objMo27q = interfaceC0879g.mo27q(c0950m, this);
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
