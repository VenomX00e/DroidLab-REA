package p212w;

import p152i3.C2246m;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2660z;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: w.r */
/* JADX INFO: loaded from: classes.dex */
public final class C3231r extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC2624G[] f10970j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3232s f10971k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f10972l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC2660z f10973m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int[] f10974n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3231r(AbstractC2624G[] abstractC2624GArr, C3232s c3232s, int i4, InterfaceC2660z interfaceC2660z, int[] iArr) {
        super(1);
        this.f10970j = abstractC2624GArr;
        this.f10971k = c3232s;
        this.f10972l = i4;
        this.f10973m = interfaceC2660z;
        this.f10974n = iArr;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
        AbstractC2624G[] abstractC2624GArr = this.f10970j;
        int length = abstractC2624GArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            AbstractC2624G abstractC2624G = abstractC2624GArr[i4];
            AbstractC3284h.m5895b(abstractC2624G);
            abstractC2624G.mo5088f();
            AbstractC2623F.m5076d(abstractC2623F, abstractC2624G, this.f10971k.f10976b.m2410a(0, this.f10972l - abstractC2624G.f8985i, this.f10973m.getLayoutDirection()), this.f10974n[i5]);
            i4++;
            i5++;
        }
        return C2246m.f7694a;
    }
}
