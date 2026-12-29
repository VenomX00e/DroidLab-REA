package p164l1;

import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: l1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2525h extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f8739m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f8740n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC2672i f8741o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2525h(InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f8741o = (AbstractC2672i) interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2525h) mo584k((C2519b) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2525h c2525h = new C2525h(this.f8741o, interfaceC2542c);
        c2525h.f8740n = obj;
        return c2525h;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f8739m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C2519b c2519b = (C2519b) this.f8740n;
            AbstractC3457a.m6026U(obj);
            return c2519b;
        }
        AbstractC3457a.m6026U(obj);
        C2519b c2519b2 = new C2519b(AbstractC2360w.m4619r(((C2519b) this.f8740n).m4926a()), false);
        this.f8740n = c2519b2;
        this.f8739m = 1;
        Object objMo63f = this.f8741o.mo63f(c2519b2, this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        return objMo63f == enumC2577a ? enumC2577a : c2519b2;
    }
}
