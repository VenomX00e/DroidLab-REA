package p199t;

import java.util.concurrent.CancellationException;
import p029F3.InterfaceC0620v;
import p075Q.C1251h;
import p110Z2.C1522a;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.AbstractC2854d;
import p190r.C2872m;
import p190r.C2887w;
import p211v3.InterfaceC3206e;
import p216w3.C3292p;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3116l extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3292p f10694m;

    /* JADX INFO: renamed from: n */
    public C2872m f10695n;

    /* JADX INFO: renamed from: o */
    public int f10696o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f10697p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C1522a f10698q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C3111i0 f10699r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3116l(float f, C1522a c1522a, C3111i0 c3111i0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10697p = f;
        this.f10698q = c1522a;
        this.f10699r = c3111i0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3116l) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3116l(this.f10697p, this.f10698q, this.f10699r, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        float f;
        C3292p c3292p;
        C2872m c2872m;
        int i4 = this.f10696o;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            f = this.f10697p;
            if (Math.abs(f) > 1.0f) {
                C3292p c3292p2 = new C3292p();
                c3292p2.f11161i = f;
                C3292p c3292p3 = new C3292p();
                C2872m c2872mM5475b = AbstractC2854d.m5475b(0.0f, f);
                try {
                    C1522a c1522a = this.f10698q;
                    C2887w c2887w = (C2887w) c1522a.f5312j;
                    C1251h c1251h = new C1251h(c3292p3, this.f10699r, c3292p2, c1522a);
                    this.f10694m = c3292p2;
                    this.f10695n = c2872mM5475b;
                    this.f10696o = 1;
                    Object objM5478e = AbstractC2854d.m5478e(c2872mM5475b, c2887w, false, c1251h, this);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objM5478e == enumC2577a) {
                        return enumC2577a;
                    }
                    c3292p = c3292p2;
                    f = c3292p.f11161i;
                } catch (CancellationException unused) {
                    c3292p = c3292p2;
                    c2872m = c2872mM5475b;
                    c3292p.f11161i = ((Number) c2872m.m5510b()).floatValue();
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2872m = this.f10695n;
            c3292p = this.f10694m;
            try {
                AbstractC3457a.m6026U(obj);
            } catch (CancellationException unused2) {
                c3292p.f11161i = ((Number) c2872m.m5510b()).floatValue();
            }
            f = c3292p.f11161i;
        }
        return new Float(f);
    }
}
