package p043I3;

import p035H.C0744r0;
import p035H.InterfaceC0717e0;
import p048J3.AbstractC0940c;
import p048J3.C0963z;
import p053K3.AbstractC0981a;
import p137f3.AbstractC2096K;
import p137f3.C2095J;
import p137f3.C2115p;
import p152i3.C2246m;
import p159k1.C2412i;
import p164l1.C2519b;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.C2861g0;
import p211v3.InterfaceC3206e;
import p216w3.C3291o;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0888p implements InterfaceC0880h {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3468i = 3;

    /* JADX INFO: renamed from: j */
    public final Object f3469j;

    /* JADX INFO: renamed from: k */
    public final Object f3470k;

    /* JADX INFO: renamed from: l */
    public final Object f3471l;

    public C0888p(C0744r0 c0744r0, C2861g0 c2861g0, InterfaceC0717e0 interfaceC0717e0) {
        this.f3469j = c0744r0;
        this.f3470k = c2861g0;
        this.f3471l = interfaceC0717e0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Type inference failed for: r9v6, types: [o3.i, v3.e] */
    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        C0887o c0887o;
        C0888p c0888p;
        C2115p c2115p;
        switch (this.f3468i) {
            case 0:
                if (interfaceC2542c instanceof C0887o) {
                    c0887o = (C0887o) interfaceC2542c;
                    int i4 = c0887o.f3467p;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0887o.f3467p = i4 - Integer.MIN_VALUE;
                    } else {
                        c0887o = new C0887o(this, interfaceC2542c);
                    }
                } else {
                    c0887o = new C0887o(this, interfaceC2542c);
                }
                Object objMo63f = c0887o.f3465n;
                int i5 = c0887o.f3467p;
                C2246m c2246m = C2246m.f7694a;
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            obj = c0887o.f3464m;
                            c0888p = c0887o.f3463l;
                            AbstractC3457a.m6026U(objMo63f);
                        } else if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    AbstractC3457a.m6026U(objMo63f);
                    return c2246m;
                }
                AbstractC3457a.m6026U(objMo63f);
                if (((C3291o) this.f3469j).f11160i) {
                    InterfaceC0880h interfaceC0880h = (InterfaceC0880h) this.f3470k;
                    c0887o.f3467p = 1;
                    if (interfaceC0880h.mo1227i(obj, c0887o) != enumC2577a) {
                        return c2246m;
                    }
                } else {
                    ?? r9 = (AbstractC2672i) this.f3471l;
                    c0887o.f3463l = this;
                    c0887o.f3464m = obj;
                    c0887o.f3467p = 2;
                    objMo63f = r9.mo63f(obj, c0887o);
                    if (objMo63f != enumC2577a) {
                        c0888p = this;
                    }
                }
                return enumC2577a;
                if (((Boolean) objMo63f).booleanValue()) {
                    return c2246m;
                }
                ((C3291o) c0888p.f3469j).f11160i = true;
                InterfaceC0880h interfaceC0880h2 = (InterfaceC0880h) c0888p.f3470k;
                c0887o.f3463l = null;
                c0887o.f3464m = null;
                c0887o.f3467p = 3;
                if (interfaceC0880h2.mo1227i(obj, c0887o) != enumC2577a) {
                    return c2246m;
                }
                return enumC2577a;
            case 1:
                Object objM1760b = AbstractC0940c.m1760b((InterfaceC2547h) this.f3469j, obj, this.f3470k, (C0963z) this.f3471l, interfaceC2542c);
                return objM1760b == EnumC2577a.f8847i ? objM1760b : C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (interfaceC2542c instanceof C2115p) {
                    c2115p = (C2115p) interfaceC2542c;
                    int i6 = c2115p.f7319m;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c2115p.f7319m = i6 - Integer.MIN_VALUE;
                    } else {
                        c2115p = new C2115p(this, interfaceC2542c);
                    }
                } else {
                    c2115p = new C2115p(this, interfaceC2542c);
                }
                Object obj2 = c2115p.f7318l;
                int i7 = c2115p.f7319m;
                if (i7 == 0) {
                    AbstractC3457a.m6026U(obj2);
                    InterfaceC0880h interfaceC0880h3 = (InterfaceC0880h) this.f3470k;
                    Double d3 = (Double) AbstractC2096K.m4314c(((C2519b) obj).m4928c((C2521d) this.f3469j), ((C2095J) this.f3471l).f7269k);
                    c2115p.f7319m = 1;
                    Object objMo1227i = interfaceC0880h3.mo1227i(d3, c2115p);
                    EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
                    if (objMo1227i == enumC2577a2) {
                        return enumC2577a2;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj2);
                }
                return C2246m.f7694a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C2861g0 c2861g0 = (C2861g0) this.f3470k;
                ((C0744r0) this.f3469j).setValue(Boolean.valueOf(zBooleanValue ? ((Boolean) ((InterfaceC3206e) ((InterfaceC0717e0) this.f3471l).getValue()).mo63f(c2861g0.m5492b(), c2861g0.f9784d.getValue())).booleanValue() : false));
                return C2246m.f7694a;
        }
    }

    public C0888p(InterfaceC0880h interfaceC0880h, C2521d c2521d, C2095J c2095j) {
        this.f3470k = interfaceC0880h;
        this.f3469j = c2521d;
        this.f3471l = c2095j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0888p(C3291o c3291o, InterfaceC0880h interfaceC0880h, InterfaceC3206e interfaceC3206e) {
        this.f3469j = c3291o;
        this.f3470k = interfaceC0880h;
        this.f3471l = (AbstractC2672i) interfaceC3206e;
    }

    public C0888p(InterfaceC0880h interfaceC0880h, InterfaceC2547h interfaceC2547h) {
        this.f3469j = interfaceC2547h;
        this.f3470k = AbstractC0981a.m1790k(interfaceC2547h);
        this.f3471l = new C0963z(interfaceC0880h, null);
    }
}
