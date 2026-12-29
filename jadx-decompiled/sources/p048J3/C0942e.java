package p048J3;

import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.EnumC0622w;
import p029F3.InterfaceC0620v;
import p038H3.AbstractC0777j;
import p038H3.C0770c;
import p038H3.C0784q;
import p038H3.EnumC0768a;
import p043I3.AbstractC0860G;
import p043I3.InterfaceC0880h;
import p061M3.C1090e;
import p152i3.C2246m;
import p171m3.C2543d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: J3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0942e extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3661m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3662n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC0880h f3663o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ AbstractC0944g f3664p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0942e(InterfaceC0880h interfaceC0880h, AbstractC0944g abstractC0944g, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3663o = interfaceC0880h;
        this.f3664p = abstractC0944g;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0942e) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0942e c0942e = new C0942e(this.f3663o, this.f3664p, interfaceC2542c);
        c0942e.f3662n = obj;
        return c0942e;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f3661m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        InterfaceC0620v interfaceC0620v = (InterfaceC0620v) this.f3662n;
        AbstractC0944g abstractC0944g = this.f3664p;
        InterfaceC2547h interfaceC2547h = abstractC0944g.f3668i;
        int i5 = abstractC0944g.f3669j;
        if (i5 == -3) {
            i5 = -2;
        }
        EnumC0768a enumC0768a = abstractC0944g.f3670k;
        InterfaceC3206e c0943f = new C0943f(abstractC0944g, null);
        C0770c c0770cM1561a = AbstractC0777j.m1561a(i5, 4, enumC0768a);
        InterfaceC2547h interfaceC2547hM1206i = AbstractC0624y.m1206i(interfaceC0620v.mo1127h(), interfaceC2547h, true);
        C1090e c1090e = AbstractC0557E.f2515a;
        if (interfaceC2547hM1206i != c1090e && interfaceC2547hM1206i.mo1163s(C2543d.f8780i) == null) {
            interfaceC2547hM1206i = interfaceC2547hM1206i.mo1162o(c1090e);
        }
        C0784q c0784q = new C0784q(interfaceC2547hM1206i, c0770cM1561a);
        c0784q.m1126g0(EnumC0622w.f2597k, c0784q, c0943f);
        this.f3661m = 1;
        Object objM1664f = AbstractC0860G.m1664f(this.f3663o, c0784q, true, this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (objM1664f != enumC2577a) {
            objM1664f = c2246m;
        }
        return objM1664f == enumC2577a ? enumC2577a : c2246m;
    }
}
