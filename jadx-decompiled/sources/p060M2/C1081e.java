package p060M2;

import p029F3.InterfaceC0620v;
import p035H.C0713d;
import p035H.C0724h0;
import p152i3.C2243j;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: M2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1081e extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3294r f4021m;

    /* JADX INFO: renamed from: n */
    public C3291o f4022n;

    /* JADX INFO: renamed from: o */
    public int f4023o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f4024p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f4025q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C0724h0 f4026r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1081e(float f, boolean z4, C0724h0 c0724h0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f4024p = f;
        this.f4025q = z4;
        this.f4026r = c0724h0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C1081e) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C1081e(this.f4024p, this.f4025q, this.f4026r, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        final C3294r c3294r;
        final C3291o c3291o;
        int i4 = this.f4023o;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3294r c3294r2 = new C3294r();
            c3294r2.f11163i = -1L;
            c3294r = c3294r2;
            c3291o = new C3291o();
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C3291o c3291o2 = this.f4022n;
            C3294r c3294r3 = this.f4021m;
            AbstractC3457a.m6026U(obj);
            c3291o = c3291o2;
            c3294r = c3294r3;
        }
        while (!c3291o.f11160i) {
            final float f = this.f4024p;
            final boolean z4 = this.f4025q;
            final C0724h0 c0724h0 = this.f4026r;
            InterfaceC3204c interfaceC3204c = new InterfaceC3204c() { // from class: M2.d
                @Override // p211v3.InterfaceC3204c
                /* JADX INFO: renamed from: h */
                public final Object mo64h(Object obj2) {
                    long jLongValue = ((Long) obj2).longValue();
                    C3294r c3294r4 = c3294r;
                    if (c3294r4.f11163i < 0) {
                        c3294r4.f11163i = jLongValue;
                    }
                    float f4 = (jLongValue - c3294r4.f11163i) / 1.0E9f;
                    C2243j c2243j = AbstractC1082f.f4027a;
                    C0724h0 c0724h1 = c0724h0;
                    c0724h1.m1411h(f4);
                    if (c0724h1.m1410g() >= f) {
                        if (z4) {
                            c3294r4.f11163i = jLongValue;
                            c0724h1.m1411h(0.0f);
                        } else {
                            c3291o.f11160i = true;
                        }
                    }
                    return C2246m.f7694a;
                }
            };
            this.f4021m = c3294r;
            this.f4022n = c3291o;
            this.f4023o = 1;
            InterfaceC2547h interfaceC2547h = this.f9069j;
            AbstractC3284h.m5895b(interfaceC2547h);
            Object objMo1285g = C0713d.m1364B(interfaceC2547h).mo1285g(interfaceC3204c, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo1285g == enumC2577a) {
                return enumC2577a;
            }
        }
        return C2246m.f7694a;
    }
}
