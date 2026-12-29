package p075Q;

import java.util.LinkedHashMap;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: Q.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1253j extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: k */
    public static final C1253j f4588k;

    /* JADX INFO: renamed from: l */
    public static final C1253j f4589l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4590j;

    static {
        int i4 = 0;
        f4588k = new C1253j(i4, 0);
        f4589l = new C1253j(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1253j(int i4, int i5) {
        super(i4);
        this.f4590j = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f4590j) {
            case 0:
                return new C1252i(new LinkedHashMap());
            default:
                return null;
        }
    }
}
