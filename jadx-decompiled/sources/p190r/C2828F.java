package p190r;

import p029F3.InterfaceC0620v;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0717e0;
import p044J.C0902d;
import p058M0.C1053d;
import p152i3.C2246m;
import p162l.C2488j0;
import p177o0.C2631N;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p216w3.C3292p;
import p217x.C3321n;
import p217x.C3330w;
import p217x.InterfaceC3305G;

/* JADX INFO: renamed from: r.F */
/* JADX INFO: loaded from: classes.dex */
public final class C2828F extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9643j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9644k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f9645l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f9646m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f9647n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2828F(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        super(1);
        this.f9643j = i4;
        this.f9644k = obj;
        this.f9645l = obj2;
        this.f9646m = obj3;
        this.f9647n = obj4;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        boolean z4;
        switch (this.f9643j) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                InterfaceC0620v interfaceC0620v = (InterfaceC0620v) this.f9647n;
                C3292p c3292p = (C3292p) this.f9646m;
                C2831I c2831i = (C2831I) this.f9645l;
                InterfaceC0706a1 interfaceC0706a1 = (InterfaceC0706a1) ((InterfaceC0717e0) this.f9644k).getValue();
                long jLongValue2 = interfaceC0706a1 != null ? ((Number) interfaceC0706a1.getValue()).longValue() : jLongValue;
                long j4 = c2831i.f9656c;
                C0902d c0902d = c2831i.f9654a;
                int i4 = 0;
                if (j4 == Long.MIN_VALUE || c3292p.f11161i != AbstractC2854d.m5483j(interfaceC0620v.mo1127h())) {
                    c2831i.f9656c = jLongValue;
                    int i5 = c0902d.f3519k;
                    if (i5 > 0) {
                        Object[] objArr = c0902d.f3517i;
                        int i6 = 0;
                        do {
                            ((C2827E) objArr[i6]).f9640n = true;
                            i6++;
                        } while (i6 < i5);
                    }
                    c3292p.f11161i = AbstractC2854d.m5483j(interfaceC0620v.mo1127h());
                }
                float f = c3292p.f11161i;
                if (f == 0.0f) {
                    int i7 = c0902d.f3519k;
                    if (i7 > 0) {
                        Object[] objArr2 = c0902d.f3517i;
                        do {
                            C2827E c2827e = (C2827E) objArr2[i4];
                            c2827e.f9637k.setValue(c2827e.f9638l.f9706c);
                            c2827e.f9640n = true;
                            i4++;
                        } while (i4 < i7);
                    }
                } else {
                    long j5 = (long) ((jLongValue2 - c2831i.f9656c) / f);
                    int i8 = c0902d.f3519k;
                    if (i8 > 0) {
                        Object[] objArr3 = c0902d.f3517i;
                        int i9 = 0;
                        z4 = true;
                        do {
                            C2827E c2827e2 = (C2827E) objArr3[i9];
                            if (!c2827e2.f9639m) {
                                c2827e2.f9642p.f9655b.setValue(Boolean.FALSE);
                                if (c2827e2.f9640n) {
                                    c2827e2.f9640n = false;
                                    c2827e2.f9641o = j5;
                                }
                                long j6 = j5 - c2827e2.f9641o;
                                c2827e2.f9637k.setValue(c2827e2.f9638l.mo5459b(j6));
                                c2827e2.f9639m = c2827e2.f9638l.m5502g(j6);
                            }
                            if (!c2827e2.f9639m) {
                                z4 = false;
                            }
                            i9++;
                        } while (i9 < i8);
                    } else {
                        z4 = true;
                    }
                    c2831i.f9657d.setValue(Boolean.valueOf(!z4));
                }
                return C2246m.f7694a;
            default:
                C3330w c3330w = (C3330w) this.f9644k;
                c3330w.f11256b = new C2488j0((C3321n) this.f9645l, (C2631N) this.f9646m, (InterfaceC3305G) this.f9647n);
                return new C1053d(4, c3330w);
        }
    }
}
