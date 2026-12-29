package p075Q;

import java.util.Map;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: Q.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1248e extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C1248e f4570k;

    /* JADX INFO: renamed from: l */
    public static final C1248e f4571l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4572j;

    static {
        int i4 = 1;
        f4570k = new C1248e(i4, 0);
        f4571l = new C1248e(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1248e(int i4, int i5) {
        super(i4);
        this.f4572j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f4572j) {
            case 0:
                return new C1252i((Map) obj);
            default:
                return obj;
        }
    }
}
