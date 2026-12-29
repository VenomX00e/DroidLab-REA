package p020E;

import java.util.Collection;
import java.util.List;
import p152i3.C2246m;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: E.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0395d extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f1922j = 1;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f1923k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f1924l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0395d(int i4, Collection collection) {
        super(1);
        this.f1923k = i4;
        this.f1924l = collection;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f1922j) {
            case 0:
                AbstractC2623F.m5076d((AbstractC2623F) obj, (AbstractC2624G) this.f1924l, 0, -this.f1923k);
                return C2246m.f7694a;
            default:
                return Boolean.valueOf(((List) obj).addAll(this.f1923k, (Collection) this.f1924l));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0395d(AbstractC2624G abstractC2624G, int i4) {
        super(1);
        this.f1924l = abstractC2624G;
        this.f1923k = i4;
    }
}
