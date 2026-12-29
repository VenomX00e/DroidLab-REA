package p035H;

import java.io.Serializable;
import p071P.C1193c;
import p075Q.C1251h;
import p079R.InterfaceC1307y;
import p103Y.AbstractC1461c;
import p103Y.C1475q;
import p107Z.C1507d;
import p152i3.C2246m;
import p159k1.C2412i;
import p176o.C2615x;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2638d;
import p211v3.InterfaceC3204c;
import p212w.C3211B;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: H.H */
/* JADX INFO: loaded from: classes.dex */
public final class C0667H extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2785j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f2786k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2787l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f2788m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f2789n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0667H(C0669I c0669i, C1193c c1193c, C2615x c2615x, int i4) {
        super(1);
        this.f2785j = 0;
        this.f2787l = c0669i;
        this.f2788m = c1193c;
        this.f2789n = c2615x;
        this.f2786k = i4;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f2785j) {
            case 0:
                if (obj == ((C0669I) this.f2787l)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof InterfaceC1307y) {
                    int i4 = ((C1193c) this.f2788m).f4442a;
                    C2615x c2615x = (C2615x) this.f2789n;
                    int i5 = i4 - this.f2786k;
                    int iM5067c = c2615x.m5067c(obj);
                    c2615x.m5070f(Math.min(i5, iM5067c >= 0 ? c2615x.f8968c[iM5067c] : Integer.MAX_VALUE), obj);
                }
                return C2246m.f7694a;
            case 1:
                InterfaceC2638d interfaceC2638d = (InterfaceC2638d) obj;
                boolean zM2562G = AbstractC1461c.m2562G((C1475q) this.f2787l, (C1475q) this.f2788m, this.f2786k, (C1251h) this.f2789n);
                Boolean boolValueOf = Boolean.valueOf(zM2562G);
                if (zM2562G || !interfaceC2638d.mo5095a()) {
                    return boolValueOf;
                }
                return null;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                InterfaceC2638d interfaceC2638d2 = (InterfaceC2638d) obj;
                boolean zM2561F = AbstractC1461c.m2561F(this.f2786k, (C1251h) this.f2789n, (C1475q) this.f2787l, (C1507d) this.f2788m);
                Boolean boolValueOf2 = Boolean.valueOf(zM2561F);
                if (zM2561F || !interfaceC2638d2.mo5095a()) {
                    return boolValueOf2;
                }
                return null;
            default:
                AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
                AbstractC2624G[] abstractC2624GArr = (AbstractC2624G[]) this.f2787l;
                C3211B c3211b = (C3211B) this.f2788m;
                int[] iArr = (int[]) this.f2789n;
                int length = abstractC2624GArr.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length) {
                    AbstractC2624G abstractC2624G = abstractC2624GArr[i6];
                    AbstractC3284h.m5895b(abstractC2624G);
                    abstractC2624G.mo5088f();
                    AbstractC2623F.m5076d(abstractC2623F, abstractC2624G, iArr[i7], c3211b.f10927b.m2411a(0, this.f2786k - abstractC2624G.f8986j));
                    i6++;
                    i7++;
                }
                return C2246m.f7694a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0667H(Object obj, Object obj2, int i4, Serializable serializable, int i5) {
        super(1);
        this.f2785j = i5;
        this.f2787l = obj;
        this.f2788m = obj2;
        this.f2786k = i4;
        this.f2789n = serializable;
    }
}
