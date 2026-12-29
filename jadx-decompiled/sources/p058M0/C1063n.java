package p058M0;

import java.util.ArrayList;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: M0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1063n extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3957j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ArrayList f3958k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1063n(int i4, ArrayList arrayList) {
        super(1);
        this.f3957j = i4;
        this.f3958k = arrayList;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f3957j) {
            case 0:
                AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
                ArrayList arrayList = this.f3958k;
                int iM4588q = AbstractC2350m.m4588q(arrayList);
                if (iM4588q >= 0) {
                    int i4 = 0;
                    while (true) {
                        AbstractC2623F.m5078f(abstractC2623F, (AbstractC2624G) arrayList.get(i4), 0, 0);
                        if (i4 != iM4588q) {
                            i4++;
                        }
                    }
                }
                break;
            case 1:
                AbstractC2623F abstractC2623F2 = (AbstractC2623F) obj;
                ArrayList arrayList2 = this.f3958k;
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    AbstractC2623F.m5079g(abstractC2623F2, (AbstractC2624G) arrayList2.get(i5), 0, 0);
                }
                break;
            default:
                AbstractC2623F abstractC2623F3 = (AbstractC2623F) obj;
                ArrayList arrayList3 = this.f3958k;
                int size2 = arrayList3.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    AbstractC2623F.m5076d(abstractC2623F3, (AbstractC2624G) arrayList3.get(i6), 0, 0);
                }
                break;
        }
        return C2246m.f7694a;
    }
}
