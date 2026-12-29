package p185q;

import p003A2.C0020c;
import p010C.C0051g;
import p035H.C0701Y0;
import p035H.C0744r0;
import p035H.InterfaceC0717e0;
import p043I3.C0888p;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.C2861g0;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2727r extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f9275m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f9276n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2861g0 f9277o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0717e0 f9278p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2727r(C2861g0 c2861g0, InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9277o = c2861g0;
        this.f9278p = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2727r) mo584k((C0744r0) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2727r c2727r = new C2727r(this.f9277o, this.f9278p, interfaceC2542c);
        c2727r.f9276n = obj;
        return c2727r;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f9275m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0744r0 c0744r0 = (C0744r0) this.f9276n;
            C2861g0 c2861g0 = this.f9277o;
            C0020c c0020c = new C0020c(new C0701Y0(new C0051g(19, c2861g0), null));
            C0888p c0888p = new C0888p(c0744r0, c2861g0, this.f9278p);
            this.f9275m = 1;
            Object objMo27q = c0020c.mo27q(c0888p, this);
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
