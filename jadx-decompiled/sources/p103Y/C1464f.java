package p103Y;

import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: Y.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1464f extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: k */
    public static final C1464f f5121k;

    /* JADX INFO: renamed from: l */
    public static final C1464f f5122l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f5123j;

    static {
        int i4 = 0;
        f5121k = new C1464f(i4, 0);
        f5122l = new C1464f(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1464f(int i4, int i5) {
        super(i4);
        this.f5123j = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo135a() {
        switch (this.f5123j) {
            case 0:
                return Boolean.FALSE;
            default:
                return C2246m.f7694a;
        }
    }
}
