package p186q0;

import java.util.LinkedHashMap;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2781k extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: k */
    public static final C2781k f9545k;

    /* JADX INFO: renamed from: l */
    public static final C2781k f9546l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9547j;

    static {
        int i4 = 0;
        f9545k = new C2781k(i4, 0);
        f9546l = new C2781k(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2781k(int i4, int i5) {
        super(i4);
        this.f9547j = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f9547j) {
            case 0:
                return new LinkedHashMap();
            default:
                return new C2736A(3);
        }
    }
}
