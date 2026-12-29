package p199t;

import p011C0.C0058e;
import p018D2.C0200K2;
import p035H.C0654A0;
import p107Z.C1506c;
import p152i3.C2246m;
import p158k0.C2394m;
import p158k0.C2401t;
import p158k0.EnumC2389h;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2671h;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.C3292p;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.x */
/* JADX INFO: loaded from: classes.dex */
public final class C3140x extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public C3292p f10787k;

    /* JADX INFO: renamed from: l */
    public int f10788l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f10789m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC3204c f10790n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0200K2 f10791o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC3202a f10792p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC3202a f10793q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3140x(InterfaceC3204c interfaceC3204c, C0200K2 c0200k2, InterfaceC3202a interfaceC3202a, InterfaceC3202a interfaceC3202a2, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f10790n = interfaceC3204c;
        this.f10791o = c0200k2;
        this.f10792p = interfaceC3202a;
        this.f10793q = interfaceC3202a2;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3140x) mo584k((C2401t) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3140x c3140x = new C3140x(this.f10790n, this.f10791o, this.f10792p, this.f10793q, interfaceC2542c);
        c3140x.f10789m = obj;
        return c3140x;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
    
        if (r12 == r4) goto L24;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        C2401t c2401t;
        C3292p c3292p;
        C3140x c3140x;
        C2401t c2401t2;
        C2394m c2394m;
        int i4 = this.f10788l;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            c2401t = (C2401t) this.f10789m;
            this.f10789m = c2401t;
            this.f10788l = 1;
            obj = AbstractC3141x0.m5770a(c2401t, (2 & 1) != 0, EnumC2389h.f8301j, this);
            if (obj == enumC2577a) {
            }
            return enumC2577a;
        }
        if (i4 == 1) {
            c2401t = (C2401t) this.f10789m;
            AbstractC3457a.m6026U(obj);
        } else {
            if (i4 == 2) {
                c3292p = this.f10787k;
                c2401t2 = (C2401t) this.f10789m;
                AbstractC3457a.m6026U(obj);
                c3140x = this;
                c2394m = (C2394m) obj;
                if (c2394m != null) {
                    c3140x.f10790n.mo64h(new C1506c(c2394m.f8309c));
                    Float f = new Float(c3292p.f11161i);
                    C0200K2 c0200k2 = c3140x.f10791o;
                    c0200k2.mo63f(c2394m, f);
                    long j4 = c2394m.f8307a;
                    C0058e c0058e = new C0058e(26, c0200k2);
                    c3140x.f10789m = null;
                    c3140x.f10787k = null;
                    c3140x.f10788l = 3;
                    obj = AbstractC3144z.m5779c(c2401t2, j4, c0058e, this);
                }
                return C2246m.f7694a;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            c3140x = this;
        }
        if (((Boolean) obj).booleanValue()) {
            c3140x.f10792p.mo135a();
        } else {
            c3140x.f10793q.mo135a();
        }
        return C2246m.f7694a;
        C2401t c2401t3 = c2401t;
        C2394m c2394m2 = (C2394m) obj;
        c3292p = new C3292p();
        long j5 = c2394m2.f8307a;
        int i5 = c2394m2.f8315i;
        C0654A0 c0654a0 = new C0654A0(11, c3292p);
        this.f10789m = c2401t3;
        this.f10787k = c3292p;
        this.f10788l = 2;
        c3140x = this;
        obj = AbstractC3144z.m5777a(c2401t3, j5, i5, c0654a0, c3140x);
        if (obj != enumC2577a) {
            c2401t2 = c2401t3;
            c2394m = (C2394m) obj;
            if (c2394m != null) {
                c3140x.f10790n.mo64h(new C1506c(c2394m.f8309c));
                Float f4 = new Float(c3292p.f11161i);
                C0200K2 c0200k3 = c3140x.f10791o;
                c0200k3.mo63f(c2394m, f4);
                long j6 = c2394m.f8307a;
                C0058e c0058e2 = new C0058e(26, c0200k3);
                c3140x.f10789m = null;
                c3140x.f10787k = null;
                c3140x.f10788l = 3;
                obj = AbstractC3144z.m5779c(c2401t2, j6, c0058e2, this);
            }
            return C2246m.f7694a;
        }
        return enumC2577a;
    }
}
