package p010C;

import p152i3.C2246m;
import p159k1.C2412i;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: C.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0052h extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f151j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC2624G f152k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0052h(AbstractC2624G abstractC2624G, int i4) {
        super(1);
        this.f151j = i4;
        this.f152k = abstractC2624G;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f151j) {
            case 0:
                AbstractC2623F.m5076d((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
            case 1:
                AbstractC2623F.m5078f((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC2623F.m5078f((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC2623F.m5079g((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                AbstractC2623F.m5076d((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                AbstractC2623F.m5076d((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC2623F.m5076d((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                AbstractC2623F.m5078f((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
            default:
                AbstractC2623F.m5078f((AbstractC2623F) obj, this.f152k, 0, 0);
                break;
        }
        return C2246m.f7694a;
    }
}
