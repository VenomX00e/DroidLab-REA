package p212w;

import java.util.List;
import p152i3.C2246m;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2660z;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.C3293q;

/* JADX INFO: renamed from: w.n */
/* JADX INFO: loaded from: classes.dex */
public final class C3227n extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC2624G[] f10961j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List f10962k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC2660z f10963l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3293q f10964m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3293q f10965n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3228o f10966o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3227n(AbstractC2624G[] abstractC2624GArr, List list, InterfaceC2660z interfaceC2660z, C3293q c3293q, C3293q c3293q2, C3228o c3228o) {
        super(1);
        this.f10961j = abstractC2624GArr;
        this.f10962k = list;
        this.f10963l = interfaceC2660z;
        this.f10964m = c3293q;
        this.f10965n = c3293q2;
        this.f10966o = c3228o;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
        AbstractC2624G[] abstractC2624GArr = this.f10961j;
        int length = abstractC2624GArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i5 < length) {
            int i6 = i4;
            AbstractC2624G abstractC2624G = abstractC2624GArr[i5];
            AbstractC3284h.m5896c(abstractC2624G, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            AbstractC3225l.m5827b(abstractC2623F, abstractC2624G, (InterfaceC2657w) this.f10962k.get(i6), this.f10963l.getLayoutDirection(), this.f10964m.f11162i, this.f10965n.f11162i, this.f10966o.f10967a);
            i5++;
            i4 = i6 + 1;
        }
        return C2246m.f7694a;
    }
}
